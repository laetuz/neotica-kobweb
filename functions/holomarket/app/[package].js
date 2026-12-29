const PUBLIC_API_URL = "https://public.neotica.id";
const SITE_ORIGIN = "https://neotica.id";
const FALLBACK_ICON = `${SITE_ORIGIN}/projects/holomarket/icon.png`;
const EMBED_THEME_COLOR = "#5D6EE0";

function escapeHtml(value) {
  return String(value)
    .replace(/&/g, "&amp;")
    .replace(/</g, "&lt;")
    .replace(/>/g, "&gt;")
    .replace(/"/g, "&quot;")
    .replace(/'/g, "&#39;");
}

function resolvePublicUrl(url) {
  if (!url || typeof url !== "string") return null;
  const trimmed = url.trim();
  if (!trimmed) return null;
  if (trimmed.startsWith("https://")) return trimmed;
  if (trimmed.startsWith("http://")) return "https://" + trimmed.slice("http://".length);
  if (trimmed.startsWith("/")) return `${PUBLIC_API_URL}${trimmed}`;
  return trimmed;
}

function cleanDescription(raw, fallback) {
  const collapsed = typeof raw === "string" ? raw.replace(/\s+/g, " ").trim() : "";
  if (!collapsed) return fallback;
  if (collapsed.length <= 200) return collapsed;
  return `${collapsed.slice(0, 197).trimEnd()}\u2026`;
}

async function fetchAppMetadata(packageName) {
  const apiUrl = `${PUBLIC_API_URL}/apps/${encodeURIComponent(packageName)}`;
  const controller = new AbortController();
  const timeoutId = setTimeout(() => controller.abort(), 3500);
  try {
    const res = await fetch(apiUrl, {
      signal: controller.signal,
      headers: { Accept: "application/json" },
      cf: { cacheTtl: 300, cacheEverything: true },
    });
    if (!res.ok) return null;
    return await res.json();
  } catch {
    return null;
  } finally {
    clearTimeout(timeoutId);
  }
}

export async function onRequestGet(context) {
  const rawPackage = context.params.package;
  const packageName = Array.isArray(rawPackage) ? rawPackage.join("/") : rawPackage;
  if (!packageName || !packageName.trim()) {
    return context.next();
  }

  let baseResponse = await context.next();
  if (baseResponse.status === 404) {
    baseResponse = await context.env.ASSETS.fetch(new URL("/index.html", context.request.url));
  }

  const contentType = baseResponse.headers.get("content-type") || "";
  if (!contentType.includes("text/html")) {
    return baseResponse;
  }

  const app = await fetchAppMetadata(packageName);
  if (!app) {
    return baseResponse;
  }

  const appTitle = (typeof app.title === "string" && app.title.trim()) ? app.title.trim() : packageName;
  const developer = typeof app.developer === "string" ? app.developer.trim() : "";
  const versionName = typeof app.version_name === "string" ? app.version_name.trim() : "";
  const downloadUrl = resolvePublicUrl(app.download_url);
  const pageTitle = `${appTitle} \u2014 HoloMarket Legacy Android App Store`;
  const fallbackDesc = developer
    ? `Download ${appTitle} by ${developer} APK on HoloMarket legacy Android app store.`
    : `Download ${appTitle} APK on HoloMarket legacy Android app store.`;
  const description = cleanDescription(app.description, fallbackDesc);

  const iconUrl = resolvePublicUrl(app.icon_url);
  const firstScreenshot = Array.isArray(app.screenshots) && app.screenshots.length > 0
    ? resolvePublicUrl(app.screenshots[0])
    : null;
  const imageUrl = iconUrl || firstScreenshot || FALLBACK_ICON;
  const twitterCard = iconUrl ? "summary" : "summary_large_image";
  const canonicalUrl = `${SITE_ORIGIN}/holomarket/app/${encodeURIComponent(packageName)}`;

  const appJsonLd = {
    "@context": "https://schema.org",
    "@type": "SoftwareApplication",
    name: appTitle,
    operatingSystem: "Android",
    applicationCategory: "Application",
    url: canonicalUrl,
    image: imageUrl,
    description,
    isAccessibleForFree: true,
    offers: { "@type": "Offer", price: "0", priceCurrency: "USD" },
    ...(versionName ? { softwareVersion: versionName } : {}),
    ...(downloadUrl ? { downloadUrl } : {}),
    ...(developer ? { author: { "@type": "Organization", name: developer } } : {}),
    publisher: {
      "@type": "Organization",
      name: "HoloMarket Legacy Android App Store by Neotica",
      url: `${SITE_ORIGIN}/holomarket`,
    },
  };
  const safeJsonLd = JSON.stringify(appJsonLd).replace(/</g, "\\u003c");

  const injectedTags = [
    `<title>${escapeHtml(pageTitle)}</title>`,
    `<meta name="description" content="${escapeHtml(description)}">`,
    `<meta name="theme-color" content="${EMBED_THEME_COLOR}">`,
    `<meta property="og:site_name" content="HoloMarket \u2014 Legacy Android App Store">`,
    `<meta property="og:type" content="website">`,
    `<meta property="og:title" content="${escapeHtml(pageTitle)}">`,
    `<meta property="og:description" content="${escapeHtml(description)}">`,
    `<meta property="og:url" content="${escapeHtml(canonicalUrl)}">`,
    `<meta property="og:image" content="${escapeHtml(imageUrl)}">`,
    `<meta name="twitter:card" content="${twitterCard}">`,
    `<meta name="twitter:title" content="${escapeHtml(pageTitle)}">`,
    `<meta name="twitter:description" content="${escapeHtml(description)}">`,
    `<meta name="twitter:image" content="${escapeHtml(imageUrl)}">`,
    `<link rel="canonical" href="${escapeHtml(canonicalUrl)}">`,
    `<script type="application/ld+json" id="holomarket-app-jsonld">${safeJsonLd}</script>`,
  ].join("\n  ");

  const rewriter = new HTMLRewriter()
    .on("title", {
      element(el) {
        el.remove();
      },
    })
    .on("meta", {
      element(el) {
        const name = (el.getAttribute("name") || "").toLowerCase();
        const property = (el.getAttribute("property") || "").toLowerCase();
        if (
          name === "description" ||
          name === "theme-color" ||
          name.startsWith("twitter:") ||
          property.startsWith("og:")
        ) {
          el.remove();
        }
      },
    })
    .on("link", {
      element(el) {
        if ((el.getAttribute("rel") || "").toLowerCase() === "canonical") {
          el.remove();
        }
      },
    })
    .on("head", {
      element(el) {
        el.append(`\n  ${injectedTags}\n`, { html: true });
      },
    });

  const headers = new Headers(baseResponse.headers);
  headers.delete("content-length");

  return rewriter.transform(
    new Response(baseResponse.body, {
      status: 200,
      statusText: "OK",
      headers,
    })
  );
}
