package id.neotica.neotica.pages.ecosystem

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import com.varabyte.kobweb.compose.css.Cursor
import com.varabyte.kobweb.compose.css.FontWeight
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
 * Early-2010s Apple.com (2010–2012 Snow Leopard / Lion era) corporate showcase prototype.
 * Fixed 980px centered frame, glossy gunmetal segmented nav bar, Lucida Grande / Helvetica Neue,
 * soft silver billboard, Aqua gradient CTA, 4-column bottom promo shelf, compact hairline footer.
 */
@Page(routeOverride = "/ecosystem-apple")
@Composable
fun EcosystemApplePage() {
    LaunchedEffect(Unit) {
        document.title = EcosystemContent.META_TITLE
    }

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .minHeight(100.vh)
            .backgroundColor(Color.rgb(0xFF, 0xFF, 0xFF))
            .color(Color.rgb(0x33, 0x33, 0x33))
            .fontFamily("Lucida Grande", "Lucida Sans Unicode", "Helvetica Neue", "Helvetica", "Arial", "sans-serif"),
        contentAlignment = Alignment.TopCenter
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .maxWidth(980.px)
                .padding(top = 18.px, right = 16.px, bottom = 36.px, left = 16.px)
                .gap(18.px)
        ) {
            AppleGlossyNavBar()
            AppleHeroBillboard()
            ApplePromoStrip()
            AppleDetailedDirectory()
            AppleNeoserverBar()
            AppleCorporateTimeline()
            AppleFooter()
        }
    }
}

@Composable
private fun AppleGlossyNavBar() {
    val navItems = listOf(
        "Neotica" to "/ecosystem-apple",
        "HoloMarket" to "/holomarket",
        "Neoverse" to "/neoverse",
        "Orpheum" to "/orpheum",
        "MiniDroid" to "/minidroid",
        "Heritage" to "#heritage",
        "neotica.id" to "https://neotica.id",
    )

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .borderRadius(4.px)
            .flexWrap(FlexWrap.Wrap)
            .styleModifier {
                property(
                    "background",
                    "linear-gradient(to bottom, #848484 0%, #6D6D6D 49%, #595959 50%, #6B6B6B 100%)"
                )
                property("border", "1px solid #4A4A4A")
                property(
                    "box-shadow",
                    "inset 0 1px 0 rgba(255,255,255,0.32), 0 1px 3px rgba(0,0,0,0.28)"
                )
            },
        verticalAlignment = Alignment.CenterVertically
    ) {
        navItems.forEachIndexed { index, (label, path) ->
            val isFirst = index == 0
            val dividerStyle = if (index < navItems.lastIndex) "1px solid rgba(0,0,0,0.28)" else "none"
            val highlightLeft = if (index > 0) "1px solid rgba(255,255,255,0.12)" else "none"

            Box(
                modifier = Modifier
                    .weight(1f)
                    .minWidth(100.px)
                    .padding(top = 9.px, bottom = 9.px, left = 10.px, right = 10.px)
                    .styleModifier {
                        property("border-right", dividerStyle)
                        property("border-left", highlightLeft)
                    },
                contentAlignment = Alignment.Center
            ) {
                if (path.startsWith("#")) {
                    A(
                        href = path,
                        attrs = Modifier
                            .fontSize(12.px)
                            .fontWeight(if (isFirst) FontWeight.Bold else FontWeight.Normal)
                            .color(Color.rgb(0xFF, 0xFF, 0xFF))
                            .textDecorationLine(TextDecorationLine.None)
                            .styleModifier { property("text-shadow", "0 -1px 0 rgba(0,0,0,0.55)") }
                            .toAttrs()
                    ) {
                        Text(label)
                    }
                } else {
                    Link(
                        path = path,
                        text = label,
                        variant = UndecoratedLinkVariant.then(UncoloredLinkVariant),
                        modifier = Modifier
                            .fontSize(12.px)
                            .fontWeight(if (isFirst) FontWeight.Bold else FontWeight.Normal)
                            .color(Color.rgb(0xFF, 0xFF, 0xFF))
                            .styleModifier { property("text-shadow", "0 -1px 0 rgba(0,0,0,0.55)") }
                    )
                }
            }
        }
    }
}

@Composable
private fun AppleHeroBillboard() {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .borderRadius(4.px)
            .padding(top = 42.px, bottom = 38.px, left = 36.px, right = 36.px)
            .gap(12.px)
            .styleModifier {
                property("background", "linear-gradient(to bottom, #FFFFFF 0%, #F7F7F7 65%, #ECECEC 100%)")
                property("border", "1px solid #D5D5D5")
                property("box-shadow", "inset 0 1px 0 #FFFFFF, 0 1px 3px rgba(0,0,0,0.08)")
            },
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        SpanText(
            text = "Neotica Corporation \u2014 Consumer Division (2009\u20132015)",
            modifier = Modifier
                .fontSize(12.px)
                .color(Color.rgb(0x66, 0x66, 0x66))
                .textAlign(TextAlign.Center)
        )

        SpanText(
            text = EcosystemContent.HERO_HEADLINE,
            modifier = Modifier
                .fontSize(38.px)
                .fontWeight(FontWeight.Normal)
                .lineHeight(1.15)
                .color(Color.rgb(0x11, 0x11, 0x11))
                .textAlign(TextAlign.Center)
                .fontFamily("Helvetica Neue", "Helvetica", "Arial", "sans-serif")
                .styleModifier { property("letter-spacing", "-0.02em") }
        )

        SpanText(
            text = EcosystemContent.HERO_SUBHEADLINE,
            modifier = Modifier
                .fontSize(16.px)
                .lineHeight(1.5)
                .color(Color.rgb(0x55, 0x55, 0x55))
                .textAlign(TextAlign.Center)
                .maxWidth(660.px)
        )

        Row(
            modifier = Modifier.margin(top = 10.px).gap(16.px).flexWrap(FlexWrap.Wrap),
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically
        ) {
            A(
                href = "#products",
                attrs = Modifier
                    .padding(top = 7.px, bottom = 7.px, left = 18.px, right = 18.px)
                    .borderRadius(4.px)
                    .fontSize(13.px)
                    .fontWeight(FontWeight.Bold)
                    .color(Color.rgb(0xFF, 0xFF, 0xFF))
                    .textDecorationLine(TextDecorationLine.None)
                    .cursor(Cursor.Pointer)
                    .styleModifier {
                        property("background", "linear-gradient(to bottom, #4EA3F7 0%, #247AE2 50%, #1668CE 100%)")
                        property("border", "1px solid #145BB5")
                        property("box-shadow", "inset 0 1px 0 rgba(255,255,255,0.4), 0 1px 2px rgba(0,0,0,0.18)")
                        property("text-shadow", "0 -1px 0 rgba(0,0,0,0.35)")
                    }
                    .toAttrs()
            ) {
                Text("Explore Products")
            }

            A(
                href = "#heritage",
                attrs = Modifier
                    .fontSize(13.px)
                    .color(Color.rgb(0x00, 0x88, 0xCC))
                    .textDecorationLine(TextDecorationLine.None)
                    .cursor(Cursor.Pointer)
                    .toAttrs()
            ) {
                Text("Corporate Heritage \u203A")
            }
        }
    }
}

@Composable
private fun ApplePromoStrip() {
    // Classic 2010–2012 Apple 4-column horizontal promo shelf directly beneath the hero billboard
    SimpleGrid(
        numColumns = numColumns(base = 1, sm = 2, md = 4),
        modifier = Modifier
            .fillMaxWidth()
            .border(1.px, LineStyle.Solid, Color.rgb(0xD8, 0xD8, 0xD8))
            .borderRadius(4.px)
            .styleModifier {
                property("background", "linear-gradient(to bottom, #FAFAFA 0%, #EFEFEF 100%)")
                property("box-shadow", "0 1px 2px rgba(0,0,0,0.06)")
            }
    ) {
        EcosystemContent.products.forEachIndexed { index, product ->
            val borderRight = if (index < EcosystemContent.products.lastIndex) "1px solid #DCDCDC" else "none"
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 14.px, bottom = 14.px, left = 14.px, right = 14.px)
                    .gap(5.px)
                    .styleModifier { property("border-right", borderRight) },
                verticalArrangement = Arrangement.SpaceBetween
            ) {
                Column(modifier = Modifier.gap(4.px)) {
                    SpanText(
                        text = product.name,
                        modifier = Modifier
                            .fontSize(15.px)
                            .fontWeight(FontWeight.Bold)
                            .color(Color.rgb(0x22, 0x22, 0x22))
                    )
                    SpanText(
                        text = product.tagline,
                        modifier = Modifier
                            .fontSize(11.px)
                            .lineHeight(1.4)
                            .color(Color.rgb(0x66, 0x66, 0x66))
                    )
                }

                Link(
                    path = product.route,
                    text = "${product.ctaLabel} \u203A",
                    variant = UndecoratedLinkVariant.then(UncoloredLinkVariant),
                    modifier = Modifier
                        .margin(top = 6.px)
                        .fontSize(11.px)
                        .color(Color.rgb(0x00, 0x88, 0xCC))
                )
            }
        }
    }
}

@Composable
private fun AppleDetailedDirectory() {
    Div(
        attrs = Modifier
            .fillMaxWidth()
            .padding(top = 10.px)
            .toAttrs { attr("id", "products") }
    ) {
        Column(modifier = Modifier.fillMaxWidth().gap(14.px)) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 8.px)
                    .styleModifier { property("border-bottom", "1px solid #D8D8D8") },
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                SpanText(
                    text = "Consumer Software Division Products",
                    modifier = Modifier
                        .fontSize(18.px)
                        .fontWeight(FontWeight.Normal)
                        .color(Color.rgb(0x22, 0x22, 0x22))
                        .fontFamily("Helvetica Neue", "Helvetica", "Arial", "sans-serif")
                )
                SpanText(
                    text = "Palo Alto, CA \u00B7 Android Ecosystem",
                    modifier = Modifier.fontSize(11.px).color(Color.rgb(0x88, 0x88, 0x88))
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
                            .border(1.px, LineStyle.Solid, Color.rgb(0xD9, 0xD9, 0xD9))
                            .borderRadius(4.px)
                            .padding(16.px)
                            .gap(8.px)
                            .styleModifier { property("box-shadow", "0 1px 2px rgba(0,0,0,0.05)") },
                        verticalArrangement = Arrangement.SpaceBetween
                    ) {
                        Column(modifier = Modifier.fillMaxWidth().gap(6.px)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                SpanText(
                                    text = product.name,
                                    modifier = Modifier
                                        .fontSize(17.px)
                                        .fontWeight(FontWeight.Bold)
                                        .color(Color.rgb(0x1D, 0x1D, 0x1D))
                                )
                                SpanText(
                                    text = product.category + (if (product.unifiedLogin) " \u00B7 Neoserver" else ""),
                                    modifier = Modifier.fontSize(11.px).color(Color.rgb(0x77, 0x77, 0x77))
                                )
                            }

                            SpanText(
                                text = product.cardSummary,
                                modifier = Modifier
                                    .fontSize(12.px)
                                    .lineHeight(1.55)
                                    .color(Color.rgb(0x44, 0x44, 0x44))
                            )

                            SpanText(
                                text = "Platforms: ${product.platforms.joinToString(" / ")}",
                                modifier = Modifier.fontSize(11.px).color(Color.rgb(0x66, 0x66, 0x66))
                            )

                            product.lore?.let { lore ->
                                Column(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .margin(top = 4.px)
                                        .backgroundColor(Color.rgb(0xF6, 0xF6, 0xF6))
                                        .border(1.px, LineStyle.Solid, Color.rgb(0xE5, 0xE5, 0xE5))
                                        .borderRadius(3.px)
                                        .padding(8.px)
                                        .gap(3.px)
                                ) {
                                    SpanText(
                                        text = "${lore.division} (${lore.introduced}) \u2014 ${lore.archiveCode} \u00B7 Rival: ${lore.historicalRival}",
                                        modifier = Modifier
                                            .fontSize(11.px)
                                            .fontWeight(FontWeight.Bold)
                                            .color(Color.rgb(0x55, 0x55, 0x55))
                                    )
                                    SpanText(
                                        text = lore.note,
                                        modifier = Modifier.fontSize(11.px).lineHeight(1.45).color(Color.rgb(0x66, 0x66, 0x66))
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
                                .styleModifier { property("border-top", "1px solid #EEEEEE") },
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Link(
                                path = product.route,
                                text = "${product.ctaLabel} \u203A",
                                variant = UndecoratedLinkVariant.then(UncoloredLinkVariant),
                                modifier = Modifier
                                    .fontSize(12.px)
                                    .fontWeight(FontWeight.Bold)
                                    .color(Color.rgb(0x00, 0x88, 0xCC))
                            )
                            product.secondaryLinks.forEach { link ->
                                Link(
                                    path = link.url,
                                    text = link.label,
                                    variant = UndecoratedLinkVariant.then(UncoloredLinkVariant),
                                    modifier = Modifier
                                        .fontSize(11.px)
                                        .color(Color.rgb(0x66, 0x66, 0x66))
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
private fun AppleNeoserverBar() {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .borderRadius(4.px)
            .padding(top = 16.px, bottom = 16.px, left = 20.px, right = 20.px)
            .gap(16.px)
            .flexWrap(FlexWrap.Wrap)
            .styleModifier {
                property("background", "linear-gradient(to bottom, #F4F4F4 0%, #E6E6E6 100%)")
                property("border", "1px solid #CCCCCC")
                property("box-shadow", "inset 0 1px 0 #FFFFFF")
            },
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(modifier = Modifier.weight(1f).minWidth(260.px).gap(4.px)) {
            SpanText(
                text = EcosystemContent.NEOSERVER_HEADLINE,
                modifier = Modifier
                    .fontSize(15.px)
                    .fontWeight(FontWeight.Bold)
                    .color(Color.rgb(0x22, 0x22, 0x22))
            )
            SpanText(
                text = EcosystemContent.NEOSERVER_DESC,
                modifier = Modifier.fontSize(12.px).lineHeight(1.5).color(Color.rgb(0x55, 0x55, 0x55))
            )
        }

        Row(modifier = Modifier.gap(12.px).flexWrap(FlexWrap.Wrap)) {
            AppleSilverPillLink("HoloMarket", "/holomarket")
            AppleSilverPillLink("Orpheum", "/orpheum")
            AppleSilverPillLink("Neoverse", "/neoverse")
        }
    }
}

@Composable
private fun AppleSilverPillLink(label: String, path: String) {
    Link(
        path = path,
        text = label,
        variant = UndecoratedLinkVariant.then(UncoloredLinkVariant),
        modifier = Modifier
            .padding(top = 5.px, bottom = 5.px, left = 12.px, right = 12.px)
            .borderRadius(3.px)
            .fontSize(11.px)
            .fontWeight(FontWeight.Bold)
            .color(Color.rgb(0x33, 0x33, 0x33))
            .styleModifier {
                property("background", "linear-gradient(to bottom, #FFFFFF 0%, #E2E2E2 100%)")
                property("border", "1px solid #B8B8B8")
                property("box-shadow", "inset 0 1px 0 #FFFFFF")
            }
    )
}

@Composable
private fun AppleCorporateTimeline() {
    Div(
        attrs = Modifier
            .fillMaxWidth()
            .padding(top = 8.px)
            .toAttrs { attr("id", "heritage") }
    ) {
        Column(modifier = Modifier.fillMaxWidth().gap(10.px)) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 8.px)
                    .styleModifier { property("border-bottom", "1px solid #D8D8D8") },
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                SpanText(
                    text = "Corporate Heritage (2005\u2013Present)",
                    modifier = Modifier
                        .fontSize(18.px)
                        .fontWeight(FontWeight.Normal)
                        .color(Color.rgb(0x22, 0x22, 0x22))
                        .fontFamily("Helvetica Neue", "Helvetica", "Arial", "sans-serif")
                )
                SpanText(
                    text = "Founded by Joe Kenzo \u00B7 Post-2015 Acquirers: Google, Amazon, Samsung",
                    modifier = Modifier.fontSize(11.px).color(Color.rgb(0x77, 0x77, 0x77))
                )
            }

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .border(1.px, LineStyle.Solid, Color.rgb(0xDD, 0xDD, 0xDD))
                    .borderRadius(4.px)
            ) {
                EcosystemContent.timeline.forEachIndexed { index, item ->
                    val bg = if (index % 2 == 0) Color.rgb(0xFF, 0xFF, 0xFF) else Color.rgb(0xF9, 0xF9, 0xF9)
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .backgroundColor(bg)
                            .padding(top = 9.px, bottom = 9.px, left = 14.px, right = 14.px)
                            .gap(16.px)
                            .flexWrap(FlexWrap.Wrap)
                            .styleModifier {
                                if (index < EcosystemContent.timeline.lastIndex) {
                                    property("border-bottom", "1px solid #E8E8E8")
                                }
                            },
                        verticalAlignment = Alignment.Top
                    ) {
                        SpanText(
                            text = "${item.year} (${item.location})",
                            modifier = Modifier
                                .width(155.px)
                                .fontSize(12.px)
                                .fontWeight(FontWeight.Bold)
                                .color(Color.rgb(0x33, 0x33, 0x33))
                        )
                        Column(modifier = Modifier.weight(1f).minWidth(240.px).gap(2.px)) {
                            SpanText(
                                text = item.title,
                                modifier = Modifier
                                    .fontSize(12.px)
                                    .fontWeight(FontWeight.Bold)
                                    .color(Color.rgb(0x22, 0x22, 0x22))
                            )
                            SpanText(
                                text = item.summary,
                                modifier = Modifier
                                    .fontSize(12.px)
                                    .lineHeight(1.45)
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
private fun AppleFooter() {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .margin(top = 8.px)
            .padding(top = 12.px)
            .gap(6.px)
            .styleModifier { property("border-top", "1px solid #D8D8D8") }
    ) {
        SpanText(
            text = EcosystemContent.SEPARATION_NOTICE,
            modifier = Modifier.fontSize(11.px).lineHeight(1.45).color(Color.rgb(0x88, 0x88, 0x88))
        )
        Span(
            attrs = Modifier
                .fontSize(11.px)
                .lineHeight(1.45)
                .color(Color.rgb(0x77, 0x77, 0x77))
                .toAttrs()
        ) {
            Text(EcosystemContent.FOOTER_NOTICE_PREFIX)
            Link(
                text = "neotica.id",
                path = "https://neotica.id",
                variant = UndecoratedLinkVariant.then(UncoloredLinkVariant),
                modifier = Modifier.color(Color.rgb(0x00, 0x88, 0xCC))
            )
            Text(".")
        }
    }
}
