package id.neotica.neotica.pages.ecosystem

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import com.varabyte.kobweb.compose.css.Cursor
import com.varabyte.kobweb.compose.css.FontWeight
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
import com.varabyte.kobweb.silk.components.layout.SimpleGrid
import com.varabyte.kobweb.silk.components.layout.numColumns
import com.varabyte.kobweb.silk.components.navigation.Link
import com.varabyte.kobweb.silk.components.navigation.UncoloredLinkVariant
import com.varabyte.kobweb.silk.components.navigation.UndecoratedLinkVariant
import com.varabyte.kobweb.silk.components.text.SpanText
import kotlinx.browser.document
import org.jetbrains.compose.web.css.FlexWrap
import org.jetbrains.compose.web.css.LineStyle
import org.jetbrains.compose.web.css.px
import org.jetbrains.compose.web.css.vh
import org.jetbrains.compose.web.dom.A
import org.jetbrains.compose.web.dom.Div
import org.jetbrains.compose.web.dom.Span
import org.jetbrains.compose.web.dom.Text

/**
 * Early-2010s HTC / Android OEM (2010–2011) brushed-silver & Android-green corporate portal prototype.
 * Clean white/silver header with signature #69B40F lime-green accents, soft sky-silver hero stage,
 * glossy green Web 2.0 CTA button, crisp bordered product cards, green-tinted Neoserver strip,
 * and OEM press-style corporate timeline.
 */
@Page(routeOverride = "/ecosystem-htc")
@Composable
fun EcosystemHtcPage() {
    LaunchedEffect(Unit) {
        document.title = EcosystemContent.META_TITLE
    }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .minHeight(100.vh)
            .backgroundColor(Color.rgb(0xFF, 0xFF, 0xFF))
            .color(Color.rgb(0x33, 0x33, 0x33))
            .fontFamily("Trebuchet MS", "Helvetica Neue", "Helvetica", "Arial", "sans-serif"),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        HtcHeaderBar()
        HtcHeroStage()

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .maxWidth(960.px)
                .padding(top = 24.px, right = 20.px, bottom = 36.px, left = 20.px)
                .gap(24.px)
        ) {
            HtcProductCards()
            HtcNeoserverCallout()
            HtcCorporateHistory()
        }

        HtcFooter()
    }
}

@Composable
private fun HtcHeaderBar() {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .styleModifier {
                property("background", "linear-gradient(to bottom, #FFFFFF 0%, #F1F3F5 100%)")
                property("border-bottom", "2px solid #69B40F")
                property("box-shadow", "0 1px 3px rgba(0,0,0,0.08)")
            },
        contentAlignment = Alignment.Center
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .maxWidth(960.px)
                .padding(top = 12.px, bottom = 12.px, left = 20.px, right = 20.px)
                .gap(16.px)
                .flexWrap(FlexWrap.Wrap),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Link(
                path = "/ecosystem-htc",
                variant = UndecoratedLinkVariant.then(UncoloredLinkVariant)
            ) {
                Row(modifier = Modifier.gap(8.px), verticalAlignment = Alignment.CenterVertically) {
                    SpanText(
                        text = "neotica",
                        modifier = Modifier
                            .fontSize(24.px)
                            .fontWeight(FontWeight.Bold)
                            .color(Color.rgb(0x69, 0xB4, 0x0F))
                            .styleModifier { property("letter-spacing", "-0.03em") }
                    )
                    SpanText(
                        text = "Android Consumer Division",
                        modifier = Modifier
                            .fontSize(12.px)
                            .color(Color.rgb(0x6B, 0x72, 0x78))
                            .padding(left = 8.px)
                            .styleModifier { property("border-left", "1px solid #D0D5DA") }
                    )
                }
            }

            Row(modifier = Modifier.gap(16.px).flexWrap(FlexWrap.Wrap), verticalAlignment = Alignment.CenterVertically) {
                HtcNavLink("HoloMarket", "/holomarket")
                HtcNavLink("Neoverse", "/neoverse")
                HtcNavLink("Orpheum", "/orpheum")
                HtcNavLink("MiniDroid", "/minidroid")
                A(
                    href = "#heritage",
                    attrs = Modifier
                        .fontSize(13.px)
                        .fontWeight(FontWeight.Bold)
                        .color(Color.rgb(0x46, 0x4D, 0x53))
                        .textDecorationLine(TextDecorationLine.None)
                        .toAttrs()
                ) { Text("Heritage") }
                Link(
                    path = "https://neotica.id",
                    text = "neotica.id \u00BB",
                    variant = UndecoratedLinkVariant.then(UncoloredLinkVariant),
                    modifier = Modifier.fontSize(12.px).color(Color.rgb(0x5A, 0x9A, 0x0C))
                )
            }
        }
    }
}

@Composable
private fun HtcNavLink(label: String, path: String) {
    Link(
        path = path,
        text = label,
        variant = UndecoratedLinkVariant.then(UncoloredLinkVariant),
        modifier = Modifier
            .fontSize(13.px)
            .fontWeight(FontWeight.Bold)
            .color(Color.rgb(0x46, 0x4D, 0x53))
    )
}

@Composable
private fun HtcHeroStage() {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .styleModifier {
                property("background", "linear-gradient(to bottom, #F5F8FA 0%, #E7EEF3 100%)")
                property("border-bottom", "1px solid #D1DAE0")
            },
        contentAlignment = Alignment.Center
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .maxWidth(960.px)
                .padding(top = 34.px, bottom = 34.px, left = 20.px, right = 20.px)
                .gap(10.px)
        ) {
            SpanText(
                text = "Neotica Corporation \u00B7 Palo Alto, California (2009\u20132015)",
                modifier = Modifier.fontSize(12.px).fontWeight(FontWeight.Bold).color(Color.rgb(0x5A, 0x9A, 0x0C))
            )

            SpanText(
                text = EcosystemContent.HERO_HEADLINE,
                modifier = Modifier
                    .fontSize(34.px)
                    .fontWeight(FontWeight.Bold)
                    .lineHeight(1.15)
                    .color(Color.rgb(0x23, 0x28, 0x2D))
            )

            SpanText(
                text = EcosystemContent.HERO_SUBHEADLINE,
                modifier = Modifier
                    .fontSize(15.px)
                    .lineHeight(1.55)
                    .color(Color.rgb(0x4F, 0x58, 0x60))
                    .maxWidth(680.px)
            )

            Row(modifier = Modifier.margin(top = 10.px).gap(12.px).flexWrap(FlexWrap.Wrap)) {
                A(
                    href = "#products",
                    attrs = Modifier
                        .padding(top = 8.px, bottom = 8.px, left = 18.px, right = 18.px)
                        .borderRadius(4.px)
                        .fontSize(13.px)
                        .fontWeight(FontWeight.Bold)
                        .color(Color.rgb(0xFF, 0xFF, 0xFF))
                        .textDecorationLine(TextDecorationLine.None)
                        .cursor(Cursor.Pointer)
                        .styleModifier {
                            property("background", "linear-gradient(to bottom, #8AC628 0%, #64A40E 100%)")
                            property("border", "1px solid #4E8309")
                            property("box-shadow", "inset 0 1px 0 rgba(255,255,255,0.4), 0 1px 2px rgba(0,0,0,0.14)")
                            property("text-shadow", "0 -1px 0 rgba(0,0,0,0.28)")
                        }
                        .toAttrs()
                ) { Text("Explore Products") }

                A(
                    href = "#heritage",
                    attrs = Modifier
                        .padding(top = 8.px, bottom = 8.px, left = 16.px, right = 16.px)
                        .borderRadius(4.px)
                        .fontSize(13.px)
                        .fontWeight(FontWeight.Bold)
                        .color(Color.rgb(0x3D, 0x44, 0x4A))
                        .textDecorationLine(TextDecorationLine.None)
                        .cursor(Cursor.Pointer)
                        .styleModifier {
                            property("background", "linear-gradient(to bottom, #FFFFFF 0%, #E3E7EA 100%)")
                            property("border", "1px solid #BFC6CC")
                            property("box-shadow", "inset 0 1px 0 #FFFFFF")
                        }
                        .toAttrs()
                ) { Text("Corporate Heritage") }
            }
        }
    }
}

@Composable
private fun HtcProductCards() {
    Div(
        attrs = Modifier
            .fillMaxWidth()
            .toAttrs { attr("id", "products") }
    ) {
        Column(modifier = Modifier.fillMaxWidth().gap(14.px)) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 8.px)
                    .styleModifier { property("border-bottom", "1px solid #D7DFE5") },
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                SpanText(
                    text = "Software & Services",
                    modifier = Modifier
                        .fontSize(20.px)
                        .fontWeight(FontWeight.Bold)
                        .color(Color.rgb(0x28, 0x2E, 0x33))
                )
                SpanText(
                    text = "Designed for modern & classic Android hardware",
                    modifier = Modifier.fontSize(12.px).color(Color.rgb(0x73, 0x7C, 0x84))
                )
            }

            SimpleGrid(
                numColumns = numColumns(base = 1, md = 2),
                modifier = Modifier.fillMaxWidth().gap(16.px)
            ) {
                EcosystemContent.products.forEach { product ->
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .backgroundColor(Color.rgb(0xFF, 0xFF, 0xFF))
                            .border(1.px, LineStyle.Solid, Color.rgb(0xD3, 0xDA, 0xE0))
                            .borderRadius(4.px)
                            .padding(16.px)
                            .gap(8.px)
                            .styleModifier {
                                property("border-top", "3px solid #69B40F")
                                property("box-shadow", "0 1px 3px rgba(0,0,0,0.06)")
                            },
                        verticalArrangement = Arrangement.SpaceBetween
                    ) {
                        Column(modifier = Modifier.fillMaxWidth().gap(6.px)) {
                            Row(
                                modifier = Modifier.fillMaxWidth().gap(8.px).flexWrap(FlexWrap.Wrap),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                SpanText(
                                    text = product.name,
                                    modifier = Modifier
                                        .fontSize(18.px)
                                        .fontWeight(FontWeight.Bold)
                                        .color(Color.rgb(0x23, 0x28, 0x2D))
                                )
                                SpanText(
                                    text = product.category + if (product.unifiedLogin) " \u00B7 Neoserver" else "",
                                    modifier = Modifier
                                        .fontSize(11.px)
                                        .fontWeight(FontWeight.Bold)
                                        .color(Color.rgb(0x5A, 0x9A, 0x0C))
                                )
                            }

                            SpanText(
                                text = product.tagline,
                                modifier = Modifier
                                    .fontSize(13.px)
                                    .fontWeight(FontWeight.Bold)
                                    .color(Color.rgb(0x3A, 0x41, 0x48))
                            )

                            SpanText(
                                text = product.cardSummary,
                                modifier = Modifier
                                    .fontSize(12.px)
                                    .lineHeight(1.55)
                                    .color(Color.rgb(0x57, 0x60, 0x68))
                            )

                            SpanText(
                                text = "Platforms: ${product.platforms.joinToString(" \u00B7 ")}",
                                modifier = Modifier.fontSize(11.px).color(Color.rgb(0x6D, 0x76, 0x7E))
                            )

                            // Strictly respect lore: null on MiniDroid
                            product.lore?.let { lore ->
                                Column(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .margin(top = 4.px)
                                        .backgroundColor(Color.rgb(0xF7, 0xF9, 0xFA))
                                        .border(1.px, LineStyle.Solid, Color.rgb(0xE1, 0xE7, 0xEC))
                                        .borderRadius(3.px)
                                        .padding(8.px)
                                        .gap(2.px)
                                ) {
                                    SpanText(
                                        text = "${lore.division} (${lore.introduced}) \u00B7 ${lore.archiveCode} \u00B7 Rival: ${lore.historicalRival}",
                                        modifier = Modifier.fontSize(11.px).fontWeight(FontWeight.Bold).color(Color.rgb(0x45, 0x4E, 0x56))
                                    )
                                    SpanText(
                                        text = lore.note,
                                        modifier = Modifier.fontSize(11.px).lineHeight(1.45).color(Color.rgb(0x64, 0x6E, 0x76))
                                    )
                                }
                            }
                        }

                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .margin(top = 6.px)
                                .padding(top = 8.px)
                                .gap(12.px)
                                .flexWrap(FlexWrap.Wrap)
                                .styleModifier { property("border-top", "1px solid #EAEFF2") },
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Link(
                                path = product.route,
                                text = "${product.ctaLabel} \u00BB",
                                variant = UndecoratedLinkVariant.then(UncoloredLinkVariant),
                                modifier = Modifier
                                    .fontSize(12.px)
                                    .fontWeight(FontWeight.Bold)
                                    .color(Color.rgb(0x55, 0x94, 0x0B))
                            )
                            product.secondaryLinks.forEach { link ->
                                Link(
                                    path = link.url,
                                    text = link.label,
                                    variant = UndecoratedLinkVariant.then(UncoloredLinkVariant),
                                    modifier = Modifier.fontSize(12.px).color(Color.rgb(0x5E, 0x67, 0x70))
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun HtcNeoserverCallout() {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .backgroundColor(Color.rgb(0xF1, 0xF8, 0xE8))
            .border(1.px, LineStyle.Solid, Color.rgb(0xC3, 0xDD, 0x9E))
            .borderRadius(4.px)
            .padding(16.px)
            .gap(16.px)
            .flexWrap(FlexWrap.Wrap),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(modifier = Modifier.weight(1f).minWidth(260.px).gap(4.px)) {
            SpanText(
                text = EcosystemContent.NEOSERVER_HEADLINE,
                modifier = Modifier.fontSize(16.px).fontWeight(FontWeight.Bold).color(Color.rgb(0x2D, 0x4A, 0x07))
            )
            SpanText(
                text = EcosystemContent.NEOSERVER_DESC,
                modifier = Modifier.fontSize(12.px).lineHeight(1.5).color(Color.rgb(0x4A, 0x58, 0x3D))
            )
        }

        Row(modifier = Modifier.gap(10.px).flexWrap(FlexWrap.Wrap)) {
            HtcServiceChip("HoloMarket", "/holomarket")
            HtcServiceChip("Orpheum", "/orpheum")
            HtcServiceChip("Neoverse", "/neoverse")
        }
    }
}

@Composable
private fun HtcServiceChip(label: String, path: String) {
    Link(
        path = path,
        text = "$label \u00BB",
        variant = UndecoratedLinkVariant.then(UncoloredLinkVariant),
        modifier = Modifier
            .padding(top = 5.px, bottom = 5.px, left = 12.px, right = 12.px)
            .borderRadius(3.px)
            .fontSize(12.px)
            .fontWeight(FontWeight.Bold)
            .color(Color.rgb(0x3B, 0x5E, 0x0A))
            .styleModifier {
                property("background", "linear-gradient(to bottom, #FFFFFF 0%, #E7F3D7 100%)")
                property("border", "1px solid #B5D28B")
            }
    )
}

@Composable
private fun HtcCorporateHistory() {
    Div(
        attrs = Modifier
            .fillMaxWidth()
            .toAttrs { attr("id", "heritage") }
    ) {
        Column(modifier = Modifier.fillMaxWidth().gap(12.px)) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 8.px)
                    .styleModifier { property("border-bottom", "1px solid #D7DFE5") },
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                SpanText(
                    text = "Corporate Heritage",
                    modifier = Modifier.fontSize(20.px).fontWeight(FontWeight.Bold).color(Color.rgb(0x28, 0x2E, 0x33))
                )
                SpanText(
                    text = "Founded 2005 by Joe Kenzo \u00B7 Acquirers (2015): Google, Amazon, Samsung",
                    modifier = Modifier.fontSize(11.px).color(Color.rgb(0x73, 0x7C, 0x84))
                )
            }

            Column(modifier = Modifier.fillMaxWidth()) {
                EcosystemContent.timeline.forEach { item ->
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(top = 9.px, bottom = 9.px)
                            .gap(16.px)
                            .flexWrap(FlexWrap.Wrap)
                            .styleModifier { property("border-bottom", "1px solid #E5EAEE") },
                        verticalAlignment = Alignment.Top
                    ) {
                        SpanText(
                            text = "${item.year} \u2014 ${item.location}",
                            modifier = Modifier
                                .width(155.px)
                                .fontSize(12.px)
                                .fontWeight(FontWeight.Bold)
                                .color(Color.rgb(0x55, 0x94, 0x0B))
                        )
                        Column(modifier = Modifier.weight(1f).minWidth(240.px).gap(2.px)) {
                            SpanText(
                                text = item.title,
                                modifier = Modifier.fontSize(13.px).fontWeight(FontWeight.Bold).color(Color.rgb(0x28, 0x2E, 0x33))
                            )
                            SpanText(
                                text = item.summary,
                                modifier = Modifier.fontSize(12.px).lineHeight(1.5).color(Color.rgb(0x57, 0x60, 0x68))
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun HtcFooter() {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .backgroundColor(Color.rgb(0xEF, 0xF2, 0xF4))
            .styleModifier { property("border-top", "2px solid #69B40F") },
        contentAlignment = Alignment.Center
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .maxWidth(960.px)
                .padding(top = 16.px, bottom = 20.px, left = 20.px, right = 20.px)
                .gap(6.px)
        ) {
            SpanText(
                text = EcosystemContent.SEPARATION_NOTICE,
                modifier = Modifier.fontSize(11.px).lineHeight(1.45).color(Color.rgb(0x73, 0x7C, 0x84))
            )
            Span(
                attrs = Modifier
                    .fontSize(11.px)
                    .lineHeight(1.45)
                    .color(Color.rgb(0x5A, 0x63, 0x6B))
                    .toAttrs()
            ) {
                Text(EcosystemContent.FOOTER_NOTICE_PREFIX)
                Link(
                    text = "neotica.id",
                    path = "https://neotica.id",
                    variant = UndecoratedLinkVariant.then(UncoloredLinkVariant),
                    modifier = Modifier.color(Color.rgb(0x55, 0x94, 0x0B))
                )
                Text(".")
            }
        }
    }
}
