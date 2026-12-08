package id.neotica.neotica.pages.ecosystem

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import com.varabyte.kobweb.compose.css.Cursor
import com.varabyte.kobweb.compose.css.FontWeight
import com.varabyte.kobweb.compose.css.ObjectFit
import com.varabyte.kobweb.compose.css.Overflow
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
import com.varabyte.kobweb.silk.components.graphics.Image
import com.varabyte.kobweb.silk.components.layout.SimpleGrid
import com.varabyte.kobweb.silk.components.layout.numColumns
import com.varabyte.kobweb.silk.components.navigation.Link
import com.varabyte.kobweb.silk.components.navigation.UncoloredLinkVariant
import com.varabyte.kobweb.silk.components.navigation.UndecoratedLinkVariant
import com.varabyte.kobweb.silk.components.text.SpanText
import id.neotica.neotica.components.layouts.injectEcosystemHead
import id.neotica.neotica.components.retro.RetroColor
import kotlinx.browser.document
import org.jetbrains.compose.web.css.DisplayStyle
import org.jetbrains.compose.web.css.FlexWrap
import org.jetbrains.compose.web.css.LineStyle
import org.jetbrains.compose.web.css.px
import org.jetbrains.compose.web.css.vh
import org.jetbrains.compose.web.dom.A
import org.jetbrains.compose.web.dom.Div
import org.jetbrains.compose.web.dom.Span
import org.jetbrains.compose.web.dom.Text

private object EcosystemTheme {
    val primary = Color.rgb(0x5D, 0x6E, 0xE0)       // #5D6EE0
    val primaryBright = Color.rgb(0x94, 0xA2, 0xFF) // High-contrast tint for links/labels on #232850
    val background = Color.rgb(0x23, 0x28, 0x50)    // #232850
    val surface = Color.rgb(0x1C, 0x20, 0x42)       // Card surface
    val surfaceSubtle = Color.rgb(0x17, 0x1B, 0x38) // Lore sub-box & footer
    val surfaceAccent = Color.rgb(0x2A, 0x31, 0x63) // Callout banner
    val border = Color.rgb(0x3A, 0x42, 0x7A)
    val borderSubtle = Color.rgb(0x31, 0x38, 0x6A)
    val textPrimary = Color.rgb(0xF0, 0xF4, 0xFF)
    val textSecondary = Color.rgb(0xC6, 0xCE, 0xEA)
    val textMuted = Color.rgb(0x98, 0xA3, 0xCC)
}

/**
 * Neotica Ecosystem consumer portal at /ecosystem.
 * Early-2010s OEM-inspired corporate portal styled with Neotica primary (#5D6EE0)
 * and secondary/background (#232850).
 */
@Page(routeOverride = "/ecosystem")
@Composable
fun EcosystemHubPage() {
    LaunchedEffect(Unit) {
        document.title = EcosystemContent.META_TITLE
        injectEcosystemHead(
            title = EcosystemContent.META_TITLE,
            description = "Explore the Neotica Android ecosystem: HoloMarket, Neoverse, Orpheum, and MiniDroid. Engineered for performance across generations of Android hardware.",
            canonicalUrl = "https://neotica.id/ecosystem"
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
        EcosystemHeroStage()

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .maxWidth(960.px)
                .weight(1f)
                .padding(top = 24.px, right = 20.px, bottom = 36.px, left = 20.px)
                .gap(24.px)
        ) {
            EcosystemProductCards()
            EcosystemNeoserverCallout()
        }

        EcosystemPortalFooter()
    }
}

@Composable
private fun EcosystemHeaderBar() {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .styleModifier {
                property("background", "linear-gradient(to bottom, #2D3366 0%, #232850 100%)")
                property("border-bottom", "2px solid #5D6EE0")
                property("box-shadow", "0 2px 6px rgba(0,0,0,0.28)")
            },
        contentAlignment = Alignment.Center
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .maxWidth(960.px)
                .padding(top = 12.px, bottom = 12.px, left = 20.px, right = 20.px),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Link(
                path = "/ecosystem",
                variant = UndecoratedLinkVariant.then(UncoloredLinkVariant)
            ) {
                Row(modifier = Modifier.gap(8.px), verticalAlignment = Alignment.CenterVertically) {
                    Image(
                        "/neotica-logo.png",
                        "Neotica Logo",
                        Modifier
                            .height(30.px)
                            .display(DisplayStyle.Block)
                    )
                    SpanText(
                        text = "neotica.id",
                        modifier = Modifier
                            .fontSize(24.px)
                            .fontWeight(FontWeight.Bold)
                            .color(RetroColor.babyBlue)
                            .styleModifier {
                                property("letter-spacing", "-0.02em")
                            }
                    )
                    SpanText(
                        text = "Android Consumer Division",
                        modifier = Modifier
                            .fontSize(12.px)
                            .color(EcosystemTheme.textMuted)
                            .padding(left = 8.px)
                            .styleModifier { property("border-left", "1px solid #3D4580") }
                    )
                }
            }
        }
    }
}

@Composable
private fun EcosystemHeroStage() {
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
                .padding(top = 34.px, bottom = 34.px, left = 20.px, right = 20.px)
                .gap(10.px)
        ) {
            SpanText(
                text = "Neotica Corporation \u00B7 Palo Alto, California (2009\u20132015)",
                modifier = Modifier.fontSize(12.px).fontWeight(FontWeight.Bold).color(EcosystemTheme.primaryBright)
            )

            SpanText(
                text = EcosystemContent.HERO_HEADLINE,
                modifier = Modifier
                    .fontSize(34.px)
                    .fontWeight(FontWeight.Bold)
                    .lineHeight(1.15)
                    .color(EcosystemTheme.textPrimary)
            )

            SpanText(
                text = EcosystemContent.HERO_SUBHEADLINE,
                modifier = Modifier
                    .fontSize(15.px)
                    .lineHeight(1.55)
                    .color(EcosystemTheme.textSecondary)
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
                            property("background", "linear-gradient(to bottom, #7383EE 0%, #5D6EE0 55%, #4A5AC9 100%)")
                            property("border", "1px solid #3D4CB5")
                            property("box-shadow", "inset 0 1px 0 rgba(255,255,255,0.35), 0 1px 3px rgba(0,0,0,0.3)")
                            property("text-shadow", "0 -1px 0 rgba(0,0,0,0.32)")
                        }
                        .toAttrs()
                ) { Text("Explore Products") }
            }
        }
    }
}

@Composable
private fun ProductIcon(name: String, iconUrl: String?) {
    if (iconUrl != null) {
        Box(
            modifier = Modifier
                .size(44.px)
                .backgroundColor(EcosystemTheme.surfaceSubtle)
                .border(1.px, LineStyle.Solid, EcosystemTheme.border)
                .borderRadius(8.px)
                .overflow(Overflow.Hidden)
                .styleModifier { property("flex-shrink", "0") },
            contentAlignment = Alignment.Center
        ) {
            Image(
                iconUrl,
                "$name icon",
                Modifier
                    .fillMaxSize()
                    .objectFit(ObjectFit.Cover)
                    .display(DisplayStyle.Block)
            )
        }
    } else {
        Box(
            modifier = Modifier
                .size(44.px)
                .backgroundColor(EcosystemTheme.surfaceAccent)
                .border(1.px, LineStyle.Dashed, EcosystemTheme.primary)
                .borderRadius(8.px)
                .styleModifier { property("flex-shrink", "0") },
            contentAlignment = Alignment.Center
        ) {
            SpanText(
                text = "MD",
                modifier = Modifier
                    .fontSize(14.px)
                    .fontWeight(FontWeight.Bold)
                    .color(EcosystemTheme.primaryBright)
            )
        }
    }
}

@Composable
private fun EcosystemProductCards() {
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
                    .styleModifier { property("border-bottom", "1px solid #3A427A") },
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                SpanText(
                    text = "Software & Services",
                    modifier = Modifier
                        .fontSize(20.px)
                        .fontWeight(FontWeight.Bold)
                        .color(EcosystemTheme.textPrimary)
                )
                SpanText(
                    text = "Designed for modern & classic Android hardware",
                    modifier = Modifier.fontSize(12.px).color(EcosystemTheme.textMuted)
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
                            .backgroundColor(EcosystemTheme.surface)
                            .border(1.px, LineStyle.Solid, EcosystemTheme.border)
                            .borderRadius(4.px)
                            .padding(16.px)
                            .gap(8.px)
                            .styleModifier {
                                property("border-top", "3px solid #5D6EE0")
                                property("box-shadow", "0 2px 6px rgba(0,0,0,0.24)")
                            },
                        verticalArrangement = Arrangement.SpaceBetween
                    ) {
                        Column(modifier = Modifier.fillMaxWidth().gap(7.px)) {
                            Row(
                                modifier = Modifier.fillMaxWidth().gap(12.px),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                ProductIcon(name = product.name, iconUrl = product.iconUrl)

                                Column(modifier = Modifier.weight(1f).gap(2.px)) {
                                    SpanText(
                                        text = product.name,
                                        modifier = Modifier
                                            .fontSize(18.px)
                                            .fontWeight(FontWeight.Bold)
                                            .color(EcosystemTheme.textPrimary)
                                    )
                                    SpanText(
                                        text = product.category + if (product.unifiedLogin) " \u00B7 Neoserver" else "",
                                        modifier = Modifier
                                            .fontSize(11.px)
                                            .fontWeight(FontWeight.Bold)
                                            .color(EcosystemTheme.primaryBright)
                                    )
                                }
                            }

                            SpanText(
                                text = product.tagline,
                                modifier = Modifier
                                    .fontSize(13.px)
                                    .fontWeight(FontWeight.Bold)
                                    .color(RetroColor.babyBlue)
                            )

                            SpanText(
                                text = product.cardSummary,
                                modifier = Modifier
                                    .fontSize(12.px)
                                    .lineHeight(1.55)
                                    .color(EcosystemTheme.textSecondary)
                            )

                            SpanText(
                                text = "Platforms: ${product.platforms.joinToString(" \u00B7 ")}",
                                modifier = Modifier.fontSize(11.px).color(EcosystemTheme.textMuted)
                            )

                            // Strictly respect lore: null on MiniDroid
                            product.lore?.let { lore ->
                                Column(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .margin(top = 4.px)
                                        .backgroundColor(EcosystemTheme.surfaceSubtle)
                                        .border(1.px, LineStyle.Solid, EcosystemTheme.borderSubtle)
                                        .borderRadius(3.px)
                                        .padding(8.px)
                                        .gap(2.px)
                                ) {
                                    SpanText(
                                        text = "${lore.division} (${lore.introduced}) \u00B7 ${lore.archiveCode} \u00B7 Rival: ${lore.historicalRival}",
                                        modifier = Modifier.fontSize(11.px).fontWeight(FontWeight.Bold).color(EcosystemTheme.textPrimary)
                                    )
                                    SpanText(
                                        text = lore.note,
                                        modifier = Modifier.fontSize(11.px).lineHeight(1.45).color(EcosystemTheme.textMuted)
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
                                .styleModifier { property("border-top", "1px solid #31386A") },
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Link(
                                path = product.route,
                                text = "${product.ctaLabel} \u00BB",
                                variant = UndecoratedLinkVariant.then(UncoloredLinkVariant),
                                modifier = Modifier
                                    .fontSize(12.px)
                                    .fontWeight(FontWeight.Bold)
                                    .color(EcosystemTheme.primaryBright)
                            )
                            product.secondaryLinks.forEach { link ->
                                Link(
                                    path = link.url,
                                    text = link.label,
                                    variant = UndecoratedLinkVariant.then(UncoloredLinkVariant),
                                    modifier = Modifier.fontSize(12.px).color(EcosystemTheme.textMuted)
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
private fun EcosystemNeoserverCallout() {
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
                text = EcosystemContent.NEOSERVER_HEADLINE,
                modifier = Modifier.fontSize(16.px).fontWeight(FontWeight.Bold).color(EcosystemTheme.textPrimary)
            )
            SpanText(
                text = EcosystemContent.NEOSERVER_DESC,
                modifier = Modifier.fontSize(12.px).lineHeight(1.5).color(EcosystemTheme.textSecondary)
            )
        }

        Row(modifier = Modifier.gap(10.px).flexWrap(FlexWrap.Wrap)) {
            EcosystemServiceChip("HoloMarket", "/holomarket")
            EcosystemServiceChip("Orpheum", "/orpheum")
            EcosystemServiceChip("Neoverse", "/neoverse")
        }
    }
}

@Composable
private fun EcosystemServiceChip(label: String, path: String) {
    Link(
        path = path,
        text = "$label \u00BB",
        variant = UndecoratedLinkVariant.then(UncoloredLinkVariant),
        modifier = Modifier
            .padding(top = 5.px, bottom = 5.px, left = 12.px, right = 12.px)
            .borderRadius(3.px)
            .fontSize(12.px)
            .fontWeight(FontWeight.Bold)
            .color(EcosystemTheme.textPrimary)
            .styleModifier {
                property("background", "linear-gradient(to bottom, #6D7DE8 0%, #5D6EE0 100%)")
                property("border", "1px solid #4757C8")
                property("box-shadow", "inset 0 1px 0 rgba(255,255,255,0.28)")
            }
    )
}

@Composable
private fun EcosystemPortalFooter() {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .backgroundColor(EcosystemTheme.surfaceSubtle)
            .styleModifier { property("border-top", "2px solid #5D6EE0") },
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
                modifier = Modifier.fontSize(11.px).lineHeight(1.45).color(EcosystemTheme.textMuted)
            )
            Span(
                attrs = Modifier
                    .fontSize(11.px)
                    .lineHeight(1.45)
                    .color(EcosystemTheme.textSecondary)
                    .toAttrs()
            ) {
                Text(EcosystemContent.FOOTER_NOTICE_PREFIX)
                Link(
                    text = "neotica.id",
                    path = "https://neotica.id",
                    variant = UndecoratedLinkVariant.then(UncoloredLinkVariant),
                    modifier = Modifier.color(EcosystemTheme.primaryBright)
                )
                Text(".")
            }
        }
    }
}
