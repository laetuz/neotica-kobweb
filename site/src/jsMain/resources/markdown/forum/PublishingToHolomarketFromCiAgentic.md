---
layout: .components.layouts.ForumPostLayout
title: "Publishing to HoloMarket from your CI/CD — the Agentic Way"
summary: "Download one markdown file from the HoloMarket repo, paste it to your coding agent with our suggested prompt, and let the agent wire tag-triggered APK publishing into your GitHub Actions workflow. No API keys or secrets."
topic: HoloMarket
tags: HoloMarket, CI/CD, Agentic, GitHub Actions
prefix: Guide
author: Martin
role: Neotica Maintainer
date: "2027-01-02"
sticky: false
image: /projects/holomarket/og-catalog.png
show_cover: true
---

Most of us now keep a coding agent open while working on a repo. So instead of hand-copying `curl` flags into a workflow, HoloMarket ships a markdown instruction file that you can hand straight to your agent. The agent reads it, finds your release APK output, and adds the publishing step for you.

Every accepted build becomes a **review draft** in HoloMarket's moderation queue, and a HoloMarket owner approves it before it goes live. **No API keys or secrets are involved.**

## Step 1: Download the agent instructions

[⬇ Download developer-publishing.md from HoloMarket](https://raw.githubusercontent.com/neotica/HoloMarket/main/docs/developer-publishing.md)

Prefer to read it on GitHub first? [View docs/developer-publishing.md in the HoloMarket repo](https://github.com/neotica/HoloMarket/blob/main/docs/developer-publishing.md).

## Step 2: Paste it to your agent with this prompt

```text
Read the HoloMarket publishing guide and wire HoloMarket release publishing into this repository's CI.

- Find where the release APK is built and what its output path is.
- Add a step that uploads the release APK to https://public.neotica.id/publish on tag pushes, following the guide's curl step.
- Do not add any API keys, tokens, or secrets.
- Make sure versionCode is bumped when needed so the new build is newer than the published version.
- Show me the diff and explain how to test it.
```

Using public GitHub Releases and want the agent to configure fetch mode instead of uploading the file? Use this prompt:

```text
Configure HoloMarket publishing in fetch mode instead of uploading the APK file: send repository and tag (no file field), since this repository publishes a public GitHub release. Follow the HoloMarket publishing guide and do not add any secrets.
```

## What the agent should do

- Locate your release APK output path and check the current `versionCode`.
- Add a tag-triggered workflow step that POSTs the APK to `https://public.neotica.id/publish`.
- Leave your workflow free of API keys, tokens, and secrets.
- Bump `versionCode` if the build would not be newer than the published version.

## After the agent finishes

Push a tag and check the Action logs. You will see either HTTP `202` (moderation draft created) or HTTP `200` (no-op because the version is not newer or is already pending). `202` and `200` are both successful, so the job stays green.

Then wait for a HoloMarket owner to review and approve the draft. Nothing is published automatically.

Want the full reference, including fields, responses, and troubleshooting? Read the [complete CI/CD publishing guide](/guides/publish-to-holomarket-from-ci) or the [manual setup post](/forum/publishing-to-holomarket-from-ci-manual).
