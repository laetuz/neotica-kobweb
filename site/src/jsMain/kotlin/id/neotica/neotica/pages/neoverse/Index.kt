package id.neotica.neotica.pages.neoverse

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import com.varabyte.kobweb.compose.css.Cursor
import com.varabyte.kobweb.compose.css.FontWeight
import com.varabyte.kobweb.compose.css.TextAlign
import com.varabyte.kobweb.compose.foundation.layout.Arrangement
import com.varabyte.kobweb.compose.foundation.layout.Box
import com.varabyte.kobweb.compose.foundation.layout.Column
import com.varabyte.kobweb.compose.foundation.layout.Row
import com.varabyte.kobweb.compose.ui.Alignment
import com.varabyte.kobweb.compose.ui.Modifier
import com.varabyte.kobweb.compose.ui.modifiers.*
import com.varabyte.kobweb.compose.ui.styleModifier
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

private const val GOOGLE_PLAY_URL = "https://play.google.com/store/apps/details?id=id.neotica.neoverse"
private const val HOLOMARKET_LEGACY_URL = "https://neotica.id/holomarket/app/id.neotica.neoverse.legacy"
private const val GITHUB_REPO_URL = "https://github.com/neotica/Neoverse"

private data class Capability(
    val title: String,
    val description: String,
)

private data class NeoverseEdition(
    val eyebrow: String,
    val label: String,
    val packageId: String,
    val distribution: String,
    val ctaLabel: String,
    val url: String,
    val summary: String,
    val detail: String,
    val primary: Boolean,
)

private val CoreCapabilities = listOf(
    Capability(
        title = "Real-Time Messaging",
        description = "Instant, low-latency text delivery designed for everyday one-to-one communication without unnecessary overhead."
    ),
    Capability(
        title = "Cross-Generation Compatibility",
        description = "Modern Android users on Google Play and Legacy Android users on HoloMarket message each other seamlessly on the same network."
    ),
    Capability(
        title = "Unified Neoserver Identity",
        description = "Sign in once with your Neoserver credentials\u2014the same account that powers HoloMarket and Orpheum."
    ),
    Capability(
        title = "Built Exclusively for Android",
        description = "Engineered from the ground up around Android's architecture, prioritizing stability and responsiveness across hardware generations."
    ),
)

private val Editions = listOf(
    NeoverseEdition(
        eyebrow = "Modern Android",
        label = "Neoverse for Modern Android",
        packageId = "id.neotica.neoverse",
        distribution = "Google Play",
        ctaLabel = "Get it on Google Play",
        url = GOOGLE_PLAY_URL,
        summary = "Built for contemporary Android devices with a clean, responsive interface and real-time delivery.",
        detail = "For daily-driver Android smartphones. Distributed directly through Google Play for automatic updates and modern system integration.",
        primary = true
    ),
    NeoverseEdition(
        eyebrow = "Legacy Android",
        label = "Neoverse Legacy",
        packageId = "id.neotica.neoverse.legacy",
        distribution = "HoloMarket",
        ctaLabel = "Download on HoloMarket",
        url = HOLOMARKET_LEGACY_URL,
        summary = "Purpose-built for classic Android handsets, communicating seamlessly with modern Neoverse users over the same backend.",
        detail = "For vintage and early-era Android devices. Distributed exclusively through HoloMarket so classic hardware stays connected to the live Neoverse network.",
        primary = false
    ),
)

@InitRoute
fun initNeoversePage(ctx: InitRouteContext) {
    ctx.data.add(EcosystemLayoutData("Neoverse \u2014 Instant Messaging by Neotica", "/neoverse"))
}

@Page(routeOverride = "/neoverse")
@Layout(".components.layouts.EcosystemLayout")
@Composable
fun NeoversePage() {
    LaunchedEffect(Unit) {
        injectEcosystemHead(
            title = "Neoverse \u2014 Instant Messaging by Neotica",
            description = "Real-time Android messaging connecting modern and legacy devices on one Neoserver network. Download on Google Play or HoloMarket.",
            canonicalUrl = "https://neotica.id/neoverse"
        )
    }

    Column(
        modifier = Modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        NeoverseHeroSection()
        OverviewSection()
        CapabilitiesSection()
        EditionsSection()
        NeoserverBannerSection()
        HeritageSection()
        SpecificationsSection()
    }
}

@Composable
private fun NeoverseHeroSection() {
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
                .padding(leftRight = 1.5.cssRem, topBottom = 4.cssRem)
                .gap(1.15.cssRem),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Link(
                path = "/ecosystem",
                variant = UndecoratedLinkVariant.then(UncoloredLinkVariant),
                modifier = Modifier
                    .fontSize(0.84.cssRem)
                    .fontWeight(FontWeight.Medium)
                    .color(EcosystemPalette.accentDark)
                    .margin(bottom = 0.25.cssRem)
            ) {
                SpanText("\u2190  Neotica Ecosystem")
            }

            EcosystemEyebrow("NEOTICA COMMUNICATIONS \u00B7 EST. 2010", centered = true)

            SpanText(
                text = "Neoverse",
                modifier = Modifier
                    .fontSize(1.25.cssRem)
                    .fontWeight(FontWeight.SemiBold)
                    .color(EcosystemPalette.textSecondary)
                    .textAlign(TextAlign.Center)
            )

            SpanText(
                text = "Messaging, without the noise.",
                modifier = Modifier
                    .fontSize(3.0.cssRem)
                    .fontWeight(FontWeight.Bold)
                    .lineHeight(1.08)
                    .color(EcosystemPalette.textPrimary)
                    .textAlign(TextAlign.Center)
                    .styleModifier { property("letter-spacing", "-0.03em") }
            )

            SpanText(
                text = "A fast, reliable Android chat client built to bridge modern smartphones and legacy hardware on a single real-time network.",
                modifier = Modifier
                    .fontSize(1.18.cssRem)
                    .lineHeight(1.55)
                    .color(EcosystemPalette.textSecondary)
                    .textAlign(TextAlign.Center)
                    .maxWidth(660.px)
            )

            Row(
                modifier = Modifier
                    .margin(top = 0.85.cssRem)
                    .gap(0.9.cssRem)
                    .flexWrap(FlexWrap.Wrap),
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically
            ) {
                HeroActionButton(
                    label = "Get it on Google Play",
                    sublabel = "Modern Android",
                    url = GOOGLE_PLAY_URL,
                    primary = true
                )
                HeroActionButton(
                    label = "Download on HoloMarket",
                    sublabel = "Legacy Android",
                    url = HOLOMARKET_LEGACY_URL,
                    primary = false
                )
            }
        }
    }
}

@Composable
private fun HeroActionButton(label: String, sublabel: String, url: String, primary: Boolean) {
    Link(
        path = url,
        variant = UndecoratedLinkVariant.then(UncoloredLinkVariant),
        modifier = Modifier
            .backgroundColor(if (primary) EcosystemPalette.accent else EcosystemPalette.surface)
            .border(
                1.px,
                LineStyle.Solid,
                if (primary) EcosystemPalette.accent else EcosystemPalette.border
            )
            .borderRadius(999.px)
            .padding(leftRight = 1.45.cssRem, topBottom = 0.65.cssRem)
            .cursor(Cursor.Pointer)
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.gap(0.05.cssRem)) {
            SpanText(
                text = label,
                modifier = Modifier
                    .fontSize(0.92.cssRem)
                    .fontWeight(FontWeight.SemiBold)
                    .color(if (primary) EcosystemPalette.surface else EcosystemPalette.textPrimary)
            )
            SpanText(
                text = sublabel,
                modifier = Modifier
                    .fontSize(0.72.cssRem)
                    .color(if (primary) EcosystemPalette.accentTint else EcosystemPalette.textMuted)
            )
        }
    }
}

@Composable
private fun OverviewSection() {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .backgroundColor(EcosystemPalette.surface),
        contentAlignment = Alignment.Center
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .maxWidth(820.px)
                .padding(top = 3.8.cssRem, right = 1.5.cssRem, bottom = 2.cssRem, left = 1.5.cssRem)
                .gap(1.cssRem)
        ) {
            EcosystemEyebrow("OVERVIEW")
            SpanText(
                text = "Built for direct conversation.",
                modifier = Modifier
                    .fontSize(2.0.cssRem)
                    .fontWeight(FontWeight.Bold)
                    .lineHeight(1.15)
                    .color(EcosystemPalette.textPrimary)
                    .styleModifier { property("letter-spacing", "-0.025em") }
            )
            SpanText(
                text = "Neoverse is Neotica Corporation's dedicated instant messaging platform for Android. Engineered for speed, clarity, and direct conversation, Neoverse strips away algorithmic feeds and bloated add-ons to focus entirely on real-time communication.",
                modifier = Modifier
                    .fontSize(1.04.cssRem)
                    .lineHeight(1.65)
                    .color(EcosystemPalette.textSecondary)
            )
            SpanText(
                text = "Whether you are messaging from a current-generation Android flagship or a vintage handset from the early 2010s, both clients connect to the exact same conversation network.",
                modifier = Modifier
                    .fontSize(1.04.cssRem)
                    .lineHeight(1.65)
                    .color(EcosystemPalette.textSecondary)
            )
        }
    }
}

@Composable
private fun CapabilitiesSection() {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .backgroundColor(EcosystemPalette.surface),
        contentAlignment = Alignment.Center
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .maxWidth(1080.px)
                .padding(leftRight = 1.5.cssRem, topBottom = 2.5.cssRem)
                .gap(1.6.cssRem)
        ) {
            Column(modifier = Modifier.gap(0.4.cssRem)) {
                EcosystemEyebrow("CORE CAPABILITIES")
                SpanText(
                    text = "Focused by design.",
                    modifier = Modifier
                        .fontSize(1.9.cssRem)
                        .fontWeight(FontWeight.Bold)
                        .color(EcosystemPalette.textPrimary)
                        .styleModifier { property("letter-spacing", "-0.02em") }
                )
            }

            SimpleGrid(
                numColumns = numColumns(base = 1, md = 2),
                modifier = Modifier.fillMaxWidth().gap(1.2.cssRem)
            ) {
                CoreCapabilities.forEach { cap ->
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .backgroundColor(EcosystemPalette.surfaceAlt)
                            .border(1.px, LineStyle.Solid, EcosystemPalette.borderLight)
                            .borderRadius(18.px)
                            .padding(1.5.cssRem)
                            .gap(0.5.cssRem)
                    ) {
                        SpanText(
                            text = cap.title,
                            modifier = Modifier
                                .fontSize(1.1.cssRem)
                                .fontWeight(FontWeight.SemiBold)
                                .color(EcosystemPalette.textPrimary)
                        )
                        SpanText(
                            text = cap.description,
                            modifier = Modifier
                                .fontSize(0.93.cssRem)
                                .lineHeight(1.6)
                                .color(EcosystemPalette.textSecondary)
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun EditionsSection() {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .backgroundColor(EcosystemPalette.surfaceSubtle)
            .styleModifier {
                property("border-top", "1px solid #E8E8ED")
                property("border-bottom", "1px solid #E8E8ED")
            },
        contentAlignment = Alignment.Center
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .maxWidth(1080.px)
                .padding(leftRight = 1.5.cssRem, topBottom = 3.8.cssRem)
                .gap(1.8.cssRem)
        ) {
            Column(modifier = Modifier.gap(0.45.cssRem)) {
                EcosystemEyebrow("DISTRIBUTION CHANNELS")
                SpanText(
                    text = "Choose Your Edition",
                    modifier = Modifier
                        .fontSize(2.0.cssRem)
                        .fontWeight(FontWeight.Bold)
                        .color(EcosystemPalette.textPrimary)
                        .styleModifier { property("letter-spacing", "-0.025em") }
                )
                SpanText(
                    text = "Two native Android clients tailored to their hardware era—interoperating on one shared network.",
                    modifier = Modifier
                        .fontSize(1.0.cssRem)
                        .lineHeight(1.55)
                        .color(EcosystemPalette.textSecondary)
                )
            }

            SimpleGrid(
                numColumns = numColumns(base = 1, md = 2),
                modifier = Modifier.fillMaxWidth().gap(1.4.cssRem)
            ) {
                Editions.forEach { edition ->
                    EditionCard(edition)
                }
            }
        }
    }
}

@Composable
private fun EditionCard(edition: NeoverseEdition) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .backgroundColor(EcosystemPalette.surface)
            .border(1.px, LineStyle.Solid, EcosystemPalette.borderLight)
            .borderRadius(20.px)
            .padding(1.75.cssRem)
            .gap(1.1.cssRem),
        verticalArrangement = Arrangement.SpaceBetween
    ) {
        Column(modifier = Modifier.fillMaxWidth().gap(0.75.cssRem)) {
            Row(
                modifier = Modifier.fillMaxWidth().gap(0.5.cssRem).flexWrap(FlexWrap.Wrap),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                SpanText(
                    text = edition.eyebrow,
                    modifier = Modifier
                        .fontSize(0.74.cssRem)
                        .fontWeight(FontWeight.SemiBold)
                        .color(EcosystemPalette.accent)
                        .styleModifier {
                            property("letter-spacing", "0.07em")
                            property("text-transform", "uppercase")
                        }
                )
                Box(
                    modifier = Modifier
                        .backgroundColor(EcosystemPalette.surfaceAlt)
                        .border(1.px, LineStyle.Solid, EcosystemPalette.borderLight)
                        .borderRadius(999.px)
                        .padding(leftRight = 0.65.cssRem, topBottom = 0.16.cssRem)
                ) {
                    SpanText(
                        text = edition.distribution,
                        modifier = Modifier
                            .fontSize(0.74.cssRem)
                            .fontWeight(FontWeight.Medium)
                            .color(EcosystemPalette.textSecondary)
                    )
                }
            }

            SpanText(
                text = edition.label,
                modifier = Modifier
                    .fontSize(1.45.cssRem)
                    .fontWeight(FontWeight.Bold)
                    .color(EcosystemPalette.textPrimary)
                    .styleModifier { property("letter-spacing", "-0.02em") }
            )

            SpanText(
                text = edition.summary,
                modifier = Modifier
                    .fontSize(0.95.cssRem)
                    .fontWeight(FontWeight.Medium)
                    .lineHeight(1.55)
                    .color(EcosystemPalette.textPrimary)
            )

            SpanText(
                text = edition.detail,
                modifier = Modifier
                    .fontSize(0.9.cssRem)
                    .lineHeight(1.55)
                    .color(EcosystemPalette.textSecondary)
            )

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .backgroundColor(EcosystemPalette.surfaceAlt)
                    .border(1.px, LineStyle.Solid, EcosystemPalette.borderLight)
                    .borderRadius(10.px)
                    .padding(leftRight = 0.85.cssRem, topBottom = 0.55.cssRem)
                    .gap(0.5.cssRem)
                    .flexWrap(FlexWrap.Wrap),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                SpanText(
                    text = "Package ID",
                    modifier = Modifier.fontSize(0.78.cssRem).color(EcosystemPalette.textMuted)
                )
                SpanText(
                    text = edition.packageId,
                    modifier = Modifier
                        .fontFamily("IBM Plex Mono", "monospace")
                        .fontSize(0.82.cssRem)
                        .fontWeight(FontWeight.Medium)
                        .color(EcosystemPalette.textPrimary)
                )
            }
        }

        Box(modifier = Modifier.margin(top = 0.35.cssRem)) {
            Link(
                path = edition.url,
                variant = UndecoratedLinkVariant.then(UncoloredLinkVariant),
                modifier = Modifier
                    .backgroundColor(if (edition.primary) EcosystemPalette.accent else EcosystemPalette.textPrimary)
                    .color(EcosystemPalette.surface)
                    .padding(leftRight = 1.25.cssRem, topBottom = 0.6.cssRem)
                    .borderRadius(999.px)
                    .fontSize(0.9.cssRem)
                    .fontWeight(FontWeight.Medium)
                    .cursor(Cursor.Pointer)
            ) {
                SpanText("${edition.ctaLabel} \u203A")
            }
        }
    }
}

@Composable
private fun NeoserverBannerSection() {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .backgroundColor(EcosystemPalette.darkSurface),
        contentAlignment = Alignment.Center
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .maxWidth(860.px)
                .padding(leftRight = 1.5.cssRem, topBottom = 3.8.cssRem)
                .gap(1.cssRem),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            EcosystemEyebrow("POWERED BY NEOSERVER", dark = true, centered = true)

            SpanText(
                text = "One identity across the ecosystem.",
                modifier = Modifier
                    .fontSize(2.1.cssRem)
                    .fontWeight(FontWeight.Bold)
                    .lineHeight(1.15)
                    .color(EcosystemPalette.darkText)
                    .textAlign(TextAlign.Center)
                    .styleModifier { property("letter-spacing", "-0.025em") }
            )

            SpanText(
                text = "Neoverse does not require a separate siloed profile. Authentication and identity are handled centrally through Neoserver, Neotica's unified account service. Create an account once and sign directly into Neoverse, HoloMarket, and Orpheum with zero friction.",
                modifier = Modifier
                    .fontSize(1.02.cssRem)
                    .lineHeight(1.6)
                    .color(EcosystemPalette.darkMuted)
                    .textAlign(TextAlign.Center)
                    .maxWidth(680.px)
            )

            Row(
                modifier = Modifier.margin(top = 0.6.cssRem).gap(0.75.cssRem).flexWrap(FlexWrap.Wrap),
                horizontalArrangement = Arrangement.Center
            ) {
                DarkCrossLink("HoloMarket", "/holomarket")
                DarkCrossLink("Orpheum", "/orpheum")
                DarkCrossLink("Neotica Ecosystem", "/ecosystem")
            }
        }
    }
}

@Composable
private fun DarkCrossLink(label: String, path: String) {
    Link(
        path = path,
        variant = UndecoratedLinkVariant.then(UncoloredLinkVariant),
        modifier = Modifier
            .backgroundColor(EcosystemPalette.darkSurfaceAlt)
            .border(1.px, LineStyle.Solid, EcosystemPalette.darkBorder)
            .borderRadius(999.px)
            .padding(leftRight = 1.05.cssRem, topBottom = 0.45.cssRem)
            .cursor(Cursor.Pointer)
    ) {
        SpanText(
            text = "$label \u203A",
            modifier = Modifier
                .fontSize(0.86.cssRem)
                .fontWeight(FontWeight.Medium)
                .color(EcosystemPalette.darkText)
        )
    }
}

@Composable
private fun HeritageSection() {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .backgroundColor(EcosystemPalette.surface),
        contentAlignment = Alignment.Center
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .maxWidth(860.px)
                .padding(top = 3.8.cssRem, right = 1.5.cssRem, bottom = 2.cssRem, left = 1.5.cssRem)
                .gap(1.1.cssRem)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth().gap(0.75.cssRem).flexWrap(FlexWrap.Wrap),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                EcosystemEyebrow("CORPORATE HERITAGE")
                SpanText(
                    text = "ARCHIVE CODE: NTC-COMM-10",
                    modifier = Modifier
                        .fontFamily("IBM Plex Mono", "monospace")
                        .fontSize(0.76.cssRem)
                        .color(EcosystemPalette.textMuted)
                )
            }

            SpanText(
                text = "Neotica Communications (2010\u20132015)",
                modifier = Modifier
                    .fontSize(1.9.cssRem)
                    .fontWeight(FontWeight.Bold)
                    .color(EcosystemPalette.textPrimary)
                    .styleModifier { property("letter-spacing", "-0.02em") }
            )

            Row(
                modifier = Modifier.fillMaxWidth().gap(0.5.cssRem).flexWrap(FlexWrap.Wrap)
            ) {
                HeritageMetaPill("Division: Neotica Communications")
                HeritageMetaPill("Introduced: 2010")
                HeritageMetaPill("HQ: Palo Alto, California")
                HeritageMetaPill("Historical Rival: BBM & WhatsApp")
                HeritageMetaPill("Dissolution: 2015")
            }

            SpanText(
                text = "Introduced in 2010 from Neotica Corporation's Palo Alto headquarters, Neoverse was developed by the Neotica Communications division to challenge BBM and WhatsApp during the formative years of mobile instant messaging.",
                modifier = Modifier
                    .fontSize(0.98.cssRem)
                    .lineHeight(1.65)
                    .color(EcosystemPalette.textSecondary)
            )

            SpanText(
                text = "Designed as the communication backbone of Neotica's vertically integrated consumer ecosystem, Neoverse prioritized dependable delivery and lean hardware footprints over social media gimmicks. Following Neotica Corporation's 2015 dissolution, the platform survives in both its modern and legacy Android forms\u2014preserving direct, distraction-free messaging across generations of devices.",
                modifier = Modifier
                    .fontSize(0.98.cssRem)
                    .lineHeight(1.65)
                    .color(EcosystemPalette.textSecondary)
            )
        }
    }
}

@Composable
private fun HeritageMetaPill(text: String) {
    Box(
        modifier = Modifier
            .backgroundColor(EcosystemPalette.surfaceAlt)
            .border(1.px, LineStyle.Solid, EcosystemPalette.borderLight)
            .borderRadius(999.px)
            .padding(leftRight = 0.75.cssRem, topBottom = 0.25.cssRem)
    ) {
        SpanText(
            text = text,
            modifier = Modifier
                .fontSize(0.76.cssRem)
                .fontWeight(FontWeight.Medium)
                .color(EcosystemPalette.textSecondary)
        )
    }
}

@Composable
private fun SpecificationsSection() {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .backgroundColor(EcosystemPalette.surface),
        contentAlignment = Alignment.Center
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .maxWidth(860.px)
                .padding(top = 1.5.cssRem, right = 1.5.cssRem, bottom = 4.5.cssRem, left = 1.5.cssRem)
                .gap(1.25.cssRem)
        ) {
            EcosystemEyebrow("TECHNICAL SPECIFICATIONS")
            SpanText(
                text = "Specifications",
                modifier = Modifier
                    .fontSize(1.85.cssRem)
                    .fontWeight(FontWeight.Bold)
                    .color(EcosystemPalette.textPrimary)
                    .styleModifier { property("letter-spacing", "-0.02em") }
            )

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .backgroundColor(EcosystemPalette.surfaceAlt)
                    .border(1.px, LineStyle.Solid, EcosystemPalette.borderLight)
                    .borderRadius(18.px)
                    .padding(leftRight = 1.4.cssRem, topBottom = 0.4.cssRem)
            ) {
                SpecRow("Platform", "Android (Modern & Legacy)", divider = true)
                SpecRow("Modern Package", "id.neotica.neoverse (Google Play)", monospace = true, divider = true)
                SpecRow("Legacy Package", "id.neotica.neoverse.legacy (HoloMarket)", monospace = true, divider = true)
                SpecRow("Authentication", "Unified Login via Neoserver", divider = true)
                SpecLinkRow("Source Code", "github.com/neotica/Neoverse", GITHUB_REPO_URL, divider = true)
                SpecRow("Division", "Neotica Communications (Est. 2010)", divider = true)
                SpecRow("Archive Code", "NTC-COMM-10", monospace = true, divider = false)
            }
        }
    }
}

@Composable
private fun SpecRow(label: String, value: String, monospace: Boolean = false, divider: Boolean) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(topBottom = 0.85.cssRem)
            .gap(1.cssRem)
            .flexWrap(FlexWrap.Wrap),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        SpanText(
            text = label,
            modifier = Modifier
                .fontSize(0.88.cssRem)
                .fontWeight(FontWeight.SemiBold)
                .color(EcosystemPalette.textPrimary)
        )
        SpanText(
            text = value,
            modifier = Modifier
                .fontSize(0.88.cssRem)
                .color(EcosystemPalette.textSecondary)
                .then(if (monospace) Modifier.fontFamily("IBM Plex Mono", "monospace") else Modifier)
        )
    }
    if (divider) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(1.px)
                .backgroundColor(EcosystemPalette.borderLight)
        )
    }
}

@Composable
private fun SpecLinkRow(label: String, linkText: String, url: String, divider: Boolean) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(topBottom = 0.85.cssRem)
            .gap(1.cssRem)
            .flexWrap(FlexWrap.Wrap),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        SpanText(
            text = label,
            modifier = Modifier
                .fontSize(0.88.cssRem)
                .fontWeight(FontWeight.SemiBold)
                .color(EcosystemPalette.textPrimary)
        )
        Link(
            path = url,
            text = "$linkText \u2197",
            variant = UndecoratedLinkVariant.then(UncoloredLinkVariant),
            modifier = Modifier
                .fontSize(0.88.cssRem)
                .fontWeight(FontWeight.Medium)
                .color(EcosystemPalette.accentDark)
        )
    }
    if (divider) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(1.px)
                .backgroundColor(EcosystemPalette.borderLight)
        )
    }
}
