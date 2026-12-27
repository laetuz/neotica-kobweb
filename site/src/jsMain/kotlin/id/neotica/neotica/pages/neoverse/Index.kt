package id.neotica.neotica.pages.neoverse

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import com.varabyte.kobweb.compose.css.Cursor
import com.varabyte.kobweb.compose.css.FontWeight
import com.varabyte.kobweb.compose.css.ObjectFit
import com.varabyte.kobweb.compose.css.Overflow
import com.varabyte.kobweb.compose.foundation.layout.Arrangement
import com.varabyte.kobweb.compose.foundation.layout.Box
import com.varabyte.kobweb.compose.foundation.layout.Column
import com.varabyte.kobweb.compose.foundation.layout.Row
import com.varabyte.kobweb.compose.ui.Alignment
import com.varabyte.kobweb.compose.ui.Modifier
import com.varabyte.kobweb.compose.ui.graphics.Color
import com.varabyte.kobweb.compose.ui.modifiers.*
import com.varabyte.kobweb.compose.ui.styleModifier
import com.varabyte.kobweb.core.Page
import com.varabyte.kobweb.silk.components.graphics.Image
import com.varabyte.kobweb.silk.components.layout.SimpleGrid
import com.varabyte.kobweb.silk.components.layout.numColumns
import com.varabyte.kobweb.silk.components.navigation.Link
import com.varabyte.kobweb.silk.components.navigation.UncoloredLinkVariant
import com.varabyte.kobweb.silk.components.navigation.UndecoratedLinkVariant
import com.varabyte.kobweb.silk.components.text.SpanText
import id.neotica.neotica.components.layouts.EcosystemHeaderBar
import id.neotica.neotica.components.layouts.EcosystemPortalFooter
import id.neotica.neotica.components.layouts.EcosystemServiceChip
import id.neotica.neotica.components.layouts.EcosystemTheme
import id.neotica.neotica.components.layouts.injectEcosystemHead
import id.neotica.neotica.components.retro.RetroColor
import id.neotica.neotica.utils.Constants
import kotlinx.browser.document
import org.jetbrains.compose.web.css.DisplayStyle
import org.jetbrains.compose.web.css.FlexWrap
import org.jetbrains.compose.web.css.LineStyle
import org.jetbrains.compose.web.css.px
import org.jetbrains.compose.web.css.vh

private const val NEOVERSE_META_TITLE = "Neoverse \u2014 Instant Messaging by Neotica"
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

/**
 * Neoverse product page at /neoverse.
 * Early-2010s OEM-inspired corporate portal matching /ecosystem (#5D6EE0 / #232850).
 */
@Page(routeOverride = "/neoverse")
@Composable
fun NeoversePage() {
    LaunchedEffect(Unit) {
        document.title = NEOVERSE_META_TITLE
        injectEcosystemHead(
            title = NEOVERSE_META_TITLE,
            description = "Real-time Android messaging connecting modern and legacy devices on one Neoserver network. Download on Google Play or HoloMarket.",
            canonicalUrl = "https://neotica.id/neoverse"
        )
    }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .minHeight(100.vh)
            .backgroundColor(EcosystemTheme.background)
            .color(EcosystemTheme.textPrimary)
            .fontFamily("Trebuchet MS", "Helvetica Neue", "Helvetica", "Arial", "sans-serif"),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        EcosystemHeaderBar()
        NeoverseHeroStage()

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .maxWidth(960.px)
                .weight(1f)
                .padding(top = 24.px, right = 20.px, bottom = 36.px, left = 20.px)
                .gap(24.px)
        ) {
            OverviewSection()
            CapabilitiesSection()
            EditionsSection()
            NeoserverBannerSection()
            SpecificationsSection()
        }

        EcosystemPortalFooter()
    }
}

@Composable
private fun NeoverseHeroStage() {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .styleModifier {
                property("background", "linear-gradient(to bottom, #2B3162 0%, #1E2348 100%)")
                property("border-bottom", "1px solid #394178")
            },
        contentAlignment = Alignment.Center
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .maxWidth(960.px)
                .padding(top = 26.px, bottom = 32.px, left = 20.px, right = 20.px)
                .gap(12.px)
        ) {
            Link(
                path = "/ecosystem",
                text = "\u2190 Neotica Ecosystem",
                variant = UndecoratedLinkVariant.then(UncoloredLinkVariant),
                modifier = Modifier
                    .fontSize(12.px)
                    .fontWeight(FontWeight.Bold)
                    .color(EcosystemTheme.primaryBright)
            )

            Row(
                modifier = Modifier.gap(14.px),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .size(56.px)
                        .backgroundColor(EcosystemTheme.surfaceSubtle)
                        .border(1.px, LineStyle.Solid, EcosystemTheme.border)
                        .borderRadius(10.px)
                        .overflow(Overflow.Hidden)
                        .styleModifier {
                            property("flex-shrink", "0")
                            property("box-shadow", "0 2px 8px rgba(0,0,0,0.32)")
                        },
                    contentAlignment = Alignment.Center
                ) {
                    Image(
                        "/projects/neoverse-logo.png",
                        "Neoverse icon",
                        Modifier
                            .fillMaxSize()
                            .objectFit(ObjectFit.Cover)
                            .display(DisplayStyle.Block)
                    )
                }

                Column(modifier = Modifier.gap(3.px)) {
                    SpanText(
                        text = "Neotica Communications \u00B7 Est. 2010",
                        modifier = Modifier
                            .fontSize(12.px)
                            .fontWeight(FontWeight.Bold)
                            .color(EcosystemTheme.primaryBright)
                    )
                    SpanText(
                        text = "Neoverse",
                        modifier = Modifier
                            .fontSize(24.px)
                            .fontWeight(FontWeight.Bold)
                            .color(RetroColor.babyBlue)
                            .styleModifier { property("letter-spacing", "-0.01em") }
                    )
                }
            }

            SpanText(
                text = "Messaging, without the noise.",
                modifier = Modifier
                    .fontSize(32.px)
                    .fontWeight(FontWeight.Bold)
                    .lineHeight(1.15)
                    .color(EcosystemTheme.textPrimary)
            )

            SpanText(
                text = "A fast, reliable Android chat client built to bridge modern smartphones and legacy hardware on a single real-time network.",
                modifier = Modifier
                    .fontSize(15.px)
                    .lineHeight(1.55)
                    .color(EcosystemTheme.textSecondary)
                    .maxWidth(680.px)
            )

            Row(
                modifier = Modifier
                    .margin(top = 8.px)
                    .gap(12.px)
                    .flexWrap(FlexWrap.Wrap),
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
            .padding(top = 8.px, bottom = 8.px, left = 18.px, right = 18.px)
            .borderRadius(4.px)
            .cursor(Cursor.Pointer)
            .styleModifier {
                if (primary) {
                    property("background", "linear-gradient(to bottom, #7383EE 0%, #5D6EE0 55%, #4A5AC9 100%)")
                    property("border", "1px solid #3D4CB5")
                    property("box-shadow", "inset 0 1px 0 rgba(255,255,255,0.35), 0 1px 3px rgba(0,0,0,0.3)")
                } else {
                    property("background", "linear-gradient(to bottom, #353D73 0%, #262C58 100%)")
                    property("border", "1px solid #4C5699")
                    property("box-shadow", "inset 0 1px 0 rgba(255,255,255,0.12), 0 1px 3px rgba(0,0,0,0.28)")
                }
            }
    ) {
        Column(modifier = Modifier.gap(1.px)) {
            SpanText(
                text = label,
                modifier = Modifier
                    .fontSize(13.px)
                    .fontWeight(FontWeight.Bold)
                    .color(if (primary) Color.rgb(0xFF, 0xFF, 0xFF) else EcosystemTheme.textPrimary)
                    .styleModifier {
                        if (primary) property("text-shadow", "0 -1px 0 rgba(0,0,0,0.32)")
                    }
            )
            SpanText(
                text = sublabel,
                modifier = Modifier
                    .fontSize(11.px)
                    .color(if (primary) Color.rgb(0xE1, 0xE6, 0xFF) else EcosystemTheme.textMuted)
            )
        }
    }
}

@Composable
private fun SectionHeader(title: String, subtitle: String) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(bottom = 8.px)
            .gap(8.px)
            .flexWrap(FlexWrap.Wrap)
            .styleModifier { property("border-bottom", "1px solid #3A427A") },
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        SpanText(
            text = title,
            modifier = Modifier
                .fontSize(20.px)
                .fontWeight(FontWeight.Bold)
                .color(EcosystemTheme.textPrimary)
        )
        SpanText(
            text = subtitle,
            modifier = Modifier.fontSize(12.px).color(EcosystemTheme.textMuted)
        )
    }
}

@Composable
private fun OverviewSection() {
    Column(modifier = Modifier.fillMaxWidth().gap(14.px)) {
        SectionHeader(
            title = "Overview",
            subtitle = "Built for direct conversation."
        )

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .backgroundColor(EcosystemTheme.surface)
                .border(1.px, LineStyle.Solid, EcosystemTheme.border)
                .borderRadius(4.px)
                .padding(16.px)
                .gap(10.px)
                .styleModifier {
                    property("border-top", "3px solid #5D6EE0")
                    property("box-shadow", "0 2px 6px rgba(0,0,0,0.24)")
                }
        ) {
            SpanText(
                text = "Neoverse is Neotica Corporation's dedicated instant messaging platform for Android. Engineered for speed, clarity, and direct conversation, Neoverse strips away algorithmic feeds and bloated add-ons to focus entirely on real-time communication.",
                modifier = Modifier
                    .fontSize(13.px)
                    .lineHeight(1.6)
                    .color(EcosystemTheme.textSecondary)
            )
            SpanText(
                text = "Whether you are messaging from a current-generation Android flagship or a vintage handset from the early 2010s, both clients connect to the exact same conversation network.",
                modifier = Modifier
                    .fontSize(13.px)
                    .lineHeight(1.6)
                    .color(EcosystemTheme.textSecondary)
            )
        }
    }
}

@Composable
private fun CapabilitiesSection() {
    Column(modifier = Modifier.fillMaxWidth().gap(14.px)) {
        SectionHeader(
            title = "Core Capabilities",
            subtitle = "Focused by design."
        )

        SimpleGrid(
            numColumns = numColumns(base = 1, md = 2),
            modifier = Modifier.fillMaxWidth().gap(16.px)
        ) {
            CoreCapabilities.forEach { cap ->
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .backgroundColor(EcosystemTheme.surface)
                        .border(1.px, LineStyle.Solid, EcosystemTheme.border)
                        .borderRadius(4.px)
                        .padding(16.px)
                        .gap(6.px)
                        .styleModifier {
                            property("border-top", "3px solid #5D6EE0")
                            property("box-shadow", "0 2px 6px rgba(0,0,0,0.24)")
                        }
                ) {
                    SpanText(
                        text = cap.title,
                        modifier = Modifier
                            .fontSize(15.px)
                            .fontWeight(FontWeight.Bold)
                            .color(EcosystemTheme.textPrimary)
                    )
                    SpanText(
                        text = cap.description,
                        modifier = Modifier
                            .fontSize(12.px)
                            .lineHeight(1.55)
                            .color(EcosystemTheme.textSecondary)
                    )
                }
            }
        }
    }
}

@Composable
private fun EditionsSection() {
    Column(modifier = Modifier.fillMaxWidth().gap(14.px)) {
        SectionHeader(
            title = "Choose Your Edition",
            subtitle = "Two native Android clients on one shared network"
        )

        SimpleGrid(
            numColumns = numColumns(base = 1, md = 2),
            modifier = Modifier.fillMaxWidth().gap(16.px)
        ) {
            Editions.forEach { edition ->
                EditionCard(edition)
            }
        }
    }
}

@Composable
private fun EditionCard(edition: NeoverseEdition) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .backgroundColor(EcosystemTheme.surface)
            .border(1.px, LineStyle.Solid, EcosystemTheme.border)
            .borderRadius(4.px)
            .padding(16.px)
            .gap(10.px)
            .styleModifier {
                property("border-top", "3px solid #5D6EE0")
                property("box-shadow", "0 2px 6px rgba(0,0,0,0.24)")
            },
        verticalArrangement = Arrangement.SpaceBetween
    ) {
        Column(modifier = Modifier.fillMaxWidth().gap(8.px)) {
            Row(
                modifier = Modifier.fillMaxWidth().gap(8.px).flexWrap(FlexWrap.Wrap),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                SpanText(
                    text = edition.eyebrow,
                    modifier = Modifier
                        .fontSize(11.px)
                        .fontWeight(FontWeight.Bold)
                        .color(EcosystemTheme.primaryBright)
                )
                Box(
                    modifier = Modifier
                        .backgroundColor(EcosystemTheme.surfaceSubtle)
                        .border(1.px, LineStyle.Solid, EcosystemTheme.borderSubtle)
                        .borderRadius(3.px)
                        .padding(top = 2.px, bottom = 2.px, left = 8.px, right = 8.px)
                ) {
                    SpanText(
                        text = edition.distribution,
                        modifier = Modifier
                            .fontSize(11.px)
                            .fontWeight(FontWeight.Bold)
                            .color(EcosystemTheme.textSecondary)
                    )
                }
            }

            SpanText(
                text = edition.label,
                modifier = Modifier
                    .fontSize(18.px)
                    .fontWeight(FontWeight.Bold)
                    .color(EcosystemTheme.textPrimary)
            )

            SpanText(
                text = edition.summary,
                modifier = Modifier
                    .fontSize(13.px)
                    .fontWeight(FontWeight.Bold)
                    .lineHeight(1.45)
                    .color(RetroColor.babyBlue)
            )

            SpanText(
                text = edition.detail,
                modifier = Modifier
                    .fontSize(12.px)
                    .lineHeight(1.55)
                    .color(EcosystemTheme.textSecondary)
            )

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .margin(top = 2.px)
                    .backgroundColor(EcosystemTheme.surfaceSubtle)
                    .border(1.px, LineStyle.Solid, EcosystemTheme.borderSubtle)
                    .borderRadius(3.px)
                    .padding(top = 7.px, bottom = 7.px, left = 10.px, right = 10.px)
                    .gap(8.px)
                    .flexWrap(FlexWrap.Wrap),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                SpanText(
                    text = "Package ID",
                    modifier = Modifier.fontSize(11.px).color(EcosystemTheme.textMuted)
                )
                SpanText(
                    text = edition.packageId,
                    modifier = Modifier
                        .fontFamily("IBM Plex Mono", "monospace")
                        .fontSize(12.px)
                        .fontWeight(FontWeight.Bold)
                        .color(EcosystemTheme.textPrimary)
                )
            }
        }

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .margin(top = 4.px)
                .padding(top = 10.px)
                .styleModifier { property("border-top", "1px solid #31386A") },
            verticalAlignment = Alignment.CenterVertically
        ) {
            Link(
                path = edition.url,
                text = "${edition.ctaLabel} \u00BB",
                variant = UndecoratedLinkVariant.then(UncoloredLinkVariant),
                modifier = Modifier
                    .padding(top = 6.px, bottom = 6.px, left = 14.px, right = 14.px)
                    .borderRadius(3.px)
                    .fontSize(12.px)
                    .fontWeight(FontWeight.Bold)
                    .color(if (edition.primary) Color.rgb(0xFF, 0xFF, 0xFF) else EcosystemTheme.textPrimary)
                    .cursor(Cursor.Pointer)
                    .styleModifier {
                        if (edition.primary) {
                            property("background", "linear-gradient(to bottom, #7383EE 0%, #5D6EE0 55%, #4A5AC9 100%)")
                            property("border", "1px solid #3D4CB5")
                            property("box-shadow", "inset 0 1px 0 rgba(255,255,255,0.32)")
                        } else {
                            property("background", "linear-gradient(to bottom, #353D73 0%, #262C58 100%)")
                            property("border", "1px solid #4C5699")
                            property("box-shadow", "inset 0 1px 0 rgba(255,255,255,0.12)")
                        }
                    }
            )
        }
    }
}

@Composable
private fun NeoserverBannerSection() {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .backgroundColor(EcosystemTheme.surfaceAccent)
            .border(1.px, LineStyle.Solid, EcosystemTheme.primary)
            .borderRadius(4.px)
            .padding(16.px)
            .gap(16.px)
            .flexWrap(FlexWrap.Wrap)
            .styleModifier {
                property("box-shadow", "inset 0 1px 0 rgba(255,255,255,0.08), 0 2px 6px rgba(0,0,0,0.22)")
            },
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(modifier = Modifier.weight(1f).minWidth(260.px).gap(4.px)) {
            SpanText(
                text = "Powered by Neoserver \u2014 One identity across the ecosystem.",
                modifier = Modifier.fontSize(16.px).fontWeight(FontWeight.Bold).color(EcosystemTheme.textPrimary)
            )
            SpanText(
                text = "Neoverse does not require a separate siloed profile. Authentication and identity are handled centrally through Neoserver, Neotica's unified account service. Create an account once and sign directly into Neoverse, HoloMarket, and Orpheum with zero friction.",
                modifier = Modifier.fontSize(12.px).lineHeight(1.5).color(EcosystemTheme.textSecondary)
            )
        }

        Row(modifier = Modifier.gap(10.px).flexWrap(FlexWrap.Wrap)) {
            EcosystemServiceChip("HoloMarket", "/holomarket")
            EcosystemServiceChip("Orpheum", "/orpheum")
            EcosystemServiceChip("Neotica Ecosystem", "/ecosystem")
        }
    }
}

@Composable
private fun SpecificationsSection() {
    Column(modifier = Modifier.fillMaxWidth().gap(14.px)) {
        SectionHeader(
            title = "Technical Specifications",
            subtitle = "Platform & package details"
        )

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .backgroundColor(EcosystemTheme.surface)
                .border(1.px, LineStyle.Solid, EcosystemTheme.border)
                .borderRadius(4.px)
                .padding(top = 4.px, bottom = 4.px, left = 16.px, right = 16.px)
                .styleModifier {
                    property("border-top", "3px solid #5D6EE0")
                    property("box-shadow", "0 2px 6px rgba(0,0,0,0.24)")
                }
        ) {
            SpecRow("Platform", "Android (Modern & Legacy)", divider = true)
            SpecRow("Modern Package", "id.neotica.neoverse (Google Play)", monospace = true, divider = true)
            SpecRow("Legacy Package", "id.neotica.neoverse.legacy (HoloMarket)", monospace = true, divider = true)
            SpecRow("Authentication", "Unified Login via Neoserver", divider = true)
            SpecLinkRow("Source Code", "github.com/neotica/Neoverse", GITHUB_REPO_URL, divider = true)
            SpecLinkRow("Community", "discord.gg/42k7e4HPj", Constants.DISCORD_INVITE_URL, divider = true)
            SpecLinkRow("Terms of Service", "neotica.id/neoverse/terms-of-service", "/neoverse/terms-of-service", divider = true, external = false)
            SpecLinkRow("Privacy Policy", "neotica.id/neoverse/privacy-policy", "/neoverse/privacy-policy", divider = true, external = false)
            SpecRow("Division", "Neotica Communications (Est. 2010)", divider = true)
            SpecRow("Archive Code", "NTC-COMM-10", monospace = true, divider = false)
        }
    }
}

@Composable
private fun SpecRow(label: String, value: String, monospace: Boolean = false, divider: Boolean) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(top = 10.px, bottom = 10.px, left = 0.px, right = 0.px)
            .gap(12.px)
            .flexWrap(FlexWrap.Wrap),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        SpanText(
            text = label,
            modifier = Modifier
                .fontSize(12.px)
                .fontWeight(FontWeight.Bold)
                .color(EcosystemTheme.textPrimary)
        )
        SpanText(
            text = value,
            modifier = Modifier
                .fontSize(12.px)
                .color(EcosystemTheme.textSecondary)
                .then(if (monospace) Modifier.fontFamily("IBM Plex Mono", "monospace") else Modifier)
        )
    }
    if (divider) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(1.px)
                .backgroundColor(EcosystemTheme.borderSubtle)
        )
    }
}

@Composable
private fun SpecLinkRow(
    label: String,
    linkText: String,
    url: String,
    divider: Boolean,
    external: Boolean = true,
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(top = 10.px, bottom = 10.px, left = 0.px, right = 0.px)
            .gap(12.px)
            .flexWrap(FlexWrap.Wrap),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        SpanText(
            text = label,
            modifier = Modifier
                .fontSize(12.px)
                .fontWeight(FontWeight.Bold)
                .color(EcosystemTheme.textPrimary)
        )
        Link(
            path = url,
            text = "$linkText ${if (external) "\u2197" else "\u00BB"}",
            variant = UndecoratedLinkVariant.then(UncoloredLinkVariant),
            modifier = Modifier
                .fontSize(12.px)
                .fontWeight(FontWeight.Bold)
                .color(EcosystemTheme.primaryBright)
        )
    }
    if (divider) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(1.px)
                .backgroundColor(EcosystemTheme.borderSubtle)
        )
    }
}
