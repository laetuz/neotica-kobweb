package id.neotica.neotica.pages.guides

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import com.varabyte.kobweb.compose.css.Cursor
import com.varabyte.kobweb.compose.css.FontWeight
import com.varabyte.kobweb.compose.css.ObjectFit
import com.varabyte.kobweb.compose.css.Overflow
import com.varabyte.kobweb.compose.css.TextAlign
import com.varabyte.kobweb.compose.css.TextDecorationLine
import com.varabyte.kobweb.compose.foundation.layout.Box
import com.varabyte.kobweb.compose.foundation.layout.Column
import com.varabyte.kobweb.compose.foundation.layout.Row
import com.varabyte.kobweb.compose.ui.Alignment
import com.varabyte.kobweb.compose.ui.Modifier
import com.varabyte.kobweb.compose.ui.graphics.Color
import com.varabyte.kobweb.compose.ui.modifiers.*
import com.varabyte.kobweb.compose.ui.styleModifier
import com.varabyte.kobweb.compose.ui.toAttrs
import com.varabyte.kobweb.silk.components.graphics.Image
import com.varabyte.kobweb.silk.components.navigation.Link
import com.varabyte.kobweb.silk.components.text.SpanText
import id.neotica.neotica.components.NeoColor
import id.neotica.neotica.components.retro.RainbowDivider
import id.neotica.neotica.components.retro.RetroColor
import id.neotica.neotica.components.retro.retroBevel
import id.neotica.neotica.components.retro.retroStarfield
import id.neotica.neotica.utils.Constants
import id.neotica.neotica.utils.trackAiDownload
import id.neotica.neotica.utils.trackAiPageView
import kotlinx.browser.window
import org.jetbrains.compose.web.css.FlexWrap
import org.jetbrains.compose.web.css.LineStyle
import org.jetbrains.compose.web.css.cssRem
import org.jetbrains.compose.web.css.px
import org.jetbrains.compose.web.dom.Article
import org.jetbrains.compose.web.dom.H1
import org.jetbrains.compose.web.dom.H2
import org.jetbrains.compose.web.dom.H3
import org.jetbrains.compose.web.dom.Header
import org.jetbrains.compose.web.dom.Main
import org.jetbrains.compose.web.dom.Nav
import org.jetbrains.compose.web.dom.P
import org.jetbrains.compose.web.dom.Section
import org.jetbrains.compose.web.dom.Span
import org.jetbrains.compose.web.dom.Table
import org.jetbrains.compose.web.dom.TagElement
import org.jetbrains.compose.web.dom.Tbody
import org.jetbrains.compose.web.dom.Td
import org.jetbrains.compose.web.dom.Text
import org.jetbrains.compose.web.dom.Th
import org.jetbrains.compose.web.dom.Thead
import org.jetbrains.compose.web.dom.Tr
import org.w3c.dom.HTMLElement

internal object HoloMarketGuideInfo {
    const val LAST_UPDATED_ISO = "2027-01-01"
    const val LAST_UPDATED_LABEL = "January 1, 2027"
    const val LATEST_VERSION = "1.6.1"
    const val LATEST_APK_SIZE = "649 KB"
    const val LATEST_APK_SIZE_SCHEMA = "649KB"
    const val LATEST_APK_URL = "https://github.com/neotica/HoloMarket/releases/download/v1.6.1/HoloMarket-v1.6.1.apk"
    const val GITHUB_URL = "https://github.com/neotica/HoloMarket"
    const val OG_IMAGE_URL = "https://neotica.id/projects/holomarket/og-catalog.png"
    const val OG_IMAGE_WIDTH = "1200"
    const val OG_IMAGE_HEIGHT = "630"
    const val OG_IMAGE_ALT = "HoloMarket \u2014 Legacy Android App Store catalog"
    const val LANDING_OG_IMAGE_URL = "https://neotica.id/projects/holomarket/og-holomarket.png"
    const val LANDING_OG_IMAGE_ALT = "HoloMarket \u2014 The Legacy Android App Store for Android 1.5 to 4.4+"
    const val EMBED_THEME_COLOR = "#5D6EE0"

    const val ROUTE_GUIDES_INDEX = "/guides"
    const val ROUTE_BEST_STORES = "/guides/best-app-stores-for-old-android"
    const val ROUTE_WHY_STORES_FAIL = "/guides/why-play-store-and-fdroid-fail-on-old-android"
    const val ROUTE_HOW_TO_INSTALL = "/guides/how-to-install-apps-without-play-store"
    const val ROUTE_PUBLISH_CI = "/guides/publish-to-holomarket-from-ci"
    const val ROUTE_INTENT_API = "/guides/holomarket-external-intent-api"

    val allGuides = listOf(
        GuideSummary(
            path = ROUTE_BEST_STORES,
            topic = "HoloMarket",
            title = "Best App Stores for Old Android Phones (Android 1.5 to 4.4 KitKat)",
            shortSummary = "Compare HoloMarket, Appteka, F-Droid, Aurora Store, APKPure, Aptoide, and Uptodown by minimum SDK, Play Services independence, and legacy TLS compatibility."
        ),
        GuideSummary(
            path = ROUTE_WHY_STORES_FAIL,
            topic = "HoloMarket",
            title = "Why Google Play Store, F-Droid & Aurora Store Fail on Old Android (And How to Fix It)",
            shortSummary = "Understand expired root CA certificates (DST Root CA X3), TLS 1.0/1.1 deprecation, Google Play Services cutoffs, and how HoloMarket bypasses them."
        ),
        GuideSummary(
            path = ROUTE_HOW_TO_INSTALL,
            topic = "HoloMarket",
            title = "How to Install Apps on an Old Android Phone Without Google Play Store",
            shortSummary = "Step-by-step sideloading instructions for Android 1.5 Cupcake through 4.4 KitKat, plus answers to common legacy Android FAQ questions."
        ),
        GuideSummary(
            path = ROUTE_PUBLISH_CI,
            topic = "HoloMarket",
            title = "Publishing to HoloMarket from your CI/CD",
            shortSummary = "Push APKs to HoloMarket from GitHub Actions or any CI with a single curl step. No API keys or secrets; accepted builds become review drafts for owner approval."
        ),
        GuideSummary(
            path = ROUTE_INTENT_API,
            topic = "HoloMarket",
            title = "HoloMarket External Intent API",
            shortSummary = "Open My Apps and App Detail from another Android app using the holomarket://my-apps deep link or OPEN_MY_APPS intent action."
        ),
    )
}

internal data class GuideSummary(
    val path: String,
    val topic: String,
    val title: String,
    val shortSummary: String,
)

internal fun injectHoloMarketSeoHead(
    title: String,
    description: String,
    canonicalUrl: String,
    ogType: String = "article",
    imageUrl: String = HoloMarketGuideInfo.OG_IMAGE_URL,
    imageAlt: String = HoloMarketGuideInfo.OG_IMAGE_ALT,
    siteName: String = "HoloMarket \u2014 Legacy Android App Store",
    jsonLdId: String? = null,
    jsonLdContent: String? = null,
) {
    val head = window.document.head ?: return
    window.document.title = title

    val existingDesc = head.querySelector("meta[name='description']")
    if (existingDesc != null) {
        existingDesc.setAttribute("content", description)
    } else {
        head.appendChild(window.document.createElement("meta").apply {
            setAttribute("name", "description")
            setAttribute("content", description)
        })
    }

    val existingOg = head.querySelectorAll("meta[property^='og:']")
    for (i in 0 until existingOg.length) {
        existingOg.item(i)?.let { head.removeChild(it) }
    }
    val existingTwitter = head.querySelectorAll("meta[name^='twitter:']")
    for (i in 0 until existingTwitter.length) {
        existingTwitter.item(i)?.let { head.removeChild(it) }
    }

    fun injectProp(property: String, content: String) {
        head.appendChild(window.document.createElement("meta").apply {
            setAttribute("property", property)
            setAttribute("content", content)
        })
    }

    fun injectName(name: String, content: String) {
        head.appendChild(window.document.createElement("meta").apply {
            setAttribute("name", name)
            setAttribute("content", content)
        })
    }

    injectProp("og:site_name", siteName)
    injectProp("og:title", title)
    injectProp("og:description", description)
    injectProp("og:type", ogType)
    injectProp("og:url", canonicalUrl)
    injectProp("og:image", imageUrl)
    injectProp("og:image:width", HoloMarketGuideInfo.OG_IMAGE_WIDTH)
    injectProp("og:image:height", HoloMarketGuideInfo.OG_IMAGE_HEIGHT)
    injectProp("og:image:alt", imageAlt)

    injectName("twitter:card", "summary_large_image")
    injectName("twitter:title", title)
    injectName("twitter:description", description)
    injectName("twitter:image", imageUrl)
    injectName("twitter:image:alt", imageAlt)

    val existingTheme = head.querySelector("meta[name='theme-color']")
    if (existingTheme != null) {
        existingTheme.setAttribute("content", HoloMarketGuideInfo.EMBED_THEME_COLOR)
    } else {
        injectName("theme-color", HoloMarketGuideInfo.EMBED_THEME_COLOR)
    }

    head.querySelector("link[rel='canonical']")?.let { head.removeChild(it) }
    head.appendChild(
        window.document.createElement("link").apply {
            setAttribute("rel", "canonical")
            setAttribute("href", canonicalUrl)
        }
    )

    val existingLd = head.querySelectorAll("script[data-holomarket-ld='true']")
    for (i in 0 until existingLd.length) {
        existingLd.item(i)?.let { head.removeChild(it) }
    }
    if (jsonLdId != null && jsonLdContent != null) {
        head.querySelector("script#$jsonLdId")?.let { head.removeChild(it) }
        head.appendChild(
            window.document.createElement("script").apply {
                setAttribute("type", "application/ld+json")
                setAttribute("id", jsonLdId)
                setAttribute("data-holomarket-ld", "true")
                textContent = jsonLdContent
            }
        )
    }
}

@Composable
internal fun TimeElement(
    datetime: String,
    displayText: String,
    modifier: Modifier = Modifier,
) {
    Span(attrs = modifier.toAttrs()) {
        TagElement<HTMLElement>(
            tagName = "time",
            applyAttrs = {
                attr("datetime", datetime)
            },
            content = {
                Text(displayText)
            }
        )
    }
}

@Composable
internal fun HoloMarketGuideShell(
    title: String,
    seoTitle: String,
    description: String,
    canonicalPath: String,
    introSummary: String,
    showHoloMarketBrand: Boolean = true,
    jsonLdId: String? = null,
    jsonLdContent: String? = null,
    content: @Composable () -> Unit,
) {
    val canonicalUrl = "https://neotica.id$canonicalPath"

    LaunchedEffect(canonicalPath) {
        injectHoloMarketSeoHead(
            title = seoTitle,
            description = description,
            canonicalUrl = canonicalUrl,
            ogType = "article",
            jsonLdId = jsonLdId,
            jsonLdContent = jsonLdContent,
        )
        trackAiPageView(canonicalPath)
    }

    Main(
        attrs = Modifier
            .retroStarfield()
            .fillMaxSize()
            .padding(leftRight = 1.5.cssRem, topBottom = 1.5.cssRem)
            .overflow(Overflow.Auto)
            .fontFamily("VT323", "monospace")
            .toAttrs()
    ) {
        Column(
            modifier = Modifier.fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Article(
                attrs = Modifier
                    .fillMaxWidth()
                    .maxWidth(820.px)
                    .toAttrs()
            ) {
                Column(modifier = Modifier.fillMaxWidth().gap(1.4.cssRem)) {
                    Nav(
                        attrs = Modifier
                            .fillMaxWidth()
                            .toAttrs { attr("aria-label", "Breadcrumb") }
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth().gap(0.5.cssRem).flexWrap(FlexWrap.Wrap),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Link(
                                text = "\u2190 Official Neotica Guides",
                                path = HoloMarketGuideInfo.ROUTE_GUIDES_INDEX,
                                modifier = Modifier
                                    .fontSize(1.05.cssRem)
                                    .color(RetroColor.skyBlue)
                                    .textDecorationLine(TextDecorationLine.None)
                            )
                            SpanText(
                                text = "/",
                                modifier = Modifier.fontSize(1.05.cssRem).color(RetroColor.steelBlue)
                            )
                            Link(
                                text = "HoloMarket",
                                path = "/holomarket",
                                modifier = Modifier
                                    .fontSize(1.05.cssRem)
                                    .color(RetroColor.cream)
                                    .textDecorationLine(TextDecorationLine.None)
                            )
                        }
                    }

                    Header(attrs = Modifier.fillMaxWidth().toAttrs()) {
                        Column(modifier = Modifier.fillMaxWidth().gap(0.7.cssRem)) {
                            if (showHoloMarketBrand) {
                                Row(
                                    modifier = Modifier.fillMaxWidth().gap(0.6.cssRem),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Box(
                                        modifier = Modifier
                                            .size(40.px)
                                            .border(2.px, LineStyle.Solid, RetroColor.navy)
                                            .backgroundColor(RetroColor.navy.copy(alpha = 200))
                                            .borderRadius(6.px)
                                            .overflow(Overflow.Hidden)
                                            .styleModifier { property("flex-shrink", "0") }
                                    ) {
                                        Image(
                                            src = "/projects/holomarket/icon-128.png",
                                            alt = "",
                                            modifier = Modifier.fillMaxSize().objectFit(ObjectFit.Cover)
                                        )
                                    }
                                    Column(modifier = Modifier.gap(0.05.cssRem)) {
                                        SpanText(
                                            text = "HOLOMARKET OFFICIAL GUIDE",
                                            modifier = Modifier
                                                .fontSize(0.88.cssRem)
                                                .fontWeight(FontWeight.Bold)
                                                .color(RetroColor.babyBlue)
                                                .styleModifier { property("letter-spacing", "1.5px") }
                                        )
                                        SpanText(
                                            text = "Legacy Android App Store",
                                            modifier = Modifier
                                                .fontSize(0.9.cssRem)
                                                .color(RetroColor.skyBlue)
                                        )
                                    }
                                }
                            }

                            H1(
                                attrs = Modifier
                                    .margin(0.px)
                                    .fontSize(2.35.cssRem)
                                    .fontWeight(FontWeight.Bold)
                                    .lineHeight(1.15)
                                    .color(RetroColor.babyBlue)
                                    .textShadow(2.px, 2.px, color = RetroColor.navy.copy(alpha = 210))
                                    .toAttrs()
                            ) {
                                Text(title)
                            }

                            Row(
                                modifier = Modifier.fillMaxWidth().gap(1.cssRem).flexWrap(FlexWrap.Wrap),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Span(
                                    attrs = Modifier
                                        .fontSize(0.95.cssRem)
                                        .color(RetroColor.skyBlue)
                                        .toAttrs()
                                ) {
                                    Text("Last updated: ")
                                    TimeElement(
                                        datetime = HoloMarketGuideInfo.LAST_UPDATED_ISO,
                                        displayText = HoloMarketGuideInfo.LAST_UPDATED_LABEL,
                                        modifier = Modifier.fontWeight(FontWeight.Bold).color(RetroColor.cream)
                                    )
                                }
                                SpanText(
                                    text = "\u00B7  HoloMarket v${HoloMarketGuideInfo.LATEST_VERSION} (${HoloMarketGuideInfo.LATEST_APK_SIZE}, minSdkVersion 3)",
                                    modifier = Modifier.fontSize(0.95.cssRem).color(RetroColor.beige)
                                )
                            }

                            GuideAnswerBox(introSummary)
                        }
                    }

                    RainbowDivider()

                    content()

                    RainbowDivider()

                    GuideDownloadCtaCard(canonicalPath)

                    RelatedGuidesSection(currentPath = canonicalPath)
                }
            }
        }
    }
}

@Composable
internal fun GuideSection(content: @Composable () -> Unit) {
    Section(attrs = Modifier.fillMaxWidth().toAttrs()) {
        Column(modifier = Modifier.fillMaxWidth().gap(0.85.cssRem)) {
            content()
        }
    }
}

@Composable
internal fun GuideH2(text: String) {
    H2(
        attrs = Modifier
            .margin(top = 0.3.cssRem, right = 0.cssRem, bottom = 0.cssRem, left = 0.cssRem)
            .fontSize(1.65.cssRem)
            .fontWeight(FontWeight.Bold)
            .color(RetroColor.skyBlue)
            .textShadow(2.px, 2.px, color = Color.rgb(0, 0, 0).copy(alpha = 153))
            .toAttrs()
    ) {
        Text(text)
    }
}

@Composable
internal fun GuideH3(text: String) {
    H3(
        attrs = Modifier
            .margin(top = 0.25.cssRem, right = 0.cssRem, bottom = 0.cssRem, left = 0.cssRem)
            .fontSize(1.3.cssRem)
            .fontWeight(FontWeight.Bold)
            .color(RetroColor.babyBlue)
            .toAttrs()
    ) {
        Text(text)
    }
}

@Composable
internal fun GuideAnswerBox(summary: String) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .backgroundColor(NeoColor.backgroundPrimaryTransparent)
            .border(2.px, LineStyle.Solid, RetroColor.skyBlue.copy(alpha = 120))
            .borderRadius(4.px)
            .padding(leftRight = 1.1.cssRem, topBottom = 0.85.cssRem)
            .boxShadow(2.px, 2.px, color = Color.rgb(0, 0, 0).copy(alpha = 115))
    ) {
        P(
            attrs = Modifier
                .margin(0.px)
                .fontSize(1.12.cssRem)
                .lineHeight(1.55)
                .color(RetroColor.cream)
                .toAttrs()
        ) {
            Text(summary)
        }
    }
}

@Composable
internal fun GuideParagraph(text: String) {
    P(
        attrs = Modifier
            .margin(0.px)
            .fontSize(1.08.cssRem)
            .lineHeight(1.6)
            .color(NeoColor.white)
            .toAttrs()
    ) {
        Text(text)
    }
}

@Composable
internal fun GuideCodeBlock(code: String) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .overflow(Overflow.Auto)
            .backgroundColor(RetroColor.navy.copy(alpha = 190))
            .border(2.px, LineStyle.Solid, RetroColor.steelBlue.copy(alpha = 120))
            .borderRadius(4.px)
            .padding(1.cssRem)
            .boxShadow(2.px, 2.px, color = Color.rgb(0, 0, 0).copy(alpha = 115))
    ) {
        P(
            attrs = Modifier
                .margin(0.px)
                .fontFamily("IBM Plex Mono", "monospace")
                .fontSize(0.9.cssRem)
                .lineHeight(1.55)
                .color(RetroColor.cream)
                .styleModifier {
                    property("white-space", "pre")
                    property("tab-size", "2")
                }
                .toAttrs()
        ) {
            Text(code)
        }
    }
}

@Composable
internal fun GuideTable(headers: List<String>, rows: List<List<String>>) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .overflow(Overflow.Auto)
            .backgroundColor(NeoColor.backgroundPrimaryTransparent)
            .border(2.px, LineStyle.Solid, RetroColor.steelBlue.copy(alpha = 110))
            .borderRadius(4.px)
            .boxShadow(2.px, 2.px, color = Color.rgb(0, 0, 0).copy(alpha = 115))
    ) {
        Table(
            attrs = Modifier
                .fillMaxWidth()
                .minWidth(620.px)
                .styleModifier { property("border-collapse", "collapse") }
                .toAttrs()
        ) {
            Thead {
                Tr(attrs = Modifier.backgroundColor(RetroColor.navy).toAttrs()) {
                    headers.forEach { header ->
                        Th(
                            attrs = Modifier
                                .padding(leftRight = 0.75.cssRem, topBottom = 0.65.cssRem)
                                .textAlign(TextAlign.Left)
                                .fontSize(1.02.cssRem)
                                .fontWeight(FontWeight.Bold)
                                .color(RetroColor.babyBlue)
                                .borderBottom(2.px, LineStyle.Solid, RetroColor.steelBlue)
                                .toAttrs()
                        ) {
                            Text(header)
                        }
                    }
                }
            }
            Tbody {
                rows.forEachIndexed { index, row ->
                    val rowBg = if (index % 2 == 0) {
                        RetroColor.steelBlue.copy(alpha = 20)
                    } else {
                        RetroColor.navy.copy(alpha = 30)
                    }
                    Tr(attrs = Modifier.backgroundColor(rowBg).toAttrs()) {
                        row.forEachIndexed { cellIndex, cell ->
                            Td(
                                attrs = Modifier
                                    .padding(leftRight = 0.75.cssRem, topBottom = 0.6.cssRem)
                                    .fontSize(if (cellIndex == 0) 0.98.cssRem else 0.96.cssRem)
                                    .fontWeight(if (cellIndex == 0) FontWeight.Bold else FontWeight.Normal)
                                    .lineHeight(1.4)
                                    .color(if (cellIndex == 0) RetroColor.cream else RetroColor.beige)
                                    .borderBottom(1.px, LineStyle.Solid, RetroColor.steelBlue.copy(alpha = 55))
                                    .styleModifier {
                                        if (cellIndex > 0) property("overflow-wrap", "anywhere")
                                    }
                                    .toAttrs()
                            ) {
                                Text(cell)
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun GuideDownloadCtaCard(currentPath: String) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .backgroundColor(NeoColor.backgroundPrimaryTransparent)
            .border(2.px, LineStyle.Solid, RetroColor.steelBlue.copy(alpha = 110))
            .borderRadius(4.px)
            .padding(1.2.cssRem)
            .boxShadow(3.px, 3.px, color = Color.rgb(0, 0, 0).copy(alpha = 120))
    ) {
        Column(modifier = Modifier.fillMaxWidth().gap(0.8.cssRem)) {
            GuideH2("Download HoloMarket Legacy Android App Store")
            GuideParagraph(
                "HoloMarket v${HoloMarketGuideInfo.LATEST_VERSION} is a free, open-source ${HoloMarketGuideInfo.LATEST_APK_SIZE} APK built for Android 1.5 Cupcake (minSdkVersion 3) through Android 4.4 KitKat and newer devices, with zero Google Play Services required."
            )
            Row(
                modifier = Modifier.fillMaxWidth().gap(0.75.cssRem).flexWrap(FlexWrap.Wrap),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Link(
                    path = HoloMarketGuideInfo.LATEST_APK_URL,
                    modifier = Modifier
                        .retroBevel(RetroColor.babyBlue)
                        .padding(leftRight = 1.2.cssRem, topBottom = 0.55.cssRem)
                        .cursor(Cursor.Pointer)
                        .onClick {
                            trackAiDownload(HoloMarketGuideInfo.LATEST_APK_URL, currentPath)
                        }
                ) {
                    SpanText(
                        text = "\u2B07 Download HoloMarket v${HoloMarketGuideInfo.LATEST_VERSION} APK (${HoloMarketGuideInfo.LATEST_APK_SIZE})",
                        modifier = Modifier
                            .fontSize(1.08.cssRem)
                            .fontWeight(FontWeight.Bold)
                            .color(NeoColor.backgroundPrimary)
                            .textDecorationLine(TextDecorationLine.None)
                    )
                }

                Link(
                    path = "/holomarket/apps",
                    modifier = Modifier
                        .retroBevel(RetroColor.steelBlue)
                        .padding(leftRight = 1.1.cssRem, topBottom = 0.55.cssRem)
                        .cursor(Cursor.Pointer)
                ) {
                    SpanText(
                        text = "Browse HoloMarket Android app catalog",
                        modifier = Modifier
                            .fontSize(1.05.cssRem)
                            .fontWeight(FontWeight.Bold)
                            .color(NeoColor.backgroundPrimary)
                            .textDecorationLine(TextDecorationLine.None)
                    )
                }
            }

            Row(
                modifier = Modifier.fillMaxWidth().gap(1.2.cssRem).flexWrap(FlexWrap.Wrap),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Link(
                    text = "HoloMarket legacy Android app store home",
                    path = "/holomarket",
                    modifier = Modifier.fontSize(1.cssRem).color(RetroColor.skyBlue)
                )
                Link(
                    text = "Read devlogs & opinions on Neotica Forum",
                    path = "/forum",
                    modifier = Modifier.fontSize(1.cssRem).color(RetroColor.babyBlue)
                )
                Link(
                    text = "Inspect HoloMarket source code on GitHub",
                    path = HoloMarketGuideInfo.GITHUB_URL,
                    modifier = Modifier.fontSize(1.cssRem).color(RetroColor.skyBlue)
                )
                Link(
                    text = "Join the Neotica Discord community",
                    path = Constants.DISCORD_INVITE_URL,
                    modifier = Modifier.fontSize(1.cssRem).color(RetroColor.babyBlue)
                )
            }
        }
    }
}

@Composable
private fun RelatedGuidesSection(currentPath: String) {
    val others = HoloMarketGuideInfo.allGuides.filterNot { it.path == currentPath }
    Section(attrs = Modifier.fillMaxWidth().toAttrs()) {
        Column(modifier = Modifier.fillMaxWidth().gap(0.85.cssRem)) {
            GuideH2("More Official Neotica Guides")
            others.forEach { guide ->
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .backgroundColor(NeoColor.backgroundPrimaryTransparent)
                        .border(2.px, LineStyle.Solid, RetroColor.steelBlue.copy(alpha = 85))
                        .borderRadius(4.px)
                        .padding(leftRight = 1.cssRem, topBottom = 0.85.cssRem)
                        .boxShadow(2.px, 2.px, color = Color.rgb(0, 0, 0).copy(alpha = 110))
                ) {
                    Column(modifier = Modifier.fillMaxWidth().gap(0.35.cssRem)) {
                        Link(
                            text = guide.title,
                            path = guide.path,
                            modifier = Modifier
                                .fontSize(1.2.cssRem)
                                .fontWeight(FontWeight.Bold)
                                .color(RetroColor.babyBlue)
                        )
                        P(
                            attrs = Modifier
                                .margin(0.px)
                                .fontSize(0.98.cssRem)
                                .lineHeight(1.5)
                                .color(RetroColor.beige)
                                .toAttrs()
                        ) {
                            Text(guide.shortSummary)
                        }
                    }
                }
            }
        }
    }
}
