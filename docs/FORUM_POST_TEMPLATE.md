# Adding a New Neotica Forum Post

You can publish a new post to `https://neotica.id/forum/<your-slug>` simply by adding a single `.md` file—**no Kotlin code edits required**.

## 1. Where to Upload
Place your Markdown file in:

```text
site/src/jsMain/resources/markdown/forum/<your-post-slug>.md
```

Use lowercase kebab-case for the filename (for example `why-holo-ui-aged-well.md`). Kobweb automatically publishes it at:

```text
https://neotica.id/forum/why-holo-ui-aged-well
```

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
---

Opening paragraph goes here. Avoid adding a top `# H1` heading in the body—the layout already renders `title` as the page `<h1>`.

## First Section Heading

Write standard Markdown:

- Bullet lists and numbered lists
- **Bold**, *italic*, and `inline code`
- [Internal links](/holomarket) and external links
- Tables, blockquotes (`>`), and fenced code blocks
```

---

## 3. Frontmatter Field Reference

| Field | Required | Allowed / Recommended Values |
| --- | --- | --- |
| `layout` | Yes | Always `.components.layouts.ForumPostLayout` |
| `title` | Yes | Wrap in `"quotes"` if it contains a colon (`:`) |
| `summary` | Recommended | 1–2 sentences used for the board excerpt, TL;DR callout, and SEO `<meta name="description">` |
| `topic` | Yes | `HoloMarket`, `Neoverse`, `MiniDroid`, `Legacy Android`, or `Ecosystem` |
| `tags` | Optional | Comma-separated tags (e.g., `Legacy Android, Engineering`) |
| `prefix` | Optional | Badge label: `Opinion`, `Devlog`, `Discussion`, `Release`, `Announcement`, or `Guide` |
| `author` | Optional | Defaults to `Martin` |
| `role` | Optional | Defaults to `Neotica Maintainer` |
| `date` | Recommended | ISO date in quotes: `"YYYY-MM-DD"` (controls sort order and `<lastmod>` in sitemap) |
| `sticky` | Optional | `true` to pin under **Pinned Announcements**, otherwise `false` |
