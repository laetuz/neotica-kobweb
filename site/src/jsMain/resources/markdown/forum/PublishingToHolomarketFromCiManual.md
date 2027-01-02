---
layout: .components.layouts.ForumPostLayout
title: "Publishing to HoloMarket from your CI/CD — the Manual Way"
summary: "Prefer to wire it yourself? Add one curl step to GitHub Actions or any CI to push release APKs to HoloMarket. No API keys or secrets; accepted builds become moderation drafts for owner approval."
topic: HoloMarket
tags: HoloMarket, CI/CD, GitHub Actions, Manual
prefix: Guide
author: Martin
role: Neotica Maintainer
date: "2027-01-02"
sticky: false
image: /projects/holomarket/og-catalog.png
show_cover: false
---

If you would rather see and control exactly what gets added to your workflow, the manual setup is one `curl` step. Every accepted build becomes a **review draft** in HoloMarket's moderation queue, and a HoloMarket owner approves it before it goes live. **No API keys or secrets.**

## Endpoint

```text
POST https://<public-host>/publish      (e.g. https://public.neotica.id/publish)
Content-Type: multipart/form-data
```

Public, no authentication. Rate-limited to 10 requests per minute per IP. Max APK size is 100 MB.

## Add the GitHub Actions step

```yaml
# ...after your release APK is built...
- name: Publish to HoloMarket
  if: github.ref_type == 'tag'
  run: |
    curl -fsS -o /tmp/holomarket-response.txt -w "HTTP %{http_code}\n" \
      -X POST "https://<public-host>/publish" \
      -F "file=@app/build/outputs/apk/release/app-release.apk" \
      -F "repository=${{ github.repository }}" \
      -F "tag=${{ github.ref_name }}"
```

That's it: no `id-token`, no token, no audience, and no enrollment.

## How it works

1. Your CI uploads the APK, plus optional `repository`, `tag`, and `changelog`.
2. HoloMarket parses the APK to read the package name, version, and SDK bounds. Then:
   - not newer than the published version → `200` no-op;
   - same version already awaiting review → `200` no-op;
   - otherwise → creates a moderation draft (`202`).
3. A HoloMarket owner reviews the draft and approves it to publish.

Nothing goes live without owner approval.

## Fields

| Field | Required | Notes |
| --- | --- | --- |
| `file` | yes (unless fetching) | The built APK. |
| `repository` | no | Self-reported `owner/repo` audit label. Also enables fetch mode. |
| `tag` | no | Release tag. |
| `changelog` | no | Release notes for the version. |
| `title`, `description`, `developer`, `categories`, `screenshots` | no | Used only when creating a new app draft. |

**Fetch mode:** omit `file` and send `repository` (and optionally `tag`) and HoloMarket downloads the APK asset from that GitHub release. Public repos only; upload the file for private repos.

## Responses

| Status | Body | Meaning |
| --- | --- | --- |
| `202` | `{ "id": "...", "status": "PENDING" }` | Draft created, awaiting owner review |
| `200` | `{ "created": false, "reason": "version_not_newer", "latest_version_code": N }` | Version isn't newer; nothing to do |
| `200` | `{ "created": false, "reason": "already_pending", "id": "..." }` | Same version already awaiting review |
| `400` | error text | Invalid APK or package mismatch |
| `404` | error text | Fetch mode: no release/APK found |
| `429` | — | Rate limited, retry later |

`202` and `200` are both successful; treat the job as green.

## Troubleshooting

- **`400` package mismatch:** the APK's `applicationId` doesn't match the app's package name on HoloMarket.
- **`200` `version_not_newer`:** bump `versionCode` in `build.gradle(.kts)`.
- **`200` `already_pending`:** the same version is already awaiting owner review; no action needed.
- **APK not found:** check that the `-F "file=@..."` path matches your release output.
- **`429`:** wait and retry later.

Want to let your coding agent do this instead? Read the [agentic setup post](/forum/publishing-to-holomarket-from-ci-agentic) or the [full CI/CD publishing guide](/guides/publish-to-holomarket-from-ci).
