package id.neotica.neotica.pages.guides

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import com.varabyte.kobweb.compose.css.Cursor
import com.varabyte.kobweb.compose.css.FontWeight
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
import id.neotica.neotica.components.retro.RainbowDivider
import id.neotica.neotica.components.retro.RetroColor
import id.neotica.neotica.components.retro.retroBevel
import id.neotica.neotica.components.retro.retroStarfield
import id.neotica.neotica.utils.trackAiPageView
import org.jetbrains.compose.web.css.FlexWrap
import org.jetbrains.compose.web.css.LineStyle
import org.jetbrains.compose.web.css.cssRem
import org.jetbrains.compose.web.css.px
import org.jetbrains.compose.web.dom.Article
import org.jetbrains.compose.web.dom.H1
import org.jetbrains.compose.web.dom.Main
import org.jetbrains.compose.web.dom.P
import org.jetbrains.compose.web.dom.Section
import org.jetbrains.compose.web.dom.Span
import org.jetbrains.compose.web.dom.Text

private const val GUIDES_SEO_TITLE = "Official Neotica Guides \u2014 Legacy Android & Ecosystem Docs | Neotica"
private const val GUIDES_SEO_DESC = "Official technical guides from Neotica covering HoloMarket legacy Android app store, sideloading APKs on Android 1.5\u20134.4, TLS/SSL fixes, and ecosystem tools."

@InitRoute
fun initGuidesIndex(ctx: InitRouteContext) {
    ctx.data.add(NeoLayoutData(GUIDES_SEO_TITLE))
}

@Page(routeOverride = "/guides")
@Layout(".components.layouts.NeoPageLayout")
@Composable
fun NeoticaGuidesIndexPage() {
    LaunchedEffect(Unit) {
        injectHoloMarketSeoHead(
            title = GUIDES_SEO_TITLE,
            description = GUIDES_SEO_DESC,
            canonicalUrl = "https://neotica.id/guides",
            ogType = "website",
            siteName = "Neotica Official Guides",
        )
        trackAiPageView("/guides")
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
            Article(attrs = Modifier.fillMaxWidth().maxWidth(820.px).toAttrs()) {
                Column(modifier = Modifier.fillMaxWidth().gap(1.4.cssRem)) {
                    Column(
                        modifier = Modifier.fillMaxWidth().gap(0.6.cssRem),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        H1(
                            attrs = Modifier
                                .margin(0.px)
                                .fontSize(2.6.cssRem)
                                .fontWeight(FontWeight.Bold)
                                .color(RetroColor.babyBlue)
                                .textAlign(TextAlign.Center)
                                .textShadow(3.px, 3.px, color = RetroColor.navy.copy(alpha = 200))
                                .toAttrs()
                        ) {
                            Text("\u2726  Neotica Official Guides  \u2726")
                        }

                        P(
                            attrs = Modifier
                                .margin(0.px)
                                .maxWidth(660.px)
                                .fontSize(1.08.cssRem)
                                .lineHeight(1.6)
                                .color(RetroColor.cream)
                                .textAlign(TextAlign.Center)
                                .toAttrs()
                        ) {
                            Text("Authoritative technical documentation, compatibility benchmarks, and step-by-step walkthroughs for HoloMarket legacy Android app store and the wider Neotica ecosystem.")
                        }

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
                    }

                    RainbowDivider()

                    Section(attrs = Modifier.fillMaxWidth().toAttrs()) {
                        Column(modifier = Modifier.fillMaxWidth().gap(0.9.cssRem)) {
                            GuideH2("HoloMarket & Legacy Android Guides")
                            HoloMarketGuideInfo.allGuides.forEach { guide ->
                                Box(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .backgroundColor(NeoColor.backgroundPrimaryTransparent)
                                        .border(2.px, LineStyle.Solid, RetroColor.steelBlue.copy(alpha = 95))
                                        .borderRadius(4.px)
                                        .padding(leftRight = 1.15.cssRem, topBottom = 0.95.cssRem)
                                        .boxShadow(2.px, 2.px, color = Color.rgb(0, 0, 0).copy(alpha = 115))
                                ) {
                                    Column(modifier = Modifier.fillMaxWidth().gap(0.45.cssRem)) {
                                        Row(
                                            modifier = Modifier.fillMaxWidth().gap(0.5.cssRem).flexWrap(FlexWrap.Wrap),
                                            verticalAlignment = Alignment.CenterVertically
                                        ) {
                                            Box(
                                                modifier = Modifier
                                                    .backgroundColor(RetroColor.royalBlue.copy(alpha = 85))
                                                    .border(1.px, LineStyle.Solid, RetroColor.skyBlue.copy(alpha = 150))
                                                    .borderRadius(3.px)
                                                    .padding(leftRight = 0.5.cssRem, topBottom = 0.1.cssRem)
                                            ) {
                                                SpanText(
                                                    text = guide.topic.uppercase(),
                                                    modifier = Modifier
                                                        .fontSize(0.82.cssRem)
                                                        .fontWeight(FontWeight.Bold)
                                                        .color(RetroColor.cream)
                                                )
                                            }
                                            SpanText(
                                                text = "OFFICIAL GUIDE",
                                                modifier = Modifier.fontSize(0.82.cssRem).color(RetroColor.skyBlue)
                                            )
                                        }

                                        Link(
                                            text = guide.title,
                                            path = guide.path,
                                            modifier = Modifier
                                                .fontSize(1.28.cssRem)
                                                .fontWeight(FontWeight.Bold)
                                                .color(RetroColor.babyBlue)
                                        )

                                        P(
                                            attrs = Modifier
                                                .margin(0.px)
                                                .fontSize(1.02.cssRem)
                                                .lineHeight(1.55)
                                                .color(NeoColor.white)
                                                .toAttrs()
                                        ) {
                                            Text(guide.shortSummary)
                                        }
                                    }
                                }
                            }
                        }
                    }

                    RainbowDivider()

                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .backgroundColor(NeoColor.backgroundPrimaryTransparent)
                            .border(2.px, LineStyle.Solid, RetroColor.skyBlue.copy(alpha = 110))
                            .borderRadius(4.px)
                            .padding(1.15.cssRem)
                            .boxShadow(2.px, 2.px, color = Color.rgb(0, 0, 0).copy(alpha = 115))
                    ) {
                        Column(modifier = Modifier.fillMaxWidth().gap(0.7.cssRem)) {
                            GuideH2("Looking for Devlogs, Opinions & Community Notes?")
                            GuideParagraph(
                                "Visit the Neotica Forum for engineering opinions, legacy Android deep-dives, and behind-the-scenes stories across HoloMarket, Neoverse, and MiniDroid."
                            )
                            Row(
                                modifier = Modifier.fillMaxWidth().gap(0.75.cssRem).flexWrap(FlexWrap.Wrap),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Link(
                                    path = "/forum",
                                    modifier = Modifier
                                        .retroBevel(RetroColor.babyBlue)
                                        .padding(leftRight = 1.2.cssRem, topBottom = 0.5.cssRem)
                                        .cursor(Cursor.Pointer)
                                ) {
                                    SpanText(
                                        text = "Open Neotica Forum \u00BB",
                                        modifier = Modifier
                                            .fontSize(1.08.cssRem)
                                            .fontWeight(FontWeight.Bold)
                                            .color(NeoColor.backgroundPrimary)
                                            .textDecorationLine(TextDecorationLine.None)
                                    )
                                }
                                Link(
                                    path = "/holomarket",
                                    modifier = Modifier
                                        .retroBevel(RetroColor.steelBlue)
                                        .padding(leftRight = 1.2.cssRem, topBottom = 0.5.cssRem)
                                        .cursor(Cursor.Pointer)
                                ) {
                                    SpanText(
                                        text = "HoloMarket Home",
                                        modifier = Modifier
                                            .fontSize(1.05.cssRem)
                                            .fontWeight(FontWeight.Bold)
                                            .color(NeoColor.backgroundPrimary)
                                            .textDecorationLine(TextDecorationLine.None)
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
