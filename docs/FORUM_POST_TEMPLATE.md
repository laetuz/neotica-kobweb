# Adding a New Neotica Forum Post

You can publish a new post to `https://neotica.id/forum/<your-slug>` simply by adding a single `.md` file—**no Kotlin code edits required**.

## 1. Where to Upload
Place your Markdown file in:

```text
site/src/jsMain/resources/markdown/forum/<YourPostTitle>.md
```

**Important:** Use **PascalCase** with letters and digits only—**no hyphens (`-`) or spaces** in the `.md` filename (for example `WhyHoloUiAgedWell.md`), because Kobweb uses the filename as a Kotlin function name during compilation. Kobweb automatically converts PascalCase to a clean kebab-case URL:

```text
WhyHoloUiAgedWell.md  ->  https://neotica.id/forum/why-holo-ui-aged-well
```

*(If you want a custom URL slug—such as hyphens between numbers like `1-5`—add `routeOverride: your-custom-slug` in the frontmatter.)*

It is automatically added to:
- The `/forum` board index (sorted by `sticky` first, then newest `date`)
- Topic filter tabs & search
- `https://neotica.id/forum-posts.json` and `https://neotica.id/sitemap.xml`

---

## 2. Copy-Paste Template

```markdown
---
layout: .components.layouts.ForumPostLayout
title: "Your Post Title Here"
summary: "A concise 1–2 sentence summary shown on the /forum listing and as the TL;DR box at the top of the thread."
topic: HoloMarket
tags: Legacy Android, Engineering
prefix: Opinion
author: Martin
role: Neotica Maintainer
date: "2026-12-29"
sticky: false
image: /forum/your-cover-image.png
show_cover: true
---

Opening paragraph goes here. Avoid adding a top `# H1` heading in the body—the layout already renders `title` as the page `<h1>`.

## First Section Heading

Write standard Markdown:

- Bullet lists and numbered lists
- **Bold**, *italic*, and `inline code`
- [Internal links](/holomarket) and external links
- Tables, blockquotes (`>`), fenced code blocks, and inline images:

![Alt text describing the screenshot](/forum/your-inline-screenshot.png)
```

---

## 3. Adding Images to Forum Posts

1. Upload your image (`.png`, `.jpg`, `.webp`) to:
   ```text
   site/src/jsMain/resources/public/forum/<your-image-name>.png
   ```
   *(Or reference any existing asset under `resources/public/`, such as `/projects/holomarket/ss-holomarket-1.png`.)*
2. **Cover image & link preview (`image:` in frontmatter):**
   - Sets the post's `og:image`, `twitter:image` (for Discord/WhatsApp previews), and `Article` JSON-LD `image`.
   - Renders as a responsive cover banner at the top of the `#1` post body.
   - Set `show_cover: false` if you want the image used *only* for link previews without showing a cover banner.
3. **Inline images inside the body:**
   Use standard Markdown `![Caption / alt text](/forum/your-image.png)`. Images are automatically styled with `max-width: 100%`, `height: auto`, subtle borders, and rounded corners so they never overflow on mobile.

---

## 4. Frontmatter Field Reference

| Field | Required | Allowed / Recommended Values |
| --- | --- | --- |
| `layout` | Yes | Always `.components.layouts.ForumPostLayout` |
| `title` | Yes | Wrap in `"quotes"` if it contains a colon (`:`) |
| `summary` | Recommended | 1–2 sentences used for the board excerpt, TL;DR callout, and SEO `<meta name="description">` |
| `topic` | Yes | Presets: `HoloMarket`, `Neoverse`, `MiniDroid`, `Legacy Android`, `Ecosystem`. Custom single-line topics (letters, digits, spaces, `& + / . _ -`) are also allowed—the `/forum` filter tabs pick up any new topic automatically from the posts. |
| `tags` | Optional | Comma-separated tags (e.g., `Legacy Android, Engineering`) |
| `prefix` | Optional | Badge label: `Opinion`, `Devlog`, `Discussion`, `Release`, `Announcement`, or `Guide` |
| `author` | Optional | Defaults to `Martin` |
| `role` | Optional | Defaults to `Neotica Maintainer` |
| `date` | Recommended | ISO date in quotes: `"YYYY-MM-DD"` (controls sort order and `<lastmod>` in sitemap) |
| `sticky` | Optional | `true` to pin under **Pinned Announcements**, otherwise `false` |
| `image` | Optional | Cover banner + Discord/WhatsApp `og:image` path (e.g., `/forum/pic.png` or full `https://...`) |
| `show_cover` | Optional | `true` (default) displays `image` as a banner in the post; `false` uses it for link previews only |
