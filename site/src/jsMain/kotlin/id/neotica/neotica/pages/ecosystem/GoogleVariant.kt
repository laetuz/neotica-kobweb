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
 * Early-2010s Google "Kennedy" / Android.com (2011–2013) corporate directory prototype.
 * Iconic #2D2D2D black sandbar top strip, #F1F1F1 subheader, crisp Arial/Helvetica typography,
 * sharp 2px corners, signature #4D90FE gradient button, red/blue/green/gray accent rules.
 */
@Page(routeOverride = "/ecosystem-google")
@Composable
fun EcosystemGooglePage() {
    LaunchedEffect(Unit) {
        document.title = EcosystemContent.META_TITLE
    }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .minHeight(100.vh)
            .backgroundColor(Color.rgb(0xFF, 0xFF, 0xFF))
            .color(Color.rgb(0x33, 0x33, 0x33))
            .fontFamily("Arial", "Helvetica", "sans-serif"),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        GoogleSandbar()
        GoogleSubHeader()

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .maxWidth(960.px)
                .padding(top = 28.px, right = 20.px, bottom = 40.px, left = 20.px)
                .gap(28.px)
        ) {
            GoogleHeroRow()
            GoogleProductsGrid()
            GoogleHeritageTable()
        }

        GoogleFooter()
    }
}

@Composable
private fun GoogleSandbar() {
    // Signature 2011–2013 Google black utility bar with red active top indicator
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .backgroundColor(Color.rgb(0x2D, 0x2D, 0x2D))
            .styleModifier { property("border-bottom", "1px solid #000000") },
        contentAlignment = Alignment.Center
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .maxWidth(960.px)
                .padding(leftRight = 20.px)
                .gap(18.px)
                .flexWrap(FlexWrap.Wrap),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(modifier = Modifier.gap(18.px).flexWrap(FlexWrap.Wrap), verticalAlignment = Alignment.CenterVertically) {
                SandbarItem("Ecosystem", "/ecosystem-google", active = true)
                SandbarItem("HoloMarket", "/holomarket", active = false)
                SandbarItem("Neoverse", "/neoverse", active = false)
                SandbarItem("Orpheum", "/orpheum", active = false)
                SandbarItem("MiniDroid", "/minidroid", active = false)
            }

            Link(
                path = "https://neotica.id",
                text = "neotica.id",
                variant = UndecoratedLinkVariant.then(UncoloredLinkVariant),
                modifier = Modifier
                    .padding(top = 6.px, bottom = 6.px)
                    .fontSize(12.px)
                    .color(Color.rgb(0xCC, 0xCC, 0xCC))
            )
        }
    }
}

@Composable
private fun SandbarItem(label: String, path: String, active: Boolean) {
    Link(
        path = path,
        text = label,
        variant = UndecoratedLinkVariant.then(UncoloredLinkVariant),
        modifier = Modifier
            .padding(top = 5.px, bottom = 7.px)
            .fontSize(13.px)
            .fontWeight(if (active) FontWeight.Bold else FontWeight.Normal)
            .color(if (active) Color.rgb(0xFF, 0xFF, 0xFF) else Color.rgb(0xCC, 0xCC, 0xCC))
            .styleModifier {
                property("border-top", if (active) "2px solid #DD4B39" else "2px solid transparent")
            }
    )
}

@Composable
private fun GoogleSubHeader() {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .backgroundColor(Color.rgb(0xF1, 0xF1, 0xF1))
            .styleModifier { property("border-bottom", "1px solid #E5E5E5") },
        contentAlignment = Alignment.Center
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .maxWidth(960.px)
                .padding(top = 14.px, bottom = 14.px, left = 20.px, right = 20.px)
                .gap(16.px)
                .flexWrap(FlexWrap.Wrap),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(modifier = Modifier.gap(8.px), verticalAlignment = Alignment.CenterVertically) {
                SpanText(
                    text = "Neotica",
                    modifier = Modifier
                        .fontSize(22.px)
                        .fontWeight(FontWeight.Bold)
                        .color(Color.rgb(0x22, 0x22, 0x22))
                        .styleModifier { property("letter-spacing", "-0.02em") }
                )
                SpanText(
                    text = "Consumer Division Archive",
                    modifier = Modifier
                        .fontSize(14.px)
                        .color(Color.rgb(0x77, 0x77, 0x77))
                )
            }

            Row(modifier = Modifier.gap(16.px).flexWrap(FlexWrap.Wrap), verticalAlignment = Alignment.CenterVertically) {
                A(
                    href = "#products",
                    attrs = Modifier
                        .fontSize(13.px)
                        .color(Color.rgb(0x11, 0x55, 0xCC))
                        .textDecorationLine(TextDecorationLine.None)
                        .toAttrs()
                ) { Text("Products") }
                A(
                    href = "#heritage",
                    attrs = Modifier
                        .fontSize(13.px)
                        .color(Color.rgb(0x11, 0x55, 0xCC))
                        .textDecorationLine(TextDecorationLine.None)
                        .toAttrs()
                ) { Text("Corporate Heritage") }
            }
        }
    }
}

@Composable
private fun GoogleHeroRow() {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(bottom = 22.px)
            .gap(28.px)
            .flexWrap(FlexWrap.Wrap)
            .styleModifier { property("border-bottom", "1px solid #EBEBEB") },
        verticalAlignment = Alignment.Top
    ) {
        Column(modifier = Modifier.weight(1f).minWidth(280.px).gap(12.px)) {
            SpanText(
                text = EcosystemContent.HERO_HEADLINE,
                modifier = Modifier
                    .fontSize(30.px)
                    .fontWeight(FontWeight.Normal)
                    .lineHeight(1.2)
                    .color(Color.rgb(0x22, 0x22, 0x22))
            )
            SpanText(
                text = EcosystemContent.HERO_SUBHEADLINE,
                modifier = Modifier
                    .fontSize(14.px)
                    .lineHeight(1.6)
                    .color(Color.rgb(0x55, 0x55, 0x55))
            )
            Row(modifier = Modifier.margin(top = 6.px).gap(10.px).flexWrap(FlexWrap.Wrap)) {
                A(
                    href = "#products",
                    attrs = Modifier
                        .padding(top = 7.px, bottom = 7.px, left = 16.px, right = 16.px)
                        .borderRadius(2.px)
                        .fontSize(12.px)
                        .fontWeight(FontWeight.Bold)
                        .color(Color.rgb(0xFF, 0xFF, 0xFF))
                        .textDecorationLine(TextDecorationLine.None)
                        .cursor(Cursor.Pointer)
                        .styleModifier {
                            property("background", "linear-gradient(to bottom, #4D90FE 0%, #4787ED 100%)")
                            property("border", "1px solid #3079ED")
                        }
                        .toAttrs()
                ) { Text("Explore Products") }

                A(
                    href = "#heritage",
                    attrs = Modifier
                        .padding(top = 7.px, bottom = 7.px, left = 16.px, right = 16.px)
                        .borderRadius(2.px)
                        .fontSize(12.px)
                        .fontWeight(FontWeight.Bold)
                        .color(Color.rgb(0x44, 0x44, 0x44))
                        .textDecorationLine(TextDecorationLine.None)
                        .cursor(Cursor.Pointer)
                        .styleModifier {
                            property("background", "linear-gradient(to bottom, #F5F5F5 0%, #F1F1F1 100%)")
                            property("border", "1px solid #DCDCDC")
                        }
                        .toAttrs()
                ) { Text("Corporate Heritage") }
            }
        }

        // Right-hand Google Kennedy utility callout box for Neoserver
        Column(
            modifier = Modifier
                .width(300.px)
                .backgroundColor(Color.rgb(0xF5, 0xF5, 0xF5))
                .border(1.px, LineStyle.Solid, Color.rgb(0xE5, 0xE5, 0xE5))
                .borderRadius(2.px)
                .padding(16.px)
                .gap(8.px)
        ) {
            SpanText(
                text = "Neoserver Account",
                modifier = Modifier
                    .fontSize(14.px)
                    .fontWeight(FontWeight.Bold)
                    .color(Color.rgb(0xDD, 0x4B, 0x39))
            )
            SpanText(
                text = EcosystemContent.NEOSERVER_HEADLINE,
                modifier = Modifier
                    .fontSize(13.px)
                    .fontWeight(FontWeight.Bold)
                    .color(Color.rgb(0x22, 0x22, 0x22))
            )
            SpanText(
                text = EcosystemContent.NEOSERVER_DESC,
                modifier = Modifier
                    .fontSize(12.px)
                    .lineHeight(1.5)
                    .color(Color.rgb(0x55, 0x55, 0x55))
            )
            Row(modifier = Modifier.gap(10.px).flexWrap(FlexWrap.Wrap)) {
                GoogleInlineLink("HoloMarket", "/holomarket")
                GoogleInlineLink("Orpheum", "/orpheum")
                GoogleInlineLink("Neoverse", "/neoverse")
            }
        }
    }
}

@Composable
private fun GoogleProductsGrid() {
    val accentByProduct = mapOf(
        "holomarket" to "#A4C639", // Classic Android green
        "neoverse" to "#4D90FE",   // Google Kennedy blue
        "orpheum" to "#DD4B39",    // Google Kennedy red
        "minidroid" to "#777777",  // Neutral system gray
    )

    Div(
        attrs = Modifier
            .fillMaxWidth()
            .toAttrs { attr("id", "products") }
    ) {
        Column(modifier = Modifier.fillMaxWidth().gap(16.px)) {
            SpanText(
                text = "Products",
                modifier = Modifier
                    .fontSize(20.px)
                    .fontWeight(FontWeight.Normal)
                    .color(Color.rgb(0xDD, 0x4B, 0x39))
            )

            SimpleGrid(
                numColumns = numColumns(base = 1, md = 2),
                modifier = Modifier.fillMaxWidth().gap(18.px)
            ) {
                EcosystemContent.products.forEach { product ->
                    val stripeColor = accentByProduct[product.id] ?: "#4D90FE"
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .backgroundColor(Color.rgb(0xFF, 0xFF, 0xFF))
                            .border(1.px, LineStyle.Solid, Color.rgb(0xE5, 0xE5, 0xE5))
                            .borderRadius(2.px)
                            .padding(16.px)
                            .gap(8.px)
                            .styleModifier { property("border-left", "4px solid $stripeColor") },
                        verticalArrangement = Arrangement.SpaceBetween
                    ) {
                        Column(modifier = Modifier.fillMaxWidth().gap(6.px)) {
                            Row(
                                modifier = Modifier.fillMaxWidth().gap(8.px).flexWrap(FlexWrap.Wrap),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Link(
                                    path = product.route,
                                    text = product.name,
                                    variant = UndecoratedLinkVariant.then(UncoloredLinkVariant),
                                    modifier = Modifier
                                        .fontSize(16.px)
                                        .fontWeight(FontWeight.Bold)
                                        .color(Color.rgb(0x11, 0x55, 0xCC))
                                )
                                SpanText(
                                    text = product.category + if (product.unifiedLogin) " | Neoserver" else "",
                                    modifier = Modifier.fontSize(11.px).color(Color.rgb(0x77, 0x77, 0x77))
                                )
                            }

                            SpanText(
                                text = product.tagline,
                                modifier = Modifier
                                    .fontSize(13.px)
                                    .fontWeight(FontWeight.Bold)
                                    .color(Color.rgb(0x22, 0x22, 0x22))
                            )

                            SpanText(
                                text = product.cardSummary,
                                modifier = Modifier
                                    .fontSize(12.px)
                                    .lineHeight(1.55)
                                    .color(Color.rgb(0x55, 0x55, 0x55))
                            )

                            SpanText(
                                text = "Supported: ${product.platforms.joinToString(", ")}",
                                modifier = Modifier.fontSize(11.px).color(Color.rgb(0x66, 0x66, 0x66))
                            )

                            product.lore?.let { lore ->
                                SpanText(
                                    text = "${lore.archiveCode} \u00B7 ${lore.division} (${lore.introduced}) \u00B7 Benchmark: ${lore.historicalRival} \u2014 ${lore.note}",
                                    modifier = Modifier
                                        .margin(top = 4.px)
                                        .padding(top = 6.px)
                                        .fontSize(11.px)
                                        .lineHeight(1.45)
                                        .color(Color.rgb(0x77, 0x77, 0x77))
                                        .styleModifier { property("border-top", "1px solid #F0F0F0") }
                                )
                            }
                        }

                        Row(
                            modifier = Modifier.margin(top = 6.px).gap(12.px).flexWrap(FlexWrap.Wrap),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Link(
                                path = product.route,
                                text = product.ctaLabel,
                                variant = UndecoratedLinkVariant.then(UncoloredLinkVariant),
                                modifier = Modifier
                                    .padding(top = 4.px, bottom = 4.px, left = 10.px, right = 10.px)
                                    .borderRadius(2.px)
                                    .fontSize(11.px)
                                    .fontWeight(FontWeight.Bold)
                                    .color(Color.rgb(0x44, 0x44, 0x44))
                                    .styleModifier {
                                        property("background", "linear-gradient(to bottom, #F5F5F5 0%, #F1F1F1 100%)")
                                        property("border", "1px solid #DCDCDC")
                                    }
                            )

                            product.secondaryLinks.forEach { link ->
                                GoogleInlineLink(link.label, link.url)
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun GoogleInlineLink(label: String, path: String) {
    Link(
        path = path,
        text = label,
        variant = UndecoratedLinkVariant.then(UncoloredLinkVariant),
        modifier = Modifier
            .fontSize(12.px)
            .color(Color.rgb(0x11, 0x55, 0xCC))
    )
}

@Composable
private fun GoogleHeritageTable() {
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
                    .styleModifier { property("border-bottom", "1px solid #EBEBEB") },
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                SpanText(
                    text = "Corporate Heritage",
                    modifier = Modifier
                        .fontSize(20.px)
                        .fontWeight(FontWeight.Normal)
                        .color(Color.rgb(0xDD, 0x4B, 0x39))
                )
                SpanText(
                    text = "Neotica Corporation \u00B7 Joe Kenzo (2005) \u00B7 Palo Alto, CA (2009\u20132015)",
                    modifier = Modifier.fontSize(11.px).color(Color.rgb(0x77, 0x77, 0x77))
                )
            }

            Column(modifier = Modifier.fillMaxWidth()) {
                EcosystemContent.timeline.forEach { item ->
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(top = 10.px, bottom = 10.px)
                            .gap(20.px)
                            .flexWrap(FlexWrap.Wrap)
                            .styleModifier { property("border-bottom", "1px solid #EBEBEB") },
                        verticalAlignment = Alignment.Top
                    ) {
                        Column(modifier = Modifier.width(140.px).gap(2.px)) {
                            SpanText(
                                text = item.year,
                                modifier = Modifier
                                    .fontSize(13.px)
                                    .fontWeight(FontWeight.Bold)
                                    .color(Color.rgb(0x22, 0x22, 0x22))
                            )
                            SpanText(
                                text = item.location,
                                modifier = Modifier.fontSize(11.px).color(Color.rgb(0x77, 0x77, 0x77))
                            )
                        }
                        Column(modifier = Modifier.weight(1f).minWidth(240.px).gap(3.px)) {
                            SpanText(
                                text = item.title,
                                modifier = Modifier
                                    .fontSize(13.px)
                                    .fontWeight(FontWeight.Bold)
                                    .color(Color.rgb(0x22, 0x22, 0x22))
                            )
                            SpanText(
                                text = item.summary,
                                modifier = Modifier
                                    .fontSize(12.px)
                                    .lineHeight(1.55)
                                    .color(Color.rgb(0x55, 0x55, 0x55))
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun GoogleFooter() {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .backgroundColor(Color.rgb(0xF5, 0xF5, 0xF5))
            .styleModifier { property("border-top", "1px solid #E5E5E5") },
        contentAlignment = Alignment.Center
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .maxWidth(960.px)
                .padding(top = 14.px, bottom = 18.px, left = 20.px, right = 20.px)
                .gap(6.px)
        ) {
            SpanText(
                text = EcosystemContent.SEPARATION_NOTICE,
                modifier = Modifier.fontSize(11.px).lineHeight(1.45).color(Color.rgb(0x77, 0x77, 0x77))
            )
            Span(
                attrs = Modifier
                    .fontSize(11.px)
                    .lineHeight(1.45)
                    .color(Color.rgb(0x66, 0x66, 0x66))
                    .toAttrs()
            ) {
                Text(EcosystemContent.FOOTER_NOTICE_PREFIX)
                Link(
                    text = "neotica.id",
                    path = "https://neotica.id",
                    variant = UndecoratedLinkVariant.then(UncoloredLinkVariant),
                    modifier = Modifier.color(Color.rgb(0x11, 0x55, 0xCC))
                )
                Text(".")
            }
        }
    }
}
