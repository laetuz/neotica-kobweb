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
 * Early-2010s BlackBerry / RIM (2010–2011) enterprise-consumer corporate portal prototype.
 * Cool metallic slate page backdrop (#E4E7EC) framing a boxed 960px white portal sheet,
 * obsidian chrome nav bar with #0072B8 blue enterprise underline, dark navy-steel hero banner,
 * steel-header product panels, and charcoal corporate footer.
 */
@Page(routeOverride = "/ecosystem-blackberry")
@Composable
fun EcosystemBlackBerryPage() {
    LaunchedEffect(Unit) {
        document.title = EcosystemContent.META_TITLE
    }

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .minHeight(100.vh)
            .backgroundColor(Color.rgb(0xE4, 0xE7, 0xEC))
            .color(Color.rgb(0x22, 0x26, 0x2A))
            .fontFamily("Arial", "Helvetica", "Verdana", "sans-serif")
            .padding(top = 0.px, right = 12.px, bottom = 28.px, left = 12.px),
        contentAlignment = Alignment.TopCenter
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .maxWidth(960.px)
                .backgroundColor(Color.rgb(0xFF, 0xFF, 0xFF))
                .styleModifier {
                    property("border-left", "1px solid #C2C7CE")
                    property("border-right", "1px solid #C2C7CE")
                    property("border-bottom", "1px solid #C2C7CE")
                    property("box-shadow", "0 2px 8px rgba(0,0,0,0.14)")
                }
        ) {
            BlackBerryTopChrome()
            BlackBerryHeroBanner()

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 22.px, right = 22.px, bottom = 24.px, left = 22.px)
                    .gap(22.px)
            ) {
                BlackBerryProductMatrix()
                BlackBerryNeoserverBox()
                BlackBerryChronology()
            }

            BlackBerryFooter()
        }
    }
}

@Composable
private fun BlackBerryTopChrome() {
    Column(modifier = Modifier.fillMaxWidth()) {
        // Slim utility bar above main chrome
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .backgroundColor(Color.rgb(0x14, 0x16, 0x19))
                .padding(top = 5.px, bottom = 5.px, left = 22.px, right = 22.px)
                .gap(12.px)
                .flexWrap(FlexWrap.Wrap),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            SpanText(
                text = "NEOTICA CORPORATION \u2014 PALO ALTO, CA (2009\u20132015 ARCHIVE)",
                modifier = Modifier.fontSize(10.px).color(Color.rgb(0x9A, 0xA4, 0xB0))
            )
            Link(
                path = "https://neotica.id",
                text = "Enterprise B2B: neotica.id \u00BB",
                variant = UndecoratedLinkVariant.then(UncoloredLinkVariant),
                modifier = Modifier.fontSize(10.px).color(Color.rgb(0x6B, 0xB8, 0xE8))
            )
        }

        // Obsidian glossy main navigation bar with iconic BlackBerry enterprise blue bottom bar
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 12.px, bottom = 12.px, left = 22.px, right = 22.px)
                .gap(16.px)
                .flexWrap(FlexWrap.Wrap)
                .styleModifier {
                    property("background", "linear-gradient(to bottom, #3A3F47 0%, #23272D 52%, #191C21 100%)")
                    property("border-bottom", "3px solid #0072B8")
                },
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Link(
                path = "/ecosystem-blackberry",
                variant = UndecoratedLinkVariant.then(UncoloredLinkVariant)
            ) {
                Row(modifier = Modifier.gap(8.px), verticalAlignment = Alignment.CenterVertically) {
                    SpanText(
                        text = "NEOTICA",
                        modifier = Modifier
                            .fontSize(18.px)
                            .fontWeight(FontWeight.Bold)
                            .color(Color.rgb(0xFF, 0xFF, 0xFF))
                            .styleModifier { property("letter-spacing", "0.06em") }
                    )
                    SpanText(
                        text = "CONSUMER DIVISION",
                        modifier = Modifier
                            .fontSize(10.px)
                            .fontWeight(FontWeight.Bold)
                            .color(Color.rgb(0x74, 0xBE, 0xEB))
                            .styleModifier { property("letter-spacing", "0.08em") }
                    )
                }
            }

            Row(modifier = Modifier.gap(16.px).flexWrap(FlexWrap.Wrap), verticalAlignment = Alignment.CenterVertically) {
                BlackBerryNavLink("HoloMarket", "/holomarket")
                BlackBerryNavLink("Neoverse", "/neoverse")
                BlackBerryNavLink("Orpheum", "/orpheum")
                BlackBerryNavLink("MiniDroid", "/minidroid")
                A(
                    href = "#heritage",
                    attrs = Modifier
                        .fontSize(12.px)
                        .fontWeight(FontWeight.Bold)
                        .color(Color.rgb(0xD8, 0xDF, 0xE7))
                        .textDecorationLine(TextDecorationLine.None)
                        .toAttrs()
                ) { Text("Heritage") }
            }
        }
    }
}

@Composable
private fun BlackBerryNavLink(label: String, path: String) {
    Link(
        path = path,
        text = label,
        variant = UndecoratedLinkVariant.then(UncoloredLinkVariant),
        modifier = Modifier
            .fontSize(12.px)
            .fontWeight(FontWeight.Bold)
            .color(Color.rgb(0xD8, 0xDF, 0xE7))
    )
}

@Composable
private fun BlackBerryHeroBanner() {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(top = 28.px, bottom = 28.px, left = 24.px, right = 24.px)
            .gap(24.px)
            .flexWrap(FlexWrap.Wrap)
            .styleModifier {
                property(
                    "background",
                    "linear-gradient(135deg, #0E1621 0%, #1B2B40 55%, #0D141E 100%)"
                )
                property("border-bottom", "1px solid #0B111A")
            },
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(modifier = Modifier.weight(1f).minWidth(280.px).gap(10.px)) {
            SpanText(
                text = EcosystemContent.HERO_HEADLINE,
                modifier = Modifier
                    .fontSize(28.px)
                    .fontWeight(FontWeight.Bold)
                    .lineHeight(1.18)
                    .color(Color.rgb(0xFF, 0xFF, 0xFF))
                    .fontFamily("Trebuchet MS", "Arial", "sans-serif")
            )
            SpanText(
                text = EcosystemContent.HERO_SUBHEADLINE,
                modifier = Modifier
                    .fontSize(13.px)
                    .lineHeight(1.55)
                    .color(Color.rgb(0xC6, 0xD2, 0xDF))
                    .maxWidth(560.px)
            )
            Row(modifier = Modifier.margin(top = 6.px).gap(10.px).flexWrap(FlexWrap.Wrap)) {
                A(
                    href = "#products",
                    attrs = Modifier
                        .padding(top = 7.px, bottom = 7.px, left = 16.px, right = 16.px)
                        .borderRadius(3.px)
                        .fontSize(12.px)
                        .fontWeight(FontWeight.Bold)
                        .color(Color.rgb(0xFF, 0xFF, 0xFF))
                        .textDecorationLine(TextDecorationLine.None)
                        .cursor(Cursor.Pointer)
                        .styleModifier {
                            property("background", "linear-gradient(to bottom, #1E90D6 0%, #006BB0 100%)")
                            property("border", "1px solid #00548B")
                            property("box-shadow", "inset 0 1px 0 rgba(255,255,255,0.3)")
                        }
                        .toAttrs()
                ) { Text("Explore Products \u00BB") }

                A(
                    href = "#heritage",
                    attrs = Modifier
                        .padding(top = 7.px, bottom = 7.px, left = 14.px, right = 14.px)
                        .borderRadius(3.px)
                        .fontSize(12.px)
                        .fontWeight(FontWeight.Bold)
                        .color(Color.rgb(0xE0, 0xE7, 0xEE))
                        .textDecorationLine(TextDecorationLine.None)
                        .cursor(Cursor.Pointer)
                        .styleModifier {
                            property("background", "linear-gradient(to bottom, #343C47 0%, #22272F 100%)")
                            property("border", "1px solid #4A5563")
                        }
                        .toAttrs()
                ) { Text("Corporate Heritage") }
            }
        }

        // Compact corporate archive dossier panel on the right
        Column(
            modifier = Modifier
                .width(250.px)
                .backgroundColor(Color.rgba(0x0A, 0x10, 0x18, 0xC8))
                .border(1.px, LineStyle.Solid, Color.rgb(0x31, 0x45, 0x5C))
                .borderRadius(3.px)
                .padding(12.px)
                .gap(5.px)
        ) {
            SpanText(
                text = "CORPORATE PROFILE",
                modifier = Modifier
                    .fontSize(10.px)
                    .fontWeight(FontWeight.Bold)
                    .color(Color.rgb(0x6B, 0xB8, 0xE8))
                    .styleModifier { property("letter-spacing", "0.08em") }
            )
            ProfileKeyValue("Entity", "Neotica Corporation")
            ProfileKeyValue("Founder", "Joe Kenzo (2005)")
            ProfileKeyValue("Consumer HQ", "Palo Alto, CA")
            ProfileKeyValue("Active Span", "2009\u20132015")
            ProfileKeyValue("Identity Core", "Neoserver")
        }
    }
}

@Composable
private fun ProfileKeyValue(key: String, value: String) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        SpanText(text = key, modifier = Modifier.fontSize(11.px).color(Color.rgb(0x8D, 0x9E, 0xB0)))
        SpanText(text = value, modifier = Modifier.fontSize(11.px).fontWeight(FontWeight.Bold).color(Color.rgb(0xE8, 0xEE, 0xF5)))
    }
}

@Composable
private fun BlackBerryProductMatrix() {
    Div(
        attrs = Modifier
            .fillMaxWidth()
            .toAttrs { attr("id", "products") }
    ) {
        Column(modifier = Modifier.fillMaxWidth().gap(14.px)) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 6.px)
                    .styleModifier { property("border-bottom", "2px solid #0072B8") },
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                SpanText(
                    text = "Android Software Portfolio",
                    modifier = Modifier
                        .fontSize(16.px)
                        .fontWeight(FontWeight.Bold)
                        .color(Color.rgb(0x1A, 0x22, 0x2B))
                        .fontFamily("Trebuchet MS", "Arial", "sans-serif")
                )
                SpanText(
                    text = "4 Platform Products",
                    modifier = Modifier.fontSize(11.px).color(Color.rgb(0x6C, 0x76, 0x80))
                )
            }

            SimpleGrid(
                numColumns = numColumns(base = 1, md = 2),
                modifier = Modifier.fillMaxWidth().gap(14.px)
            ) {
                EcosystemContent.products.forEach { product ->
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .border(1.px, LineStyle.Solid, Color.rgb(0xC7, 0xCE, 0xD6))
                            .borderRadius(3.px)
                            .backgroundColor(Color.rgb(0xFF, 0xFF, 0xFF)),
                        verticalArrangement = Arrangement.SpaceBetween
                    ) {
                        Column(modifier = Modifier.fillMaxWidth()) {
                            // Classic steel-blue gradient panel header bar
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(top = 8.px, bottom = 8.px, left = 12.px, right = 12.px)
                                    .gap(8.px)
                                    .flexWrap(FlexWrap.Wrap)
                                    .styleModifier {
                                        property("background", "linear-gradient(to bottom, #F4F7FA 0%, #E3E9F0 100%)")
                                        property("border-bottom", "1px solid #C7CED6")
                                    },
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                SpanText(
                                    text = product.name,
                                    modifier = Modifier
                                        .fontSize(14.px)
                                        .fontWeight(FontWeight.Bold)
                                        .color(Color.rgb(0x13, 0x28, 0x3D))
                                )
                                SpanText(
                                    text = product.category + if (product.unifiedLogin) " \u00B7 Neoserver" else "",
                                    modifier = Modifier
                                        .fontSize(10.px)
                                        .fontWeight(FontWeight.Bold)
                                        .color(Color.rgb(0x4F, 0x62, 0x75))
                                )
                            }

                            Column(modifier = Modifier.fillMaxWidth().padding(12.px).gap(7.px)) {
                                SpanText(
                                    text = product.tagline,
                                    modifier = Modifier
                                        .fontSize(12.px)
                                        .fontWeight(FontWeight.Bold)
                                        .color(Color.rgb(0x1F, 0x27, 0x30))
                                )
                                SpanText(
                                    text = product.cardSummary,
                                    modifier = Modifier
                                        .fontSize(12.px)
                                        .lineHeight(1.5)
                                        .color(Color.rgb(0x4D, 0x56, 0x60))
                                )
                                SpanText(
                                    text = "Platforms: ${product.platforms.joinToString(" | ")}",
                                    modifier = Modifier.fontSize(11.px).color(Color.rgb(0x5E, 0x6A, 0x75))
                                )

                                // Strictly respect lore: null on MiniDroid
                                product.lore?.let { lore ->
                                    Column(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .margin(top = 4.px)
                                            .backgroundColor(Color.rgb(0xF6, 0xF8, 0xFA))
                                            .border(1.px, LineStyle.Solid, Color.rgb(0xDD, 0xE3, 0xEA))
                                            .padding(8.px)
                                            .gap(2.px)
                                    ) {
                                        Row(
                                            modifier = Modifier.fillMaxWidth(),
                                            horizontalArrangement = Arrangement.SpaceBetween
                                        ) {
                                            SpanText(
                                                text = "${lore.division} (Est. ${lore.introduced})",
                                                modifier = Modifier.fontSize(10.px).fontWeight(FontWeight.Bold).color(Color.rgb(0x2F, 0x45, 0x5C))
                                            )
                                            SpanText(
                                                text = lore.archiveCode,
                                                modifier = Modifier.fontFamily("IBM Plex Mono", "monospace").fontSize(10.px).color(Color.rgb(0x6A, 0x77, 0x85))
                                            )
                                        }
                                        SpanText(
                                            text = "Rival: ${lore.historicalRival} \u2014 ${lore.note}",
                                            modifier = Modifier.fontSize(10.px).lineHeight(1.4).color(Color.rgb(0x5A, 0x65, 0x70))
                                        )
                                    }
                                }
                            }
                        }

                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .backgroundColor(Color.rgb(0xF8, 0xFA, 0xFC))
                                .padding(top = 8.px, bottom = 8.px, left = 12.px, right = 12.px)
                                .gap(12.px)
                                .flexWrap(FlexWrap.Wrap)
                                .styleModifier { property("border-top", "1px solid #E1E6EC") },
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Link(
                                path = product.route,
                                text = "${product.ctaLabel} \u00BB",
                                variant = UndecoratedLinkVariant.then(UncoloredLinkVariant),
                                modifier = Modifier
                                    .padding(top = 4.px, bottom = 4.px, left = 10.px, right = 10.px)
                                    .borderRadius(2.px)
                                    .fontSize(11.px)
                                    .fontWeight(FontWeight.Bold)
                                    .color(Color.rgb(0xFF, 0xFF, 0xFF))
                                    .styleModifier {
                                        property("background", "linear-gradient(to bottom, #1B86CA 0%, #0065A8 100%)")
                                        property("border", "1px solid #005187")
                                    }
                            )

                            product.secondaryLinks.forEach { link ->
                                Link(
                                    path = link.url,
                                    text = link.label,
                                    variant = UndecoratedLinkVariant.then(UncoloredLinkVariant),
                                    modifier = Modifier
                                        .fontSize(11.px)
                                        .fontWeight(FontWeight.Bold)
                                        .color(Color.rgb(0x00, 0x68, 0xA8))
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
private fun BlackBerryNeoserverBox() {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .backgroundColor(Color.rgb(0xEE, 0xF3, 0xF8))
            .border(1.px, LineStyle.Solid, Color.rgb(0xBD, 0xD0, 0xE2))
            .borderRadius(3.px)
            .padding(14.px)
            .gap(16.px)
            .flexWrap(FlexWrap.Wrap),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(modifier = Modifier.weight(1f).minWidth(260.px).gap(4.px)) {
            SpanText(
                text = "NEOSERVER UNIFIED AUTHENTICATION",
                modifier = Modifier
                    .fontSize(10.px)
                    .fontWeight(FontWeight.Bold)
                    .color(Color.rgb(0x00, 0x65, 0xA8))
                    .styleModifier { property("letter-spacing", "0.06em") }
            )
            SpanText(
                text = EcosystemContent.NEOSERVER_HEADLINE,
                modifier = Modifier.fontSize(14.px).fontWeight(FontWeight.Bold).color(Color.rgb(0x16, 0x26, 0x36))
            )
            SpanText(
                text = EcosystemContent.NEOSERVER_DESC,
                modifier = Modifier.fontSize(12.px).lineHeight(1.5).color(Color.rgb(0x43, 0x52, 0x61))
            )
        }

        Column(modifier = Modifier.gap(4.px)) {
            Link(
                path = "/holomarket",
                text = "\u25B8 HoloMarket",
                variant = UndecoratedLinkVariant.then(UncoloredLinkVariant),
                modifier = Modifier.fontSize(12.px).fontWeight(FontWeight.Bold).color(Color.rgb(0x00, 0x65, 0xA8))
            )
            Link(
                path = "/orpheum",
                text = "\u25B8 Orpheum",
                variant = UndecoratedLinkVariant.then(UncoloredLinkVariant),
                modifier = Modifier.fontSize(12.px).fontWeight(FontWeight.Bold).color(Color.rgb(0x00, 0x65, 0xA8))
            )
            Link(
                path = "/neoverse",
                text = "\u25B8 Neoverse",
                variant = UndecoratedLinkVariant.then(UncoloredLinkVariant),
                modifier = Modifier.fontSize(12.px).fontWeight(FontWeight.Bold).color(Color.rgb(0x00, 0x65, 0xA8))
            )
        }
    }
}

@Composable
private fun BlackBerryChronology() {
    Div(
        attrs = Modifier
            .fillMaxWidth()
            .toAttrs { attr("id", "heritage") }
    ) {
        Column(modifier = Modifier.fillMaxWidth().gap(10.px)) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 6.px)
                    .styleModifier { property("border-bottom", "2px solid #0072B8") },
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                SpanText(
                    text = "Corporate Chronology (2005\u2013Present)",
                    modifier = Modifier
                        .fontSize(16.px)
                        .fontWeight(FontWeight.Bold)
                        .color(Color.rgb(0x1A, 0x22, 0x2B))
                        .fontFamily("Trebuchet MS", "Arial", "sans-serif")
                )
                SpanText(
                    text = "Post-2015 Acquirers: Google, Amazon, Samsung",
                    modifier = Modifier.fontSize(11.px).color(Color.rgb(0x6C, 0x76, 0x80))
                )
            }

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .border(1.px, LineStyle.Solid, Color.rgb(0xD2, 0xD8, 0xDF))
            ) {
                EcosystemContent.timeline.forEachIndexed { index, item ->
                    val bg = if (index % 2 == 0) Color.rgb(0xFF, 0xFF, 0xFF) else Color.rgb(0xF6, 0xF8, 0xFA)
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .backgroundColor(bg)
                            .padding(top = 8.px, bottom = 8.px, left = 12.px, right = 12.px)
                            .gap(14.px)
                            .flexWrap(FlexWrap.Wrap)
                            .styleModifier {
                                if (index < EcosystemContent.timeline.lastIndex) {
                                    property("border-bottom", "1px solid #E2E7EC")
                                }
                            },
                        verticalAlignment = Alignment.Top
                    ) {
                        SpanText(
                            text = "${item.year} \u00B7 ${item.location}",
                            modifier = Modifier
                                .width(150.px)
                                .fontSize(11.px)
                                .fontWeight(FontWeight.Bold)
                                .color(Color.rgb(0x00, 0x5D, 0x99))
                        )
                        Column(modifier = Modifier.weight(1f).minWidth(240.px).gap(2.px)) {
                            SpanText(
                                text = item.title,
                                modifier = Modifier.fontSize(12.px).fontWeight(FontWeight.Bold).color(Color.rgb(0x1C, 0x24, 0x2D))
                            )
                            SpanText(
                                text = item.summary,
                                modifier = Modifier.fontSize(11.px).lineHeight(1.45).color(Color.rgb(0x4E, 0x57, 0x61))
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun BlackBerryFooter() {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .backgroundColor(Color.rgb(0x22, 0x26, 0x2B))
            .padding(top = 14.px, bottom = 16.px, left = 22.px, right = 22.px)
            .gap(6.px)
            .styleModifier { property("border-top", "3px solid #0072B8") }
    ) {
        SpanText(
            text = EcosystemContent.SEPARATION_NOTICE,
            modifier = Modifier.fontSize(11.px).lineHeight(1.45).color(Color.rgb(0x9A, 0xA4, 0xAE))
        )
        Span(
            attrs = Modifier
                .fontSize(11.px)
                .lineHeight(1.45)
                .color(Color.rgb(0xC2, 0xCA, 0xD2))
                .toAttrs()
        ) {
            Text(EcosystemContent.FOOTER_NOTICE_PREFIX)
            Link(
                text = "neotica.id",
                path = "https://neotica.id",
                variant = UndecoratedLinkVariant.then(UncoloredLinkVariant),
                modifier = Modifier.color(Color.rgb(0x6B, 0xB8, 0xE8))
            )
            Text(".")
        }
    }
}
