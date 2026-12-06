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
import com.varabyte.kobweb.compose.ui.modifiers.*
import com.varabyte.kobweb.compose.ui.styleModifier
import com.varabyte.kobweb.compose.ui.toAttrs
import com.varabyte.kobweb.core.Page
import com.varabyte.kobweb.core.data.add
import com.varabyte.kobweb.core.init.InitRoute
import com.varabyte.kobweb.core.init.InitRouteContext
import com.varabyte.kobweb.core.layout.Layout
import com.varabyte.kobweb.silk.components.layout.SimpleGrid
import com.varabyte.kobweb.silk.components.layout.numColumns
import com.varabyte.kobweb.silk.components.navigation.Link
import com.varabyte.kobweb.silk.components.navigation.UncoloredLinkVariant
import com.varabyte.kobweb.silk.components.navigation.UndecoratedLinkVariant
import com.varabyte.kobweb.silk.components.text.SpanText
import id.neotica.neotica.components.layouts.EcosystemEyebrow
import id.neotica.neotica.components.layouts.EcosystemLayoutData
import id.neotica.neotica.components.layouts.EcosystemPalette
import id.neotica.neotica.components.layouts.injectEcosystemHead
import org.jetbrains.compose.web.css.FlexWrap
import org.jetbrains.compose.web.css.LineStyle
import org.jetbrains.compose.web.css.cssRem
import org.jetbrains.compose.web.css.px
import org.jetbrains.compose.web.dom.A
import org.jetbrains.compose.web.dom.Div
import org.jetbrains.compose.web.dom.Text

private data class ProductLore(
    val division: String,
    val introduced: String,
    val historicalRival: String,
    val archiveCode: String,
    val note: String,
)

private data class SecondaryAction(
    val label: String,
    val url: String,
)

private data class EcosystemProduct(
    val id: String,
    val name: String,
    val route: String,
    val category: String,
    val platforms: List<String>,
    val unifiedLogin: Boolean,
    val tagline: String,
    val cardSummary: String,
    val ctaLabel: String,
    val secondaryLinks: List<SecondaryAction>,
    val lore: ProductLore?,
)

private data class TimelineEntry(
    val year: String,
    val location: String,
    val title: String,
    val summary: String,
)

private val EcosystemProducts = listOf(
    EcosystemProduct(
        id = "holomarket",
        name = "HoloMarket",
        route = "/holomarket",
        category = "Distribution",
        platforms = listOf("Android (Legacy & Modern)", "Web Directory"),
        unifiedLogin = true,
        tagline = "The independent storefront for every generation of Android.",
        cardSummary = "Browse, install, and manage classic and community Android applications through a lightweight storefront built to bypass modern web friction on vintage hardware.",
        ctaLabel = "Explore HoloMarket",
        secondaryLinks = listOf(
            SecondaryAction("GitHub", "https://github.com/neotica/HoloMarket")
        ),
        lore = ProductLore(
            division = "Neotica Distribution",
            introduced = "2009",
            historicalRival = "Android Market",
            archiveCode = "NTC-DIST-09",
            note = "Engineered immediately after the Palo Alto relocation as Neotica's proprietary alternative to Android Market."
        )
    ),
    EcosystemProduct(
        id = "neoverse",
        name = "Neoverse",
        route = "/neoverse",
        category = "Communications",
        platforms = listOf("Android (Modern \u2014 Google Play)", "Android (Legacy \u2014 HoloMarket)"),
        unifiedLogin = true,
        tagline = "Direct, real-time messaging across every era of Android.",
        cardSummary = "A fast, focused Android chat application connecting modern handsets and legacy devices on a single unified network\u2014stripped of social clutter.",
        ctaLabel = "Explore Neoverse",
        secondaryLinks = listOf(
            SecondaryAction("Google Play", "https://play.google.com/store/apps/details?id=id.neotica.neoverse"),
            SecondaryAction("HoloMarket Legacy", "/holomarket/app/id.neotica.neoverse.legacy"),
            SecondaryAction("GitHub", "https://github.com/neotica/Neoverse"),
        ),
        lore = ProductLore(
            division = "Neotica Communications",
            introduced = "2010",
            historicalRival = "BBM & WhatsApp",
            archiveCode = "NTC-COMM-10",
            note = "Built during the height of mobile instant messaging to combine enterprise-grade reliability with open Android accessibility."
        )
    ),
    EcosystemProduct(
        id = "orpheum",
        name = "Orpheum",
        route = "/orpheum",
        category = "Media",
        platforms = listOf("Android (Legacy)", "Web Player"),
        unifiedLogin = true,
        tagline = "Ultra-lightweight music streaming built for real hardware limits.",
        cardSummary = "Stream audio seamlessly from the web or an ultra-compact Android client engineered to perform smoothly where modern streaming apps fail.",
        ctaLabel = "Explore Orpheum",
        secondaryLinks = listOf(
            SecondaryAction("GitHub", "https://github.com/laetuz/Orpheum-Legacy")
        ),
        lore = ProductLore(
            division = "Neotica Media",
            introduced = "2011",
            historicalRival = "Spotify",
            archiveCode = "NTC-MED-11",
            note = "Launched during the 2011 mobile streaming wave to deliver low-overhead digital audio on constrained hardware."
        )
    ),
    EcosystemProduct(
        id = "minidroid",
        name = "MiniDroid",
        route = "/minidroid",
        category = "System Firmware",
        platforms = listOf("Android 1.6 (Custom ROM)"),
        unifiedLogin = false,
        tagline = "Compact Android 1.6 firmware integrated with HoloMarket.",
        cardSummary = "A streamlined Android 1.6 system distribution pre-configured with HoloMarket at the system level.",
        ctaLabel = "Explore MiniDroid",
        secondaryLinks = listOf(
            SecondaryAction("GitHub", "https://github.com/neotica/MiniDroid")
        ),
        lore = null
    ),
)

private val HeritageTimeline = listOf(
    TimelineEntry(
        year = "2005",
        location = "Jakarta",
        title = "Foundation & Symbian Era",
        summary = "Founded by Joe Kenzo in Jakarta as a mobile software engineering firm focused on Symbian OS utilities and applications."
    ),
    TimelineEntry(
        year = "2008\u20132009",
        location = "Palo Alto",
        title = "The Android Pivot",
        summary = "Following the 2008 global financial crisis, Neotica relocated headquarters to Palo Alto and committed exclusively to an integrated Android software ecosystem."
    ),
    TimelineEntry(
        year = "2009",
        location = "Palo Alto",
        title = "HoloMarket Debuts",
        summary = "Launched as Neotica's independent application storefront built to compete directly with Android Market across early Android devices."
    ),
    TimelineEntry(
        year = "2010",
        location = "Palo Alto",
        title = "Neoverse Launches",
        summary = "Introduced as a dedicated real-time Android instant messenger engineered to rival BBM and WhatsApp."
    ),
    TimelineEntry(
        year = "2011",
        location = "Palo Alto",
        title = "Orpheum Enters Digital Audio",
        summary = "Unveiled as Neotica's lightweight music streaming service designed to challenge Spotify on low-spec mobile hardware and constrained networks."
    ),
    TimelineEntry(
        year = "2015",
        location = "Palo Alto",
        title = "Dissolution & Asset Liquidation",
        summary = "Following catastrophic financial collapse, Neotica Corporation dissolved. Core patents, implementations, and consumer assets were acquired by Google, Amazon, and Samsung."
    ),
    TimelineEntry(
        year = "Present",
        location = "Indonesia",
        title = "B2B Reconstitution & Ecosystem Preservation",
        summary = "Reconstituted in Indonesia as an independent B2B software house (neotica.id), while surviving consumer division services remain accessible through this portal."
    ),
)

@InitRoute
fun initEcosystemPage(ctx: InitRouteContext) {
    ctx.data.add(EcosystemLayoutData("Neotica Ecosystem \u2014 Consumer Software Division", "/ecosystem"))
}

@Page(routeOverride = "/ecosystem")
@Layout(".components.layouts.EcosystemLayout")
@Composable
fun EcosystemHubPage() {
    LaunchedEffect(Unit) {
        injectEcosystemHead(
            title = "Neotica Ecosystem \u2014 Consumer Software Division",
            description = "Explore the Neotica Android ecosystem: HoloMarket, Neoverse, Orpheum, and MiniDroid. Engineered for performance across generations of Android hardware.",
            canonicalUrl = "https://neotica.id/ecosystem"
        )
    }

    Column(
        modifier = Modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        EcosystemHeroSection()
        ProductsSection()
        NeoserverSection()
        CorporateHeritageSection()
    }
}

@Composable
private fun EcosystemHeroSection() {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .backgroundColor(EcosystemPalette.surfaceSubtle)
            .styleModifier { property("border-bottom", "1px solid #E8E8ED") },
        contentAlignment = Alignment.Center
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .maxWidth(860.px)
                .padding(leftRight = 1.5.cssRem, topBottom = 4.5.cssRem)
                .gap(1.25.cssRem),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            EcosystemEyebrow("NEOTICA CORPORATION \u00B7 CONSUMER DIVISION ARCHIVE", centered = true)

            SpanText(
                text = "Built for Android. Engineered to endure.",
                modifier = Modifier
                    .fontSize(3.1.cssRem)
                    .fontWeight(FontWeight.Bold)
                    .lineHeight(1.08)
                    .color(EcosystemPalette.textPrimary)
                    .textAlign(TextAlign.Center)
                    .styleModifier { property("letter-spacing", "-0.03em") }
            )

            SpanText(
                text = "One vertically integrated suite of software\u2014distribution, messaging, streaming, and system firmware\u2014unified by Neoserver.",
                modifier = Modifier
                    .fontSize(1.2.cssRem)
                    .lineHeight(1.55)
                    .color(EcosystemPalette.textSecondary)
                    .textAlign(TextAlign.Center)
                    .maxWidth(680.px)
            )

            Row(
                modifier = Modifier
                    .margin(top = 0.75.cssRem)
                    .gap(0.85.cssRem)
                    .flexWrap(FlexWrap.Wrap),
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically
            ) {
                A(
                    href = "#products",
                    attrs = Modifier
                        .backgroundColor(EcosystemPalette.accent)
                        .color(EcosystemPalette.surface)
                        .padding(leftRight = 1.5.cssRem, topBottom = 0.75.cssRem)
                        .borderRadius(999.px)
                        .fontSize(0.95.cssRem)
                        .fontWeight(FontWeight.Medium)
                        .textDecorationLine(TextDecorationLine.None)
                        .cursor(Cursor.Pointer)
                        .toAttrs()
                ) {
                    Text("Explore Products")
                }

                A(
                    href = "#heritage",
                    attrs = Modifier
                        .backgroundColor(EcosystemPalette.surface)
                        .color(EcosystemPalette.accentDark)
                        .border(1.px, LineStyle.Solid, EcosystemPalette.border)
                        .padding(leftRight = 1.5.cssRem, topBottom = 0.75.cssRem)
                        .borderRadius(999.px)
                        .fontSize(0.95.cssRem)
                        .fontWeight(FontWeight.Medium)
                        .textDecorationLine(TextDecorationLine.None)
                        .cursor(Cursor.Pointer)
                        .toAttrs()
                ) {
                    Text("Corporate Heritage")
                }
            }
        }
    }
}

@Composable
private fun ProductsSection() {
    Div(
        attrs = Modifier
            .fillMaxWidth()
            .backgroundColor(EcosystemPalette.surface)
            .toAttrs { attr("id", "products") }
    ) {
        Box(
            modifier = Modifier.fillMaxWidth(),
            contentAlignment = Alignment.Center
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .maxWidth(1080.px)
                    .padding(leftRight = 1.5.cssRem, topBottom = 4.cssRem)
                    .gap(2.cssRem)
            ) {
                Column(modifier = Modifier.gap(0.5.cssRem).maxWidth(680.px)) {
                    EcosystemEyebrow("PRODUCT LINEUP")
                    SpanText(
                        text = "The Neotica Android Suite",
                        modifier = Modifier
                            .fontSize(2.1.cssRem)
                            .fontWeight(FontWeight.Bold)
                            .lineHeight(1.15)
                            .color(EcosystemPalette.textPrimary)
                            .styleModifier { property("letter-spacing", "-0.025em") }
                    )
                    SpanText(
                        text = "Four focused software platforms built for real-world Android hardware across generations.",
                        modifier = Modifier
                            .fontSize(1.02.cssRem)
                            .lineHeight(1.55)
                            .color(EcosystemPalette.textSecondary)
                    )
                }

                SimpleGrid(
                    numColumns = numColumns(base = 1, md = 2),
                    modifier = Modifier.fillMaxWidth().gap(1.4.cssRem)
                ) {
                    EcosystemProducts.forEach { product ->
                        ProductShowcaseCard(product)
                    }
                }
            }
        }
    }
}

@Composable
private fun ProductShowcaseCard(product: EcosystemProduct) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .backgroundColor(EcosystemPalette.surfaceAlt)
            .border(1.px, LineStyle.Solid, EcosystemPalette.borderLight)
            .borderRadius(20.px)
            .padding(1.75.cssRem)
            .gap(1.05.cssRem),
        verticalArrangement = Arrangement.SpaceBetween
    ) {
        Column(modifier = Modifier.fillMaxWidth().gap(0.85.cssRem)) {
            Row(
                modifier = Modifier.fillMaxWidth().gap(0.6.cssRem).flexWrap(FlexWrap.Wrap),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                SpanText(
                    text = product.category,
                    modifier = Modifier
                        .fontSize(0.74.cssRem)
                        .fontWeight(FontWeight.SemiBold)
                        .color(EcosystemPalette.textMuted)
                        .styleModifier {
                            property("letter-spacing", "0.07em")
                            property("text-transform", "uppercase")
                        }
                )

                if (product.unifiedLogin) {
                    Box(
                        modifier = Modifier
                            .backgroundColor(EcosystemPalette.accentTint)
                            .borderRadius(999.px)
                            .padding(leftRight = 0.65.cssRem, topBottom = 0.18.cssRem)
                    ) {
                        SpanText(
                            text = "Neoserver ID",
                            modifier = Modifier
                                .fontSize(0.72.cssRem)
                                .fontWeight(FontWeight.SemiBold)
                                .color(EcosystemPalette.accentDark)
                        )
                    }
                }
            }

            Column(modifier = Modifier.gap(0.35.cssRem)) {
                SpanText(
                    text = product.name,
                    modifier = Modifier
                        .fontSize(1.65.cssRem)
                        .fontWeight(FontWeight.Bold)
                        .color(EcosystemPalette.textPrimary)
                        .styleModifier { property("letter-spacing", "-0.02em") }
                )
                SpanText(
                    text = product.tagline,
                    modifier = Modifier
                        .fontSize(1.02.cssRem)
                        .fontWeight(FontWeight.Medium)
                        .lineHeight(1.4)
                        .color(EcosystemPalette.textPrimary)
                )
            }

            SpanText(
                text = product.cardSummary,
                modifier = Modifier
                    .fontSize(0.92.cssRem)
                    .lineHeight(1.6)
                    .color(EcosystemPalette.textSecondary)
            )

            Row(
                modifier = Modifier.fillMaxWidth().gap(0.45.cssRem).flexWrap(FlexWrap.Wrap)
            ) {
                product.platforms.forEach { platform ->
                    Box(
                        modifier = Modifier
                            .backgroundColor(EcosystemPalette.surface)
                            .border(1.px, LineStyle.Solid, EcosystemPalette.borderLight)
                            .borderRadius(999.px)
                            .padding(leftRight = 0.65.cssRem, topBottom = 0.22.cssRem)
                    ) {
                        SpanText(
                            text = platform,
                            modifier = Modifier
                                .fontSize(0.75.cssRem)
                                .fontWeight(FontWeight.Medium)
                                .color(EcosystemPalette.textSecondary)
                        )
                    }
                }
            }

            // Strictly render archival lore metadata only when non-null (never fabricate for MiniDroid)
            product.lore?.let { lore ->
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .margin(top = 0.25.cssRem)
                        .backgroundColor(EcosystemPalette.surface)
                        .border(1.px, LineStyle.Solid, EcosystemPalette.borderLight)
                        .borderRadius(12.px)
                        .padding(0.9.cssRem)
                        .gap(0.4.cssRem)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth().gap(0.5.cssRem).flexWrap(FlexWrap.Wrap),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        SpanText(
                            text = "${lore.division} \u00B7 Est. ${lore.introduced}",
                            modifier = Modifier
                                .fontSize(0.75.cssRem)
                                .fontWeight(FontWeight.SemiBold)
                                .color(EcosystemPalette.textPrimary)
                        )
                        SpanText(
                            text = lore.archiveCode,
                            modifier = Modifier
                                .fontFamily("IBM Plex Mono", "monospace")
                                .fontSize(0.72.cssRem)
                                .color(EcosystemPalette.textMuted)
                        )
                    }
                    SpanText(
                        text = lore.note,
                        modifier = Modifier
                            .fontSize(0.8.cssRem)
                            .lineHeight(1.5)
                            .color(EcosystemPalette.textSecondary)
                    )
                    SpanText(
                        text = "Historical benchmark: ${lore.historicalRival}",
                        modifier = Modifier
                            .fontSize(0.75.cssRem)
                            .color(EcosystemPalette.textMuted)
                    )
                }
            }
        }

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .margin(top = 0.5.cssRem)
                .gap(0.9.cssRem)
                .flexWrap(FlexWrap.Wrap),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Link(
                path = product.route,
                variant = UndecoratedLinkVariant.then(UncoloredLinkVariant),
                modifier = Modifier
                    .backgroundColor(EcosystemPalette.accent)
                    .color(EcosystemPalette.surface)
                    .padding(leftRight = 1.15.cssRem, topBottom = 0.55.cssRem)
                    .borderRadius(999.px)
                    .fontSize(0.88.cssRem)
                    .fontWeight(FontWeight.Medium)
                    .cursor(Cursor.Pointer)
            ) {
                SpanText(product.ctaLabel)
            }

            product.secondaryLinks.forEach { link ->
                Link(
                    path = link.url,
                    variant = UndecoratedLinkVariant.then(UncoloredLinkVariant),
                    modifier = Modifier
                        .fontSize(0.85.cssRem)
                        .fontWeight(FontWeight.Medium)
                        .color(EcosystemPalette.accentDark)
                ) {
                    SpanText("${link.label} \u203A")
                }
            }
        }
    }
}

@Composable
private fun NeoserverSection() {
    Div(
        attrs = Modifier
            .fillMaxWidth()
            .backgroundColor(EcosystemPalette.darkSurface)
            .toAttrs { attr("id", "neoserver") }
    ) {
        Box(
            modifier = Modifier.fillMaxWidth(),
            contentAlignment = Alignment.Center
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .maxWidth(920.px)
                    .padding(leftRight = 1.5.cssRem, topBottom = 4.2.cssRem)
                    .gap(1.1.cssRem),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                EcosystemEyebrow("UNIFIED IDENTITY \u00B7 NEOSERVER", dark = true, centered = true)

                SpanText(
                    text = "One Neoserver account. Every Neotica service.",
                    modifier = Modifier
                        .fontSize(2.3.cssRem)
                        .fontWeight(FontWeight.Bold)
                        .lineHeight(1.12)
                        .color(EcosystemPalette.darkText)
                        .textAlign(TextAlign.Center)
                        .styleModifier { property("letter-spacing", "-0.025em") }
                )

                SpanText(
                    text = "A single unified login powered by Neoserver connects your identity seamlessly across HoloMarket, Orpheum, and Neoverse\u2014bridging modern and legacy Android hardware without fragmented credentials.",
                    modifier = Modifier
                        .fontSize(1.05.cssRem)
                        .lineHeight(1.6)
                        .color(EcosystemPalette.darkMuted)
                        .textAlign(TextAlign.Center)
                        .maxWidth(680.px)
                )

                Row(
                    modifier = Modifier
                        .margin(top = 0.75.cssRem)
                        .gap(0.75.cssRem)
                        .flexWrap(FlexWrap.Wrap),
                    horizontalArrangement = Arrangement.Center
                ) {
                    NeoserverServicePill("HoloMarket", "/holomarket")
                    NeoserverServicePill("Orpheum", "/orpheum")
                    NeoserverServicePill("Neoverse", "/neoverse")
                }
            }
        }
    }
}

@Composable
private fun NeoserverServicePill(name: String, route: String) {
    Link(
        path = route,
        variant = UndecoratedLinkVariant.then(UncoloredLinkVariant),
        modifier = Modifier
            .backgroundColor(EcosystemPalette.darkSurfaceAlt)
            .border(1.px, LineStyle.Solid, EcosystemPalette.darkBorder)
            .borderRadius(999.px)
            .padding(leftRight = 1.1.cssRem, topBottom = 0.5.cssRem)
            .cursor(Cursor.Pointer)
    ) {
        SpanText(
            text = "$name \u203A",
            modifier = Modifier
                .fontSize(0.88.cssRem)
                .fontWeight(FontWeight.Medium)
                .color(EcosystemPalette.darkText)
        )
    }
}

@Composable
private fun CorporateHeritageSection() {
    Div(
        attrs = Modifier
            .fillMaxWidth()
            .backgroundColor(EcosystemPalette.surface)
            .toAttrs { attr("id", "heritage") }
    ) {
        Box(
            modifier = Modifier.fillMaxWidth(),
            contentAlignment = Alignment.Center
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .maxWidth(1080.px)
                    .padding(leftRight = 1.5.cssRem, topBottom = 4.2.cssRem)
                    .gap(2.2.cssRem)
            ) {
                Column(modifier = Modifier.gap(0.5.cssRem).maxWidth(720.px)) {
                    EcosystemEyebrow("CORPORATE ARCHIVE \u00B7 2005\u2013PRESENT")
                    SpanText(
                        text = "Corporate Heritage",
                        modifier = Modifier
                            .fontSize(2.1.cssRem)
                            .fontWeight(FontWeight.Bold)
                            .lineHeight(1.15)
                            .color(EcosystemPalette.textPrimary)
                            .styleModifier { property("letter-spacing", "-0.025em") }
                    )
                    SpanText(
                        text = "From Symbian utilities in Jakarta to an integrated Android consumer ecosystem in Palo Alto, through dissolution and archival preservation.",
                        modifier = Modifier
                            .fontSize(1.02.cssRem)
                            .lineHeight(1.55)
                            .color(EcosystemPalette.textSecondary)
                    )
                }

                SimpleGrid(
                    numColumns = numColumns(base = 1, md = 3),
                    modifier = Modifier.fillMaxWidth().gap(1.cssRem)
                ) {
                    CorporateFactTile("Legal Entity", "Neotica Corporation", "Founded 2005 by Joe Kenzo (Jakarta, Indonesia)")
                    CorporateFactTile("Consumer Era HQ", "Palo Alto, California", "Active consumer division span: 2009\u20132015")
                    CorporateFactTile("2015 Asset Liquidation", "Google, Amazon, Samsung", "Core patents & consumer assets acquired post-dissolution")
                }

                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .backgroundColor(EcosystemPalette.surfaceAlt)
                        .border(1.px, LineStyle.Solid, EcosystemPalette.borderLight)
                        .borderRadius(20.px)
                        .padding(1.5.cssRem)
                        .gap(0.px)
                ) {
                    HeritageTimeline.forEachIndexed { index, entry ->
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(topBottom = 1.05.cssRem)
                                .gap(1.25.cssRem)
                                .flexWrap(FlexWrap.Wrap),
                            verticalAlignment = Alignment.Top
                        ) {
                            Column(modifier = Modifier.width(145.px).gap(0.15.cssRem)) {
                                SpanText(
                                    text = entry.year,
                                    modifier = Modifier
                                        .fontSize(1.02.cssRem)
                                        .fontWeight(FontWeight.Bold)
                                        .color(EcosystemPalette.textPrimary)
                                )
                                SpanText(
                                    text = entry.location,
                                    modifier = Modifier
                                        .fontSize(0.78.cssRem)
                                        .fontWeight(FontWeight.Medium)
                                        .color(EcosystemPalette.textMuted)
                                )
                            }

                            Column(
                                modifier = Modifier
                                    .weight(1f)
                                    .minWidth(240.px)
                                    .gap(0.25.cssRem)
                            ) {
                                SpanText(
                                    text = entry.title,
                                    modifier = Modifier
                                        .fontSize(1.02.cssRem)
                                        .fontWeight(FontWeight.SemiBold)
                                        .color(EcosystemPalette.textPrimary)
                                )
                                SpanText(
                                    text = entry.summary,
                                    modifier = Modifier
                                        .fontSize(0.92.cssRem)
                                        .lineHeight(1.55)
                                        .color(EcosystemPalette.textSecondary)
                                )
                            }
                        }

                        if (index < HeritageTimeline.lastIndex) {
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(1.px)
                                    .backgroundColor(EcosystemPalette.borderLight)
                            )
                        }
                    }
                }

                // Independent B2B entity notice
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .backgroundColor(EcosystemPalette.surfaceSubtle)
                        .border(1.px, LineStyle.Solid, EcosystemPalette.borderLight)
                        .borderRadius(16.px)
                        .padding(1.25.cssRem)
                        .gap(1.cssRem)
                        .flexWrap(FlexWrap.Wrap),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(
                        modifier = Modifier.weight(1f).minWidth(240.px).gap(0.25.cssRem)
                    ) {
                        SpanText(
                            text = "Independent B2B Entity \u2014 Neotica (Indonesia)",
                            modifier = Modifier
                                .fontSize(0.95.cssRem)
                                .fontWeight(FontWeight.SemiBold)
                                .color(EcosystemPalette.textPrimary)
                        )
                        SpanText(
                            text = "The present-day Indonesian B2B entity operates independently and maintains no formal operational ties to the defunct Neotica Corporation consumer division.",
                            modifier = Modifier
                                .fontSize(0.86.cssRem)
                                .lineHeight(1.5)
                                .color(EcosystemPalette.textSecondary)
                        )
                    }

                    Link(
                        path = "https://neotica.id",
                        variant = UndecoratedLinkVariant.then(UncoloredLinkVariant),
                        modifier = Modifier
                            .backgroundColor(EcosystemPalette.surface)
                            .border(1.px, LineStyle.Solid, EcosystemPalette.border)
                            .borderRadius(999.px)
                            .padding(leftRight = 1.1.cssRem, topBottom = 0.5.cssRem)
                            .fontSize(0.85.cssRem)
                            .fontWeight(FontWeight.Medium)
                            .color(EcosystemPalette.accentDark)
                    ) {
                        SpanText("Visit neotica.id \u2197")
                    }
                }
            }
        }
    }
}

@Composable
private fun CorporateFactTile(label: String, value: String, detail: String) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .backgroundColor(EcosystemPalette.surfaceAlt)
            .border(1.px, LineStyle.Solid, EcosystemPalette.borderLight)
            .borderRadius(16.px)
            .padding(1.25.cssRem)
            .gap(0.3.cssRem)
    ) {
        SpanText(
            text = label,
            modifier = Modifier
                .fontSize(0.74.cssRem)
                .fontWeight(FontWeight.SemiBold)
                .color(EcosystemPalette.textMuted)
                .styleModifier {
                    property("letter-spacing", "0.06em")
                    property("text-transform", "uppercase")
                }
        )
        SpanText(
            text = value,
            modifier = Modifier
                .fontSize(1.12.cssRem)
                .fontWeight(FontWeight.Bold)
                .color(EcosystemPalette.textPrimary)
        )
        SpanText(
            text = detail,
            modifier = Modifier
                .fontSize(0.82.cssRem)
                .lineHeight(1.45)
                .color(EcosystemPalette.textSecondary)
        )
    }
}
