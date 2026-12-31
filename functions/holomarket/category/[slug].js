const SITE_ORIGIN = "https://neotica.id";
const OG_IMAGE_URL = `${SITE_ORIGIN}/projects/holomarket/og-catalog.png`;
const OG_IMAGE_WIDTH = "1200";
const OG_IMAGE_HEIGHT = "630";
const OG_IMAGE_ALT = "HoloMarket \u2014 Legacy Android App Store catalog";
const EMBED_THEME_COLOR = "#5D6EE0";

const CATEGORY_INFO = {
  application: {
    label: "Applications",
    blurb: "General Android applications and utilities packaged for legacy Android hardware.",
  },
  game: {
    label: "Games",
    blurb: "Classic Android games playable on vintage and modern devices alike.",
  },
  tools: {
    label: "Tools",
    blurb: "Utilities, file managers, and power-user tools for old Android phones.",
  },
  personalization: {
    label: "Personalization",
    blurb: "Themes, wallpapers, and home screen customization for legacy Android.",
  },
  launcher: {
    label: "Launchers",
    blurb: "Lightweight home screen replacements built for vintage Android devices.",
  },
  "live-wallpaper": {
    label: "Live Wallpapers",
    blurb: "Animated and live wallpapers to bring your home screen back to life.",
  },
  "music-and-audio": {
    label: "Music & Audio",
    blurb: "Music players, recorders, and audio tools that still run on old Android.",
  },
  communication: {
    label: "Communication",
    blurb: "Messaging, calling, and social apps compatible with legacy Android.",
  },
  productivity: {
    label: "Productivity",
    blurb: "Notes, calendars, office, and productivity apps for retro devices.",
  },
  browsers: {
    label: "Browsers",
    blurb: "Lightweight web browsers for old Android devices and limited hardware.",
  },
  arcade: { label: "Arcade", blurb: "Arcade-style Android games." },
  casual: { label: "Casual", blurb: "Casual pick-up-and-play Android games." },
  puzzle: { label: "Puzzle", blurb: "Puzzle games for Android." },
  action: { label: "Action", blurb: "Action games for Android." },
  racing: { label: "Racing", blurb: "Racing games for Android." },
  adventure: { label: "Adventure", blurb: "Adventure games for Android." },
  strategy: { label: "Strategy", blurb: "Strategy games for Android." },
  card: { label: "Card", blurb: "Card games for Android." },
  simulation: { label: "Simulation", blurb: "Simulation games for Android." },
  "role-playing": { label: "Role Playing", blurb: "Role-playing games for Android." },
  sports: { label: "Sports", blurb: "Sports games and apps for Android." },
  music: { label: "Music", blurb: "Music apps for Android." },
  utilities: { label: "Utilities", blurb: "Android utilities and system tools." },
  "video-players-and-editors": {
    label: "Video Players & Editors",
    blurb: "Video players and editors for Android.",
  },
};

function escapeHtml(value) {
  return String(value)
    .replace(/&/g, "&amp;")
    .replace(/</g, "&lt;")
    .replace(/>/g, "&gt;")
    .replace(/"/g, "&quot;")
    .replace(/'/g, "&#39;");
}

export async function onRequestGet(context) {
  const rawSlug = context.params.slug;
  const slug = (Array.isArray(rawSlug) ? rawSlug.join("/") : rawSlug || "").trim().toLowerCase();

  let baseResponse = await context.next();
  if (baseResponse.status === 404) {
    baseResponse = await context.env.ASSETS.fetch(new URL("/index.html", context.request.url));
  }

  const contentType = baseResponse.headers.get("content-type") || "";
  if (!contentType.includes("text/html")) {
    return baseResponse;
  }

  const info = CATEGORY_INFO[slug];
  if (!info) {
    return baseResponse;
  }
  const { label, blurb } = info;

  const canonicalUrl = `${SITE_ORIGIN}/holomarket/category/${encodeURIComponent(slug)}`;
  const pageTitle = `${label} \u2014 HoloMarket Legacy Android App Store | Neotica`;
  const description = `${blurb} Browse ${label.toLowerCase()} APKs for legacy Android on HoloMarket.`;

  const categoryJsonLd = {
    "@context": "https://schema.org",
    "@type": "CollectionPage",
    name: `${label} \u2014 HoloMarket Legacy Android App Store`,
    description: blurb,
    url: canonicalUrl,
    isPartOf: {
      "@type": "WebSite",
      name: "Neotica",
      url: SITE_ORIGIN,
    },
    breadcrumb: {
      "@type": "BreadcrumbList",
      itemListElement: [
        { "@type": "ListItem", position: 1, name: "Home", item: `${SITE_ORIGIN}/` },
        { "@type": "ListItem", position: 2, name: "HoloMarket", item: `${SITE_ORIGIN}/holomarket` },
        { "@type": "ListItem", position: 3, name: label, item: canonicalUrl },
      ],
    },
  };
  const safeJsonLd = JSON.stringify(categoryJsonLd).replace(/</g, "\\u003c");

  const injectedTags = [
    `<title>${escapeHtml(pageTitle)}</title>`,
    `<meta name="description" content="${escapeHtml(description)}">`,
    `<meta name="theme-color" content="${EMBED_THEME_COLOR}">`,
    `<meta property="og:site_name" content="HoloMarket \u2014 Legacy Android App Store">`,
    `<meta property="og:type" content="website">`,
    `<meta property="og:title" content="${escapeHtml(pageTitle)}">`,
    `<meta property="og:description" content="${escapeHtml(description)}">`,
    `<meta property="og:url" content="${escapeHtml(canonicalUrl)}">`,
    `<meta property="og:image" content="${escapeHtml(OG_IMAGE_URL)}">`,
    `<meta property="og:image:width" content="${OG_IMAGE_WIDTH}">`,
    `<meta property="og:image:height" content="${OG_IMAGE_HEIGHT}">`,
    `<meta property="og:image:alt" content="${escapeHtml(OG_IMAGE_ALT)}">`,
    `<meta name="twitter:card" content="summary_large_image">`,
    `<meta name="twitter:title" content="${escapeHtml(pageTitle)}">`,
    `<meta name="twitter:description" content="${escapeHtml(description)}">`,
    `<meta name="twitter:image" content="${escapeHtml(OG_IMAGE_URL)}">`,
    `<meta name="twitter:image:alt" content="${escapeHtml(OG_IMAGE_ALT)}">`,
    `<link rel="canonical" href="${escapeHtml(canonicalUrl)}">`,
    `<script type="application/ld+json" id="holomarket-category-jsonld">${safeJsonLd}</script>`,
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
