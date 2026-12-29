package id.neotica.neotica.components.layouts

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import com.varabyte.kobweb.compose.css.Cursor
import com.varabyte.kobweb.compose.css.FontWeight
import com.varabyte.kobweb.compose.css.ObjectFit
import com.varabyte.kobweb.compose.css.Overflow
import com.varabyte.kobweb.compose.css.TextAlign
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
import com.varabyte.kobweb.core.PageContext
import com.varabyte.kobweb.core.layout.Layout
import com.varabyte.kobweb.silk.components.graphics.Image
import com.varabyte.kobweb.silk.components.navigation.Link
import com.varabyte.kobweb.silk.components.navigation.UncoloredLinkVariant
import com.varabyte.kobweb.silk.components.navigation.UndecoratedLinkVariant
import com.varabyte.kobweb.silk.components.text.SpanText
import com.varabyte.kobweb.silk.style.CssStyle
import com.varabyte.kobweb.silk.style.breakpoint.Breakpoint
import com.varabyte.kobweb.silk.style.toAttrs
import com.varabyte.kobwebx.markdown.markdown
import id.neotica.neotica.pages.forum.ForumBadge
import id.neotica.neotica.pages.forum.ForumFooter
import id.neotica.neotica.pages.forum.ForumTheme
import id.neotica.neotica.pages.forum.ForumTopBar
import id.neotica.neotica.pages.forum.ForumTopicIcon
import id.neotica.neotica.pages.forum.GENERATED_FORUM_POSTS
import id.neotica.neotica.pages.forum.formatForumDate
import id.neotica.neotica.pages.forum.topicLandingPath
import id.neotica.neotica.pages.guides.HoloMarketGuideInfo
import id.neotica.neotica.pages.guides.TimeElement
import id.neotica.neotica.pages.guides.injectHoloMarketSeoHead
import id.neotica.neotica.utils.Constants
import id.neotica.neotica.utils.trackAiPageView
import org.jetbrains.compose.web.css.DisplayStyle
import org.jetbrains.compose.web.css.FlexWrap
import org.jetbrains.compose.web.css.LineStyle
import org.jetbrains.compose.web.css.px
import org.jetbrains.compose.web.css.vh
import org.jetbrains.compose.web.dom.Article
import org.jetbrains.compose.web.dom.Div
import org.jetbrains.compose.web.dom.H1
import org.jetbrains.compose.web.dom.H2
import org.jetbrains.compose.web.dom.Header
import org.jetbrains.compose.web.dom.Main
import org.jetbrains.compose.web.dom.Nav
import org.jetbrains.compose.web.dom.P
import org.jetbrains.compose.web.dom.Section
import org.jetbrains.compose.web.dom.Span
import org.jetbrains.compose.web.dom.Text

val ForumThreadGridStyle = CssStyle {
    base {
        Modifier
            .fillMaxWidth()
            .display(DisplayStyle.Grid)
            .styleModifier {
                property("grid-template-columns", "1fr")
            }
    }
    Breakpoint.MD {
        Modifier.styleModifier {
            property("grid-template-columns", "190px 1fr")
        }
    }
}

val ForumAuthorPanelStyle = CssStyle {
    base {
        Modifier
            .backgroundColor(ForumTheme.surfaceDeep)
            .padding(top = 14.px, right = 16.px, bottom = 14.px, left = 16.px)
            .styleModifier {
                property("border-bottom", "1px solid #2E3668")
            }
    }
    Breakpoint.MD {
        Modifier
            .padding(top = 18.px, right = 14.px, bottom = 18.px, left = 14.px)
            .styleModifier {
                property("border-bottom", "none")
                property("border-right", "1px solid #2E3668")
            }
    }
}

val ForumMarkdownStyle = CssStyle {
    base {
        Modifier
            .fillMaxWidth()
            .color(ForumTheme.textBody)
            .fontSize(15.px)
            .lineHeight(1.7)
    }
    cssRule("h1") {
        Modifier.display(DisplayStyle.None)
    }
    cssRule("h2") {
        Modifier
            .margin(top = 22.px, right = 0.px, bottom = 10.px, left = 0.px)
            .fontSize(18.px)
            .fontWeight(FontWeight.Bold)
            .color(Color.rgb(0xB4, 0xC3, 0xFF))
            .padding(bottom = 5.px)
            .styleModifier { property("border-bottom", "1px solid #2E376B") }
    }
    cssRule("h3") {
        Modifier
            .margin(top = 18.px, right = 0.px, bottom = 8.px, left = 0.px)
            .fontSize(16.px)
            .fontWeight(FontWeight.Bold)
            .color(Color.rgb(0xD8, 0xE0, 0xFF))
    }
    cssRule("p") {
        Modifier.margin(top = 0.px, right = 0.px, bottom = 13.px, left = 0.px)
    }
    cssRule("a") {
        Modifier.color(ForumTheme.link)
    }
    cssRule("ul") {
        Modifier
            .margin(top = 0.px, right = 0.px, bottom = 14.px, left = 0.px)
            .padding(left = 22.px)
    }
    cssRule("ol") {
        Modifier
            .margin(top = 0.px, right = 0.px, bottom = 14.px, left = 0.px)
            .padding(left = 22.px)
    }
    cssRule("li") {
        Modifier.margin(bottom = 6.px)
    }
    cssRule("blockquote") {
        Modifier
            .margin(top = 12.px, right = 0.px, bottom = 14.px, left = 0.px)
            .padding(top = 10.px, right = 14.px, bottom = 10.px, left = 14.px)
            .backgroundColor(Color.rgb(0x22, 0x28, 0x54))
            .color(Color.rgb(0xF0, 0xF4, 0xFF))
            .styleModifier {
                property("border-left", "4px solid #5D6EE0")
                property("border-radius", "0 4px 4px 0")
            }
    }
    cssRule("code") {
        Modifier
            .backgroundColor(Color.rgb(0x12, 0x15, 0x2A))
            .color(Color.rgb(0xC5, 0xD2, 0xFF))
            .padding(top = 1.px, right = 5.px, bottom = 1.px, left = 5.px)
            .borderRadius(3.px)
            .fontFamily("IBM Plex Mono", "monospace")
            .fontSize(13.px)
    }
    cssRule("pre") {
        Modifier
            .backgroundColor(Color.rgb(0x11, 0x14, 0x28))
            .border(1.px, LineStyle.Solid, ForumTheme.border)
            .borderRadius(4.px)
            .padding(12.px)
            .overflow(Overflow.Auto)
            .margin(top = 10.px, right = 0.px, bottom = 14.px, left = 0.px)
    }
    cssRule("pre code") {
        Modifier
            .backgroundColor(Color.rgba(0, 0, 0, 0))
            .padding(0.px)
    }
    cssRule("table") {
        Modifier
            .fillMaxWidth()
            .margin(top = 12.px, right = 0.px, bottom = 16.px, left = 0.px)
            .fontSize(13.px)
            .styleModifier { property("border-collapse", "collapse") }
    }
    cssRule("th") {
        Modifier
            .backgroundColor(Color.rgb(0x25, 0x2C, 0x5C))
            .color(Color.rgb(0xDC, 0xE3, 0xFF))
            .textAlign(TextAlign.Left)
            .padding(top = 8.px, right = 10.px, bottom = 8.px, left = 10.px)
            .border(1.px, LineStyle.Solid, ForumTheme.border)
    }
    cssRule("td") {
        Modifier
            .padding(top = 7.px, right = 10.px, bottom = 7.px, left = 10.px)
            .border(1.px, LineStyle.Solid, Color.rgb(0x2D, 0x35, 0x66))
            .color(Color.rgb(0xD4, 0xDC, 0xF5))
    }
    cssRule("hr") {
        Modifier
            .margin(top = 18.px, right = 0.px, bottom = 18.px, left = 0.px)
            .styleModifier {
                property("border", "none")
                property("border-top", "1px solid #2E376B")
            }
    }
    cssRule("img") {
        Modifier
            .display(DisplayStyle.Block)
            .borderRadius(4.px)
            .border(1.px, LineStyle.Solid, ForumTheme.border)
            .margin(top = 14.px, right = 0.px, bottom = 14.px, left = 0.px)
            .styleModifier {
                property("max-width", "100%")
                property("height", "auto")
                property("box-shadow", "0 2px 8px rgba(0, 0, 0, 0.35)")
            }
    }
}

private fun escapeJson(value: String): String =
    value.replace("\\", "\\\\")
        .replace("\"", "\\\"")
        .replace("\r", "")
        .replace("\n", " ")

private fun resolveAbsoluteImageUrl(raw: String): String {
    val trimmed = raw.trim()
    return when {
        trimmed.isEmpty() -> HoloMarketGuideInfo.OG_IMAGE_URL
        trimmed.startsWith("http://") || trimmed.startsWith("https://") -> trimmed
        trimmed.startsWith("/") -> "https://neotica.id$trimmed"
        else -> "https://neotica.id/$trimmed"
    }
}

@Layout
@Composable
fun ForumPostLayout(ctx: PageContext, content: @Composable () -> Unit) {
    val fm = ctx.markdown?.frontMatter
    val path = ctx.route.path
    val title = fm?.get("title")?.singleOrNull() ?: "Neotica Forum Post"
    val summary = fm?.get("summary")?.singleOrNull().orEmpty()
    val topic = fm?.get("topic")?.singleOrNull() ?: "Ecosystem"
    val tags = fm?.get("tags").orEmpty()
        .flatMap { it.split(",") }
        .map { it.trim() }
        .filter { it.isNotEmpty() }
    val prefix = fm?.get("prefix")?.singleOrNull() ?: "Discussion"
    val author = fm?.get("author")?.singleOrNull() ?: "Martin"
    val role = fm?.get("role")?.singleOrNull() ?: "Neotica Maintainer"
    val dateIso = fm?.get("date")?.singleOrNull() ?: "2026-12-29"
    val sticky = fm?.get("sticky")?.singleOrNull()?.equals("true", ignoreCase = true) == true
    val coverImage = fm?.get("image")?.singleOrNull()?.trim().orEmpty()
    val showCover = !fm?.get("show_cover")?.singleOrNull().equals("false", ignoreCase = true)

    val seoTitle = "$title \u2014 Neotica Forum"
    val seoDescription = summary.ifBlank { "$title \u2014 posted in $topic on the Neotica Ecosystem Forum." }
    val canonicalUrl = "https://neotica.id$path"
    val ogImageUrl = resolveAbsoluteImageUrl(coverImage)

    val articleJsonLd = """
        {
          "@context": "https://schema.org",
          "@type": "Article",
          "headline": "${escapeJson(title)}",
          "description": "${escapeJson(seoDescription)}",
          "image": "${escapeJson(ogImageUrl)}",
          "datePublished": "${escapeJson(dateIso)}",
          "dateModified": "${escapeJson(dateIso)}",
          "articleSection": "${escapeJson(topic)}",
          "author": {
            "@type": "Person",
            "name": "${escapeJson(author)}"
          },
          "publisher": {
            "@type": "Organization",
            "name": "Neotica",
            "url": "https://neotica.id"
          },
          "mainEntityOfPage": "${escapeJson(canonicalUrl)}"
        }
    """.trimIndent()

    LaunchedEffect(path) {
        injectHoloMarketSeoHead(
            title = seoTitle,
            description = seoDescription,
            canonicalUrl = canonicalUrl,
            ogType = "article",
            imageUrl = ogImageUrl,
            siteName = "Neotica Forum",
            jsonLdId = "neotica-forum-article-jsonld",
            jsonLdContent = articleJsonLd,
        )
        trackAiPageView(path)
    }

    val relatedPosts = GENERATED_FORUM_POSTS.filterNot { it.route == path }.take(3)

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .minHeight(100.vh)
            .backgroundColor(ForumTheme.pageBg)
            .color(ForumTheme.textBody)
            .fontFamily("Inter", "Segoe UI", "Tahoma", "Verdana", "Arial", "sans-serif")
            .styleModifier {
                property("background-image", "linear-gradient(180deg, #1E2347 0%, #14172E 280px)")
            },
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        ForumTopBar()

        Main(
            attrs = Modifier
                .fillMaxWidth()
                .maxWidth(1040.px)
                .weight(1f)
                .padding(top = 18.px, right = 20.px, bottom = 36.px, left = 20.px)
                .toAttrs()
        ) {
            Column(modifier = Modifier.fillMaxWidth().gap(16.px)) {
                Nav(
                    attrs = Modifier
                        .fillMaxWidth()
                        .border(1.px, LineStyle.Solid, ForumTheme.border)
                        .borderRadius(4.px)
                        .padding(top = 8.px, right = 12.px, bottom = 8.px, left = 12.px)
                        .styleModifier {
                            property("background", "linear-gradient(180deg, #252B56 0%, #1B2042 100%)")
                        }
                        .toAttrs { attr("aria-label", "Breadcrumb") }
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth().gap(6.px).flexWrap(FlexWrap.Wrap),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Link(
                            text = "Neotica Forum",
                            path = "/forum",
                            variant = UndecoratedLinkVariant.then(UncoloredLinkVariant),
                            modifier = Modifier.fontSize(12.px).fontWeight(FontWeight.SemiBold).color(ForumTheme.link)
                        )
                        SpanText("\u00BB", Modifier.fontSize(12.px).color(ForumTheme.textMuted))
                        Link(
                            text = topic,
                            path = "/forum",
                            variant = UndecoratedLinkVariant.then(UncoloredLinkVariant),
                            modifier = Modifier.fontSize(12.px).fontWeight(FontWeight.SemiBold).color(ForumTheme.link)
                        )
                        SpanText("\u00BB", Modifier.fontSize(12.px).color(ForumTheme.textMuted))
                        SpanText(title, Modifier.fontSize(12.px).color(ForumTheme.textPrimary))
                    }
                }

                Header(attrs = Modifier.fillMaxWidth().toAttrs()) {
                    Column(modifier = Modifier.fillMaxWidth().gap(8.px)) {
                        H1(
                            attrs = Modifier
                                .margin(0.px)
                                .fontSize(25.px)
                                .fontWeight(FontWeight.Bold)
                                .lineHeight(1.25)
                                .color(ForumTheme.textPrimary)
                                .toAttrs()
                        ) {
                            Text(title)
                        }
                        Row(
                            modifier = Modifier.fillMaxWidth().gap(7.px).flexWrap(FlexWrap.Wrap),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            if (sticky) ForumBadge("Sticky", sticky = true)
                            ForumBadge(prefix)
                            ForumBadge(topic, subtle = true)
                            tags.forEach { tag -> ForumBadge(tag, subtle = true) }
                            Span(
                                attrs = Modifier
                                    .fontSize(12.px)
                                    .color(ForumTheme.textSecondary)
                                    .margin(left = 4.px)
                                    .toAttrs()
                            ) {
                                Text("Posted ")
                                TimeElement(
                                    datetime = dateIso,
                                    displayText = formatForumDate(dateIso),
                                    modifier = Modifier.fontWeight(FontWeight.SemiBold).color(ForumTheme.textPrimary)
                                )
                            }
                        }
                    }
                }

                Article(
                    attrs = Modifier
                        .fillMaxWidth()
                        .border(1.px, LineStyle.Solid, ForumTheme.border)
                        .borderRadius(4.px)
                        .backgroundColor(ForumTheme.surface)
                        .overflow(Overflow.Hidden)
                        .styleModifier { property("box-shadow", "0 2px 8px rgba(0, 0, 0, 0.35)") }
                        .toAttrs()
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(top = 7.px, right = 13.px, bottom = 7.px, left = 13.px)
                            .styleModifier {
                                property("background", "linear-gradient(180deg, #5D6EE0 0%, #3E4DB3 100%)")
                                property("border-bottom", "1px solid #2A3375")
                            },
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        SpanText(
                            text = "Posted in $topic \u00B7 $prefix",
                            modifier = Modifier.fontSize(12.px).fontWeight(FontWeight.SemiBold).color(Color.rgb(0xE6, 0xEB, 0xFF))
                        )
                        SpanText(
                            text = "#1",
                            modifier = Modifier.fontSize(12.px).fontWeight(FontWeight.Bold).color(Color.rgb(0xE6, 0xEB, 0xFF))
                        )
                    }

                    Div(ForumThreadGridStyle.toAttrs()) {
                        Div(ForumAuthorPanelStyle.toAttrs()) {
                            Column(
                                modifier = Modifier.fillMaxWidth().gap(6.px),
                                horizontalAlignment = Alignment.CenterHorizontally
                            ) {
                                Box(
                                    modifier = Modifier
                                        .size(64.px)
                                        .borderRadius(6.px)
                                        .border(2.px, LineStyle.Solid, ForumTheme.primary)
                                        .backgroundColor(Color.rgb(0x23, 0x28, 0x50))
                                        .padding(6.px),
                                    contentAlignment = Alignment.Center
                                ) {
                                    ForumTopicIcon(topic = topic, sizePx = 46)
                                }
                                SpanText(
                                    text = author,
                                    modifier = Modifier.fontSize(14.px).fontWeight(FontWeight.Bold).color(ForumTheme.textPrimary)
                                )
                                Box(
                                    modifier = Modifier
                                        .backgroundColor(Color.rgb(0x2C, 0x36, 0x75))
                                        .border(1.px, LineStyle.Solid, ForumTheme.primary)
                                        .borderRadius(3.px)
                                        .padding(top = 2.px, right = 8.px, bottom = 2.px, left = 8.px)
                                ) {
                                    SpanText(
                                        text = role,
                                        modifier = Modifier.fontSize(11.px).fontWeight(FontWeight.Bold).color(Color.rgb(0xD4, 0xDE, 0xFF))
                                    )
                                }
                                SpanText(
                                    text = "Topic: $topic",
                                    modifier = Modifier.fontSize(11.px).color(ForumTheme.textMuted).margin(top = 4.px)
                                )
                                SpanText(
                                    text = formatForumDate(dateIso),
                                    modifier = Modifier.fontSize(11.px).color(ForumTheme.textMuted)
                                )
                            }
                        }

                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .minWidth(0.px)
                                .padding(top = 18.px, right = 22.px, bottom = 18.px, left = 22.px)
                        ) {
                            if (coverImage.isNotBlank() && showCover) {
                                Box(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .margin(bottom = 16.px)
                                        .borderRadius(4.px)
                                        .border(1.px, LineStyle.Solid, ForumTheme.border)
                                        .overflow(Overflow.Hidden)
                                        .styleModifier { property("box-shadow", "0 2px 8px rgba(0, 0, 0, 0.35)") }
                                ) {
                                    Image(
                                        src = coverImage,
                                        alt = title,
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .maxHeight(420.px)
                                            .objectFit(ObjectFit.Cover)
                                            .display(DisplayStyle.Block)
                                    )
                                }
                            }

                            if (summary.isNotBlank()) {
                                Box(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .margin(bottom = 16.px)
                                        .backgroundColor(Color.rgb(0x22, 0x28, 0x54))
                                        .padding(top = 11.px, right = 14.px, bottom = 11.px, left = 14.px)
                                        .styleModifier {
                                            property("border", "1px solid #353F7A")
                                            property("border-left", "4px solid #5D6EE0")
                                            property("border-radius", "0 4px 4px 0")
                                        }
                                ) {
                                    P(
                                        attrs = Modifier
                                            .margin(0.px)
                                            .fontSize(14.px)
                                            .lineHeight(1.6)
                                            .color(Color.rgb(0xF2, 0xF5, 0xFF))
                                            .toAttrs()
                                    ) {
                                        Text(summary)
                                    }
                                }
                            }

                            Div(ForumMarkdownStyle.toAttrs()) {
                                content()
                            }
                        }
                    }

                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .backgroundColor(ForumTheme.surfaceSubtle)
                            .padding(top = 10.px, right = 16.px, bottom = 10.px, left = 16.px)
                            .gap(10.px)
                            .flexWrap(FlexWrap.Wrap)
                            .styleModifier { property("border-top", "1px solid #2E3668") },
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        SpanText(
                            text = "Have thoughts, benchmarks, or a vintage handset to share?",
                            modifier = Modifier.fontSize(12.px).color(ForumTheme.textSecondary)
                        )
                        Row(modifier = Modifier.gap(8.px).flexWrap(FlexWrap.Wrap)) {
                            Link(
                                path = topicLandingPath(topic),
                                text = "Explore $topic \u00BB",
                                variant = UndecoratedLinkVariant.then(UncoloredLinkVariant),
                                modifier = Modifier
                                    .padding(top = 6.px, right = 12.px, bottom = 6.px, left = 12.px)
                                    .borderRadius(3.px)
                                    .fontSize(12.px)
                                    .fontWeight(FontWeight.Bold)
                                    .color(ForumTheme.textPrimary)
                                    .cursor(Cursor.Pointer)
                                    .styleModifier {
                                        property("background", "linear-gradient(180deg, #6E7EEB 0%, #4B5BC9 100%)")
                                        property("border", "1px solid #8996F5")
                                    }
                            )
                            Link(
                                path = Constants.DISCORD_INVITE_URL,
                                text = "Discuss on Discord \u00BB",
                                variant = UndecoratedLinkVariant.then(UncoloredLinkVariant),
                                modifier = Modifier
                                    .padding(top = 6.px, right = 12.px, bottom = 6.px, left = 12.px)
                                    .borderRadius(3.px)
                                    .fontSize(12.px)
                                    .fontWeight(FontWeight.Bold)
                                    .color(ForumTheme.textPrimary)
                                    .cursor(Cursor.Pointer)
                                    .styleModifier {
                                        property("background", "linear-gradient(180deg, #394488 0%, #262E63 100%)")
                                        property("border", "1px solid #5D6EE0")
                                    }
                            )
                        }
                    }
                }

                if (relatedPosts.isNotEmpty()) {
                    Section(
                        attrs = Modifier
                            .fillMaxWidth()
                            .border(1.px, LineStyle.Solid, ForumTheme.border)
                            .borderRadius(4.px)
                            .backgroundColor(ForumTheme.surface)
                            .overflow(Overflow.Hidden)
                            .toAttrs()
                    ) {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(top = 8.px, right = 13.px, bottom = 8.px, left = 13.px)
                                .styleModifier {
                                    property("background", "linear-gradient(180deg, #2D3466 0%, #232850 100%)")
                                    property("border-bottom", "1px solid #3A437A")
                                }
                        ) {
                            H2(
                                attrs = Modifier
                                    .margin(0.px)
                                    .fontSize(13.px)
                                    .fontWeight(FontWeight.Bold)
                                    .color(Color.rgb(0xDC, 0xE3, 0xFF))
                                    .toAttrs()
                            ) {
                                Text("More Threads on Neotica Forum")
                            }
                        }

                        Column(modifier = Modifier.fillMaxWidth()) {
                            relatedPosts.forEachIndexed { idx, post ->
                                val rowBg = if (idx % 2 == 0) ForumTheme.surface else ForumTheme.surfaceAlt
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .backgroundColor(rowBg)
                                        .padding(top = 10.px, right = 14.px, bottom = 10.px, left = 14.px)
                                        .gap(10.px)
                                        .styleModifier {
                                            if (idx < relatedPosts.lastIndex) {
                                                property("border-bottom", "1px solid #2B3260")
                                            }
                                        },
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    ForumTopicIcon(topic = post.topic, sizePx = 22)
                                    Column(modifier = Modifier.weight(1f).minWidth(0.px).gap(2.px)) {
                                        Link(
                                            text = post.title,
                                            path = post.route,
                                            variant = UndecoratedLinkVariant.then(UncoloredLinkVariant),
                                            modifier = Modifier
                                                .fontSize(13.px)
                                                .fontWeight(FontWeight.Bold)
                                                .color(ForumTheme.textPrimary)
                                        )
                                        SpanText(
                                            text = "${post.topic} \u00B7 ${post.prefix} \u00B7 ${formatForumDate(post.date)}",
                                            modifier = Modifier.fontSize(11.px).color(ForumTheme.textMuted)
                                        )
                                    }
                                }
                            }
                        }
                    }
                }

                Row(
                    modifier = Modifier.fillMaxWidth().gap(14.px).flexWrap(FlexWrap.Wrap),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Link(
                        text = "\u2190 Back to all Neotica Forum threads",
                        path = "/forum",
                        variant = UndecoratedLinkVariant.then(UncoloredLinkVariant),
                        modifier = Modifier.fontSize(13.px).fontWeight(FontWeight.SemiBold).color(ForumTheme.link)
                    )
                    Link(
                        text = "Looking for official technical docs? Visit Neotica Official Guides \u00BB",
                        path = HoloMarketGuideInfo.ROUTE_GUIDES_INDEX,
                        variant = UndecoratedLinkVariant.then(UncoloredLinkVariant),
                        modifier = Modifier.fontSize(13.px).color(ForumTheme.textSecondary)
                    )
                }
            }
        }

        ForumFooter()
    }
}
