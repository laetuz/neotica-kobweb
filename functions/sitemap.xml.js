const PUBLIC_API_URL = "https://public.neotica.id";
const SITE_ORIGIN = "https://neotica.id";
const MAX_FEED_PAGES = 20;
const FEED_PAGE_LIMIT = 100;

const STATIC_ENTRIES = [
  { path: "/", lastmod: "2026-12-29", changefreq: "weekly" },
  { path: "/holomarket", lastmod: "2026-12-29", changefreq: "weekly" },
  { path: "/holomarket/apps", lastmod: "2026-12-29", changefreq: "daily" },
  { path: "/holomarket/upload", lastmod: "2026-12-29", changefreq: "monthly" },
  { path: "/fh-ltr", lastmod: "2027-01-01", changefreq: "monthly" },
  { path: "/kirsh", lastmod: "2027-01-02", changefreq: "monthly" },
  { path: "/guides", lastmod: "2026-12-29", changefreq: "weekly" },
  { path: "/guides/best-app-stores-for-old-android", lastmod: "2026-12-29", changefreq: "monthly" },
  { path: "/guides/why-play-store-and-fdroid-fail-on-old-android", lastmod: "2026-12-29", changefreq: "monthly" },
  { path: "/guides/how-to-install-apps-without-play-store", lastmod: "2026-12-29", changefreq: "monthly" },
  { path: "/guides/publish-to-holomarket-from-ci", lastmod: "2027-01-01", changefreq: "monthly" },
  { path: "/guides/holomarket-external-intent-api", lastmod: "2027-01-01", changefreq: "monthly" },
  { path: "/forum", lastmod: "2026-12-29", changefreq: "weekly" },
  { path: "/minidroid", lastmod: "2026-12-06", changefreq: "monthly" },
  { path: "/ecosystem", lastmod: "2026-12-27", changefreq: "monthly" },
  { path: "/neoverse", lastmod: "2026-12-27", changefreq: "monthly" },
  { path: "/neoverse/terms-of-service", lastmod: "2026-12-10", changefreq: "yearly" },
  { path: "/neoverse/privacy-policy", lastmod: "2026-12-10", changefreq: "yearly" },
  { path: "/contact", lastmod: "2026-12-27", changefreq: "yearly" },
  { path: "/archive/2025", lastmod: "2025-12-31", changefreq: "yearly" },
];

const CATEGORY_SLUGS = [
  "application",
  "game",
  "tools",
  "personalization",
  "launcher",
  "live-wallpaper",
  "music-and-audio",
  "communication",
  "productivity",
  "browsers",
  "arcade",
  "casual",
  "puzzle",
  "action",
  "racing",
  "adventure",
  "strategy",
  "card",
  "simulation",
  "role-playing",
  "sports",
  "music",
  "utilities",
  "video-players-and-editors",
];

const FALLBACK_FORUM_ENTRIES = [
  { route: "/forum/welcome-to-neotica-forum", date: "2026-12-29" },
  { route: "/forum/why-we-targeted-android-1-5-for-holomarket", date: "2026-12-29" },
  { route: "/forum/old-android-phones-are-not-ewaste", date: "2026-12-28" },
  { route: "/forum/building-neoverse-across-android-eras", date: "2026-12-27" },
  { route: "/forum/why-minidroid-exists", date: "2026-12-26" },
];

function escapeXml(value) {
  return String(value)
    .replace(/&/g, "&amp;")
    .replace(/</g, "&lt;")
    .replace(/>/g, "&gt;")
    .replace(/"/g, "&quot;")
    .replace(/'/g, "&apos;");
}

function toIsoDate(raw) {
  if (!raw) return null;
  if (typeof raw === "number") {
    const ms = raw < 1e12 ? raw * 1000 : raw;
    const d = new Date(ms);
    return Number.isNaN(d.getTime()) ? null : d.toISOString().slice(0, 10);
  }
  if (typeof raw === "string") {
    const trimmed = raw.trim();
    if (/^\d{4}-\d{2}-\d{2}/.test(trimmed)) return trimmed.slice(0, 10);
    const num = Number(trimmed);
    if (!Number.isNaN(num)) return toIsoDate(num);
    const d = new Date(trimmed);
    return Number.isNaN(d.getTime()) ? null : d.toISOString().slice(0, 10);
  }
  return null;
}

async function fetchForumPosts(context) {
  try {
    if (context?.env?.ASSETS && context?.request?.url) {
      const res = await context.env.ASSETS.fetch(new URL("/forum-posts.json", context.request.url));
      if (res.ok) {
        const list = await res.json();
        if (Array.isArray(list) && list.length > 0) {
          return list
            .filter((item) => typeof item?.route === "string" && item.route.startsWith("/forum/"))
            .map((item) => ({
              route: item.route.trim(),
              date: toIsoDate(item.date) || "2026-12-29",
            }));
        }
      }
    }
  } catch {
    // Fall back to known forum entries if asset fetch is unavailable
  }
  return FALLBACK_FORUM_ENTRIES;
}

async function fetchFeedApps() {
  const apps = [];
  const seen = new Set();

  for (let page = 1; page <= MAX_FEED_PAGES; page++) {
    const controller = new AbortController();
    const timeoutId = setTimeout(() => controller.abort(), 3500);
    try {
      const res = await fetch(`${PUBLIC_API_URL}/feed?page=${page}&limit=${FEED_PAGE_LIMIT}`, {
        signal: controller.signal,
        headers: { Accept: "application/json" },
        cf: { cacheTtl: 3600, cacheEverything: true },
      });
      if (!res.ok) break;
      const body = await res.json();
      const items = Array.isArray(body.data) ? body.data : [];
      for (const item of items) {
        const pkg = typeof item.package_name === "string" ? item.package_name.trim() : "";
        if (!pkg || seen.has(pkg)) continue;
        seen.add(pkg);
        const lastmod = toIsoDate(item.updated_at || item.created_at) || "2026-12-29";
        apps.push({ pkg, lastmod });
      }
      const totalPages = typeof body.total_pages === "number" ? body.total_pages : 1;
      if (page >= totalPages || items.length === 0) break;
    } catch {
      break;
    } finally {
      clearTimeout(timeoutId);
    }
  }

  return apps;
}

export async function onRequestGet(context) {
  const [forumPosts, dynamicApps] = await Promise.all([
    fetchForumPosts(context),
    fetchFeedApps(),
  ]);

  const urls = [
    ...STATIC_ENTRIES.map(
      ({ path, lastmod, changefreq }) =>
        `  <url>\n    <loc>${escapeXml(SITE_ORIGIN + path)}</loc>\n    <lastmod>${escapeXml(lastmod)}</lastmod>\n    <changefreq>${escapeXml(changefreq)}</changefreq>\n  </url>`
    ),
    ...CATEGORY_SLUGS.map(
      (slug) =>
        `  <url>\n    <loc>${escapeXml(`${SITE_ORIGIN}/holomarket/category/${slug}`)}</loc>\n    <lastmod>2026-12-31</lastmod>\n    <changefreq>weekly</changefreq>\n  </url>`
    ),
    ...forumPosts.map(
      ({ route, date }) =>
        `  <url>\n    <loc>${escapeXml(SITE_ORIGIN + route)}</loc>\n    <lastmod>${escapeXml(date)}</lastmod>\n    <changefreq>monthly</changefreq>\n  </url>`
    ),
    ...dynamicApps.map(
      ({ pkg, lastmod }) =>
        `  <url>\n    <loc>${escapeXml(`${SITE_ORIGIN}/holomarket/app/${encodeURIComponent(pkg)}`)}</loc>\n    <lastmod>${escapeXml(lastmod)}</lastmod>\n    <changefreq>weekly</changefreq>\n  </url>`
    ),
  ];

  const xml = `<?xml version="1.0" encoding="UTF-8"?>\n<urlset xmlns="http://www.sitemaps.org/schemas/sitemap/0.9">\n${urls.join("\n")}\n</urlset>\n`;

  return new Response(xml, {
    status: 200,
    headers: {
      "Content-Type": "application/xml; charset=utf-8",
      "Cache-Control": "public, max-age=3600, s-maxage=3600",
    },
  });
}
