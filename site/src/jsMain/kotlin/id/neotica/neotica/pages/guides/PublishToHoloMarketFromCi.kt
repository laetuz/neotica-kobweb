package id.neotica.neotica.pages.guides

import androidx.compose.runtime.*
import com.varabyte.kobweb.compose.css.Cursor
import com.varabyte.kobweb.compose.css.FontWeight
import com.varabyte.kobweb.compose.css.Overflow
import com.varabyte.kobweb.compose.css.TextAlign
import com.varabyte.kobweb.compose.css.TextDecorationLine
import com.varabyte.kobweb.compose.foundation.layout.Arrangement
import com.varabyte.kobweb.compose.foundation.layout.Box
import com.varabyte.kobweb.compose.foundation.layout.Column
import com.varabyte.kobweb.compose.foundation.layout.Row
import com.varabyte.kobweb.compose.ui.Alignment
import com.varabyte.kobweb.compose.ui.Modifier
import com.varabyte.kobweb.compose.ui.graphics.Color
import com.varabyte.kobweb.compose.ui.modifiers.*
import com.varabyte.kobweb.compose.ui.styleModifier
import com.varabyte.kobweb.compose.ui.toAttrs
import com.varabyte.kobweb.core.Page
import com.varabyte.kobweb.core.data.add
import com.varabyte.kobweb.core.init.InitRoute
import com.varabyte.kobweb.core.init.InitRouteContext
import com.varabyte.kobweb.core.layout.Layout
import com.varabyte.kobweb.silk.components.navigation.Link
import com.varabyte.kobweb.silk.components.text.SpanText
import id.neotica.neotica.components.NeoColor
import id.neotica.neotica.components.layouts.NeoLayoutData
import id.neotica.neotica.components.retro.RetroColor
import id.neotica.neotica.components.retro.retroBevel
import org.jetbrains.compose.web.css.FlexWrap
import org.jetbrains.compose.web.css.LineStyle
import org.jetbrains.compose.web.css.cssRem
import org.jetbrains.compose.web.css.px
import org.jetbrains.compose.web.dom.A
import org.jetbrains.compose.web.dom.Li
import org.jetbrains.compose.web.dom.Ol
import org.jetbrains.compose.web.dom.P
import org.jetbrains.compose.web.dom.Table
import org.jetbrains.compose.web.dom.Tbody
import org.jetbrains.compose.web.dom.Td
import org.jetbrains.compose.web.dom.Text
import org.jetbrains.compose.web.dom.Th
import org.jetbrains.compose.web.dom.Thead
import org.jetbrains.compose.web.dom.Tr
import org.jetbrains.compose.web.dom.Ul

private const val PAGE_TITLE = "Publishing to HoloMarket from your CI/CD"
private const val SEO_TITLE = "Publishing to HoloMarket from CI/CD (GitHub Actions) | HoloMarket Legacy Android App Store"
private const val SEO_DESCRIPTION = "Push APKs to HoloMarket from GitHub Actions or any CI with a single curl step. No API keys or secrets. Every accepted build becomes a review draft in HoloMarket's moderation queue."

private const val AGENT_MARKDOWN_PATH = "/projects/holomarket/developer-publishing.md"
private const val AGENT_MARKDOWN_GITHUB_URL = "https://github.com/neotica/HoloMarket/blob/main/docs/developer-publishing.md"

private val AGENT_PROMPT = """
Read the HoloMarket publishing guide and wire HoloMarket release publishing into this repository's CI.

- Find where the release APK is built and what its output path is.
- Add a step that uploads the release APK to https://public.neotica.id/publish on tag pushes, following the guide's curl step.
- Do not add any API keys, tokens, or secrets.
- Make sure versionCode is bumped when needed so the new build is newer than the published version.
- Show me the diff and explain how to test it.
""".trim()

private val AGENT_FETCH_PROMPT = """
Configure HoloMarket publishing in fetch mode instead of uploading the APK file: send repository and tag (no file field), since this repository publishes a public GitHub release. Follow the HoloMarket publishing guide and do not add any secrets.
""".trim()

private const val ENDPOINT_CODE = """
POST https://<public-host>/publish      (e.g. https://public.neotica.id/publish)
Content-Type: multipart/form-data

Public, no authentication. Rate-limited (10/min per IP). Max APK 100 MB.
"""

private const val GITHUB_ACTIONS_STEP = """
# ...after your release APK is built...
- name: Publish to HoloMarket
  if: github.ref_type == 'tag'
  run: |
    curl -fsS -o /tmp/holomarket-response.txt -w "HTTP %{http_code}\n" \
      -X POST "https://<public-host>/publish" \
      -F "file=@app/build/outputs/apk/release/app-release.apk" \
      -F "repository=${'$'}{{ github.repository }}" \
      -F "tag=${'$'}{{ github.ref_name }}"
"""

private data class CiFaqItem(
    val question: String,
    val answer: String,
)

private val CI_FAQS = listOf(
    CiFaqItem(
        question = "Do I need API keys or secrets to publish to HoloMarket from CI?",
        answer = "No. The HoloMarket publish endpoint is public and requires no authentication, API keys, id-token, audience, or enrollment. Upload the built APK with a single multipart curl request and every accepted build becomes a moderation draft that a HoloMarket owner must approve before it goes live."
    ),
    CiFaqItem(
        question = "What happens after my CI uploads an APK to HoloMarket?",
        answer = "HoloMarket parses the uploaded APK to read the package name, version, and SDK bounds (min, target, and max). If the version is not newer than the published version or the same version is already awaiting review, HoloMarket returns 200 as a no-op. Otherwise it creates a moderation draft and returns 202 with the draft id and PENDING status."
    ),
    CiFaqItem(
        question = "What is HoloMarket publish fetch mode?",
        answer = "Fetch mode lets CI omit the file field and send repository (and optionally tag) instead. HoloMarket then downloads the APK asset from that GitHub release. Fetch mode works for public repositories only; for private repositories upload the APK file directly."
    ),
    CiFaqItem(
        question = "Why does HoloMarket return 200 version_not_newer?",
        answer = "The uploaded APK's versionCode is not newer than the version already published on HoloMarket. Bump versionCode in build.gradle or build.gradle.kts and run the CI job again."
    ),
    CiFaqItem(
        question = "What does 400 package mismatch mean when publishing to HoloMarket?",
        answer = "The built APK's applicationId does not match the app's package name on HoloMarket. Check the applicationId in your release build configuration and upload the APK for the correct app."
    ),
)

private val CI_FAQ_JSON_LD = """
{
  "@context": "https://schema.org",
  "@type": "FAQPage",
  "mainEntity": [
    {
      "@type": "Question",
      "name": "Do I need API keys or secrets to publish to HoloMarket from CI?",
      "acceptedAnswer": {
        "@type": "Answer",
        "text": "No. The HoloMarket publish endpoint is public and requires no authentication, API keys, id-token, audience, or enrollment. Upload the built APK with a single multipart curl request and every accepted build becomes a moderation draft that a HoloMarket owner must approve before it goes live."
      }
    },
    {
      "@type": "Question",
      "name": "What happens after my CI uploads an APK to HoloMarket?",
      "acceptedAnswer": {
        "@type": "Answer",
        "text": "HoloMarket parses the uploaded APK to read the package name, version, and SDK bounds (min, target, and max). If the version is not newer than the published version or the same version is already awaiting review, HoloMarket returns 200 as a no-op. Otherwise it creates a moderation draft and returns 202 with the draft id and PENDING status."
      }
    },
    {
      "@type": "Question",
      "name": "What is HoloMarket publish fetch mode?",
      "acceptedAnswer": {
        "@type": "Answer",
        "text": "Fetch mode lets CI omit the file field and send repository (and optionally tag) instead. HoloMarket then downloads the APK asset from that GitHub release. Fetch mode works for public repositories only; for private repositories upload the APK file directly."
      }
    }
  ]
}
""".trimIndent()

@InitRoute
fun initPublishCiGuide(ctx: InitRouteContext) {
    ctx.data.add(NeoLayoutData(SEO_TITLE))
}

@Page(routeOverride = "/guides/publish-to-holomarket-from-ci")
@Layout(".components.layouts.NeoPageLayout")
@Composable
fun PublishToHoloMarketFromCiPage() {
    HoloMarketGuideShell(
        title = PAGE_TITLE,
        seoTitle = SEO_TITLE,
        description = SEO_DESCRIPTION,
        canonicalPath = HoloMarketGuideInfo.ROUTE_PUBLISH_CI,
        introSummary = "Push APKs to HoloMarket from GitHub Actions or any CI. Two ways: let your coding agent add the workflow with the one-click markdown guide and suggested prompts (recommended), or follow the manual curl walkthrough below. No API keys or secrets are required, and a HoloMarket owner approves every draft.",
        jsonLdId = "holomarket-publish-ci-faq-jsonld",
        jsonLdContent = CI_FAQ_JSON_LD,
    ) {
        GuideSection {
            GuideH2("Way 1 \u00B7 Agentic (recommended)")
            GuideAnswerBox(
                "Download the HoloMarket agent instructions markdown from the HoloMarket repository, paste it to your coding agent with the prompt below, and your agent will add the publishing step to your CI workflow. No API keys or secrets are required, and nothing goes live until a HoloMarket owner reviews and approves the moderation draft."
            )
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .backgroundColor(NeoColor.backgroundPrimaryTransparent)
                    .border(2.px, LineStyle.Solid, RetroColor.steelBlue.copy(alpha = 100))
                    .borderRadius(4.px)
                    .padding(1.1.cssRem)
                    .boxShadow(2.px, 2.px, color = Color.rgb(0, 0, 0).copy(alpha = 115))
            ) {
                Column(modifier = Modifier.fillMaxWidth().gap(0.65.cssRem)) {
                    SpanText(
                        text = "One-click agent instructions",
                        modifier = Modifier.fontSize(1.22.cssRem).fontWeight(FontWeight.Bold).color(RetroColor.babyBlue)
                    )
                    SpanText(
                        text = "Download the markdown file, then paste it to your coding agent together with a prompt below. Mirrored from HoloMarket's docs/developer-publishing.md.",
                        modifier = Modifier.fontSize(1.02.cssRem).lineHeight(1.45).color(RetroColor.cream)
                    )
                    Row(
                        modifier = Modifier.fillMaxWidth().gap(0.65.cssRem).flexWrap(FlexWrap.Wrap),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        A(
                            href = AGENT_MARKDOWN_PATH,
                            attrs = Modifier
                                .retroBevel(RetroColor.babyBlue)
                                .padding(leftRight = 1.1.cssRem, topBottom = 0.45.cssRem)
                                .cursor(Cursor.Pointer)
                                .toAttrs { attr("download", "developer-publishing.md") }
                        ) {
                            SpanText(
                                text = "\u2B07 Download agent instructions (.md)",
                                modifier = Modifier
                                    .fontSize(1.05.cssRem)
                                    .fontWeight(FontWeight.Bold)
                                    .color(NeoColor.backgroundPrimary)
                                    .textDecorationLine(TextDecorationLine.None)
                            )
                        }
                        Link(
                            text = "View source on GitHub \u2197",
                            path = AGENT_MARKDOWN_GITHUB_URL,
                            modifier = Modifier
                                .fontSize(1.cssRem)
                                .fontWeight(FontWeight.Bold)
                                .color(RetroColor.skyBlue)
                        )
                    }
                }
            }
            GuideH3("Suggested prompt")
            CopyablePrompt(AGENT_PROMPT)
            GuideH3("Optional prompt: fetch mode (public repos)")
            CopyablePrompt(AGENT_FETCH_PROMPT)
            GuideH3("What your agent will do")
            GuideBulletList(
                listOf(
                    "Find your release APK output path and current versionCode.",
                    "Add a tag-triggered step that uploads the APK to https://public.neotica.id/publish using the guide's curl step.",
                    "Keep the workflow free of API keys, tokens, and secrets.",
                    "Bump versionCode when needed so the build is newer than the published version.",
                )
            )
            GuideParagraph(
                "After your agent finishes, push a tag and check the CI logs for HTTP 202 (draft created) or 200 (no-op). A HoloMarket owner reviews the draft before anything is published. Prefer to wire the curl step yourself? See Way 2 below."
            )
        }

        GuideSection {
            GuideH2("Way 2 \u00B7 Manual setup")
            GuideAnswerBox(
                "Prefer to add the step yourself? Follow the manual walkthrough below: the endpoint, the GitHub Actions curl step, how drafts and no-ops work, all fields, responses, and troubleshooting."
            )
        }

        GuideSection {
            GuideH2("Manual: Endpoint")
            GuideAnswerBox(
                "The HoloMarket publish endpoint accepts APKs over a single public multipart POST. No authentication, secrets, or enrollment are needed. Requests are rate-limited to 10 per minute per IP, and the maximum APK size is 100 MB."
            )
            GuideCodeBlock(ENDPOINT_CODE.trim())
        }

        GuideSection {
            GuideH2("Add the step")
            GuideParagraph(
                "Add one step to your workflow after the release APK is built. This GitHub Actions example runs only on tag pushes:"
            )
            GuideCodeBlock(GITHUB_ACTIONS_STEP.trim())
            GuideParagraph(
                "That's it. No id-token, no token, no audience, and no enrollment."
            )
        }

        GuideSection {
            GuideH2("How it works")
            GuideAnswerBox(
                "Your CI uploads the APK to HoloMarket. HoloMarket parses the APK and either returns a no-op if the version is not newer or already pending, or creates a moderation draft. Nothing goes live until a HoloMarket owner reviews and approves the draft."
            )
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .backgroundColor(NeoColor.backgroundPrimaryTransparent)
                    .border(2.px, LineStyle.Solid, RetroColor.steelBlue.copy(alpha = 100))
                    .borderRadius(4.px)
                    .padding(1.2.cssRem)
                    .boxShadow(2.px, 2.px, color = Color.rgb(0, 0, 0).copy(alpha = 115))
            ) {
                Ol(
                    attrs = Modifier
                        .margin(0.px)
                        .padding(left = 1.4.cssRem)
                        .fontSize(1.06.cssRem)
                        .lineHeight(1.65)
                        .color(NeoColor.white)
                        .toAttrs()
                ) {
                    Li(attrs = Modifier.margin(bottom = 0.75.cssRem).toAttrs()) {
                        Text("Your CI uploads the APK, plus optional repository, tag, and changelog fields.")
                    }
                    Li(attrs = Modifier.margin(bottom = 0.6.cssRem).toAttrs()) {
                        Text("HoloMarket parses the APK to read the package name, version, and SDK bounds (min, target, max). The owner sees them on the draft. Then:")
                        Ul(
                            attrs = Modifier
                                .margin(top = 0.4.cssRem)
                                .padding(left = 1.2.cssRem)
                                .toAttrs()
                        ) {
                            Li { Text("not newer than the published version: 200 no-op;") }
                            Li { Text("same version already awaiting review: 200 no-op;") }
                            Li { Text("otherwise: creates a moderation draft (202).") }
                        }
                    }
                    Li {
                        Text("A HoloMarket owner reviews the draft in the admin moderation list and approves it to publish.")
                    }
                }
            }
            GuideParagraph("Nothing goes live without owner approval.")
        }

        GuideSection {
            GuideH2("Fields")
            GuideTable(
                headers = listOf("Field", "Required", "Notes"),
                rows = listOf(
                    listOf("file", "yes (unless fetching)", "The built APK."),
                    listOf("repository", "no", "Self-reported owner/repo, stored as an audit label. Also enables fetch mode."),
                    listOf("tag", "no", "Release tag."),
                    listOf("changelog", "no", "Release notes for the version."),
                    listOf(
                        "title, description, developer, categories, screenshots",
                        "no",
                        "Used only when creating a new app draft.",
                    ),
                ),
            )
            GuideH3("Fetch mode (optional)")
            GuideParagraph(
                "Omit file and send repository (and optionally tag) and HoloMarket downloads the APK asset from that GitHub release. Public repos only. Uploading the file works for private repos."
            )
        }

        GuideSection {
            GuideH2("Responses")
            GuideTable(
                headers = listOf("Status", "Body", "Meaning"),
                rows = listOf(
                    listOf("202", "{ \"id\": \"...\", \"status\": \"PENDING\" }", "Draft created, awaiting owner review"),
                    listOf(
                        "200",
                        "{ \"created\": false, \"reason\": \"version_not_newer\", \"latest_version_code\": N }",
                        "Version isn't newer; nothing to do",
                    ),
                    listOf(
                        "200",
                        "{ \"created\": false, \"reason\": \"already_pending\", \"id\": \"...\" }",
                        "Same version already awaiting review",
                    ),
                    listOf("400", "error text", "Invalid APK or package mismatch"),
                    listOf("404", "error text", "Fetch mode: no release/APK found"),
                    listOf("429", "none", "Rate limited, retry later"),
                ),
            )
            GuideParagraph("202 and 200 are both successful; treat the job as green.")
        }

        GuideSection {
            GuideH2("Notes")
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .backgroundColor(NeoColor.backgroundPrimaryTransparent)
                    .border(2.px, LineStyle.Solid, RetroColor.steelBlue.copy(alpha = 95))
                    .borderRadius(4.px)
                    .padding(1.1.cssRem)
            ) {
                Ul(
                    attrs = Modifier
                        .margin(0.px)
                        .padding(left = 1.4.cssRem)
                        .fontSize(1.04.cssRem)
                        .lineHeight(1.6)
                        .color(RetroColor.cream)
                        .toAttrs()
                ) {
                    Li(attrs = Modifier.margin(bottom = 0.5.cssRem).toAttrs()) {
                        Text("No auth, no secrets. The endpoint is public; every push is moderated.")
                    }
                    Li(attrs = Modifier.margin(bottom = 0.5.cssRem).toAttrs()) {
                        Text("Only newer versions create drafts; re-runs while a draft is pending are no-ops.")
                    }
                    Li(attrs = Modifier.margin(bottom = 0.5.cssRem).toAttrs()) {
                        Text("Private repos: upload the APK (the default). Fetch mode needs a public release.")
                    }
                    Li {
                        Text("repository is a self-reported label (not verified) used for auditing.")
                    }
                }
            }
        }

        GuideSection {
            GuideH2("Troubleshooting")
            GuideAnswerBox(
                "Most CI publishing issues come down to an old versionCode, a pending draft, a mismatched applicationId, a wrong APK path, or rate limiting. Check the status code and response body shown above."
            )
            Column(modifier = Modifier.fillMaxWidth().gap(0.85.cssRem)) {
                CI_FAQS.drop(3).forEach { faq ->
                    GuideFaqCard(faq)
                }
                GuideFaqCard(
                    CiFaqItem(
                        question = "200 no-op (already_pending)",
                        answer = "The same version is already awaiting owner review. No action is needed."
                    )
                )
                GuideFaqCard(
                    CiFaqItem(
                        question = "APK not found",
                        answer = "Check that the -F \"file=@...\" path matches your release output path."
                    )
                )
                GuideFaqCard(
                    CiFaqItem(
                        question = "429 rate limited",
                        answer = "The endpoint allows 10 requests per minute per IP. Wait and retry later."
                    )
                )
            }
        }

        GuideSection {
            GuideH2("Frequently Asked Questions")
            Column(modifier = Modifier.fillMaxWidth().gap(0.85.cssRem)) {
                CI_FAQS.take(3).forEach { faq ->
                    GuideFaqCard(faq)
                }
            }
            P(
                attrs = Modifier
                    .margin(0.px)
                    .fontSize(1.05.cssRem)
                    .lineHeight(1.6)
                    .color(NeoColor.white)
                    .toAttrs()
            ) {
                Text("Need help installing the store itself? Read our ")
                Link(
                    text = "guide to installing apps without Google Play Store",
                    path = HoloMarketGuideInfo.ROUTE_HOW_TO_INSTALL,
                    modifier = Modifier.color(RetroColor.skyBlue)
                )
                Text(" or compare ")
                Link(
                    text = "app stores for old Android phones",
                    path = HoloMarketGuideInfo.ROUTE_BEST_STORES,
                    modifier = Modifier.color(RetroColor.skyBlue)
                )
                Text(".")
            }
        }
    }
}

@Composable
private fun GuideBulletList(items: List<String>) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .backgroundColor(NeoColor.backgroundPrimaryTransparent)
            .border(2.px, LineStyle.Solid, RetroColor.steelBlue.copy(alpha = 95))
            .borderRadius(4.px)
            .padding(1.1.cssRem)
    ) {
        Ul(
            attrs = Modifier
                .margin(0.px)
                .padding(left = 1.4.cssRem)
                .fontSize(1.04.cssRem)
                .lineHeight(1.6)
                .color(RetroColor.cream)
                .toAttrs()
        ) {
            items.forEach { item ->
                Li(attrs = Modifier.margin(bottom = 0.45.cssRem).toAttrs()) {
                    Text(item)
                }
            }
        }
    }
}

@Composable
private fun CopyablePrompt(code: String) {
    var copied by remember { mutableStateOf(false) }
    Column(modifier = Modifier.fillMaxWidth().gap(0.4.cssRem)) {
        GuideCodeBlock(code)
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.End,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .retroBevel(if (copied) RetroColor.skyBlue else RetroColor.steelBlue)
                    .padding(leftRight = 0.8.cssRem, topBottom = 0.3.cssRem)
                    .cursor(Cursor.Pointer)
                    .onClick {
                        copyToClipboard(code) { copied = true }
                    }
            ) {
                SpanText(
                    text = if (copied) "Copied!" else "Copy prompt",
                    modifier = Modifier
                        .fontSize(0.95.cssRem)
                        .fontWeight(FontWeight.Bold)
                        .color(NeoColor.backgroundPrimary)
                )
            }
        }
    }
}

private fun copyToClipboard(text: String, onCopied: () -> Unit) {
    try {
        val nav: dynamic = js("window.navigator")
        if (nav.clipboard != null) {
            nav.clipboard.writeText(text).then({ onCopied() })
        }
    } catch (_: Throwable) {
    }
}

@Composable
private fun GuideFaqCard(faq: CiFaqItem) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .backgroundColor(NeoColor.backgroundPrimaryTransparent)
            .border(2.px, LineStyle.Solid, RetroColor.steelBlue.copy(alpha = 90))
            .borderRadius(4.px)
            .padding(leftRight = 1.1.cssRem, topBottom = 0.9.cssRem)
            .boxShadow(2.px, 2.px, color = Color.rgb(0, 0, 0).copy(alpha = 110))
    ) {
        Column(modifier = Modifier.fillMaxWidth().gap(0.45.cssRem)) {
            GuideH3(faq.question)
            GuideParagraph(faq.answer)
        }
    }
}

