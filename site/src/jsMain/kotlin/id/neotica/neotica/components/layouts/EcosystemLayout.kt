package id.neotica.neotica.components.layouts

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
import com.varabyte.kobweb.core.PageContext
import com.varabyte.kobweb.core.data.getValue
import com.varabyte.kobweb.core.layout.Layout
import com.varabyte.kobweb.silk.components.navigation.Link
import com.varabyte.kobweb.silk.components.navigation.UncoloredLinkVariant
import com.varabyte.kobweb.silk.components.navigation.UndecoratedLinkVariant
import com.varabyte.kobweb.silk.components.text.SpanText
import kotlinx.browser.document
import kotlinx.browser.window
import org.jetbrains.compose.web.css.FlexWrap
import org.jetbrains.compose.web.css.LineStyle
import org.jetbrains.compose.web.css.cssRem
import org.jetbrains.compose.web.css.px
import org.jetbrains.compose.web.css.vh
import org.jetbrains.compose.web.dom.Span
import org.jetbrains.compose.web.dom.Text

class EcosystemLayoutData(val title: String, val activeRoute: String = "/ecosystem")

object EcosystemPalette {
    val surface = Color.rgb(0xFF, 0xFF, 0xFF)
    val surfaceAlt = Color.rgb(0xF5, 0xF5, 0xF7)
    val surfaceSubtle = Color.rgb(0xFB, 0xFB, 0xFD)
    val border = Color.rgb(0xD2, 0xD2, 0xD7)
    val borderLight = Color.rgb(0xE8, 0xE8, 0xED)

    val textPrimary = Color.rgb(0x1D, 0x1D, 0x1F)
    val textSecondary = Color.rgb(0x6E, 0x6E, 0x73)
    val textMuted = Color.rgb(0x86, 0x86, 0x8B)

    val accent = Color.rgb(0x00, 0x71, 0xE3)
    val accentDark = Color.rgb(0x00, 0x66, 0xCC)
    val accentTint = Color.rgb(0xE8, 0xF2, 0xFC)

    val darkSurface = Color.rgb(0x1D, 0x1D, 0x1F)
    val darkSurfaceAlt = Color.rgb(0x2C, 0x2C, 0x2E)
    val darkBorder = Color.rgb(0x3A, 0x3A, 0x3C)
    val darkText = Color.rgb(0xF5, 0xF5, 0xF7)
    val darkMuted = Color.rgb(0xA1, 0xA1, 0xA6)
    val darkAccent = Color.rgb(0x29, 0x97, 0xFF)
}

@Layout
@Composable
fun EcosystemLayout(ctx: PageContext, content: @Composable () -> Unit) {
    val data = ctx.data.getValue<EcosystemLayoutData>()

    LaunchedEffect(data.title) {
        document.title = data.title
    }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .minHeight(100.vh)
            .backgroundColor(EcosystemPalette.surface)
            .color(EcosystemPalette.textPrimary)
            .fontFamily("Inter", "-apple-system", "BlinkMacSystemFont", "Segoe UI", "Roboto", "sans-serif")
            .styleModifier {
                property("-webkit-font-smoothing", "antialiased")
                property("-moz-osx-font-smoothing", "grayscale")
            },
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        EcosystemHeader(activeRoute = data.activeRoute)

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f),
            contentAlignment = Alignment.TopCenter
        ) {
            content()
        }

        EcosystemFooter()
    }
}

@Composable
private fun EcosystemHeader(activeRoute: String) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .backgroundColor(Color.rgba(0xFF, 0xFF, 0xFF, 0xEB))
            .styleModifier {
                property("position", "sticky")
                property("top", "0")
                property("z-index", "50")
                property("backdrop-filter", "saturate(180%) blur(20px)")
                property("-webkit-backdrop-filter", "saturate(180%) blur(20px)")
                property("border-bottom", "1px solid #E8E8ED")
            },
        contentAlignment = Alignment.Center
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .maxWidth(1080.px)
                .padding(leftRight = 1.5.cssRem, topBottom = 0.85.cssRem)
                .gap(1.cssRem)
                .flexWrap(FlexWrap.Wrap),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Link(
                path = "/ecosystem",
                variant = UndecoratedLinkVariant.then(UncoloredLinkVariant),
                modifier = Modifier.cursor(Cursor.Pointer)
            ) {
                Row(
                    modifier = Modifier.gap(0.55.cssRem),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    SpanText(
                        text = "Neotica",
                        modifier = Modifier
                            .fontSize(1.05.cssRem)
                            .fontWeight(FontWeight.SemiBold)
                            .color(EcosystemPalette.textPrimary)
                            .styleModifier { property("letter-spacing", "-0.02em") }
                    )
                    Box(
                        modifier = Modifier
                            .backgroundColor(EcosystemPalette.surfaceAlt)
                            .border(1.px, LineStyle.Solid, EcosystemPalette.borderLight)
                            .borderRadius(999.px)
                            .padding(leftRight = 0.55.cssRem, topBottom = 0.12.cssRem)
                    ) {
                        SpanText(
                            text = "Ecosystem",
                            modifier = Modifier
                                .fontSize(0.72.cssRem)
                                .fontWeight(FontWeight.Medium)
                                .color(EcosystemPalette.textSecondary)
                        )
                    }
                }
            }

            Row(
                modifier = Modifier.gap(1.25.cssRem).flexWrap(FlexWrap.Wrap),
                verticalAlignment = Alignment.CenterVertically
            ) {
                HeaderNavLink("Overview", "/ecosystem", active = activeRoute == "/ecosystem")
                HeaderNavLink("HoloMarket", "/holomarket", active = false)
                HeaderNavLink("Neoverse", "/neoverse", active = activeRoute == "/neoverse")
                HeaderNavLink("Orpheum", "/orpheum", active = false)
                HeaderNavLink("MiniDroid", "/minidroid", active = false)

                Box(
                    modifier = Modifier
                        .width(1.px)
                        .height(14.px)
                        .backgroundColor(EcosystemPalette.border)
                )

                Link(
                    path = "https://neotica.id",
                    variant = UndecoratedLinkVariant.then(UncoloredLinkVariant),
                    modifier = Modifier
                        .fontSize(0.82.cssRem)
                        .fontWeight(FontWeight.Medium)
                        .color(EcosystemPalette.textMuted)
                ) {
                    SpanText("neotica.id \u2197")
                }
            }
        }
    }
}

@Composable
private fun HeaderNavLink(label: String, path: String, active: Boolean) {
    Link(
        path = path,
        text = label,
        variant = UndecoratedLinkVariant.then(UncoloredLinkVariant),
        modifier = Modifier
            .fontSize(0.85.cssRem)
            .fontWeight(if (active) FontWeight.SemiBold else FontWeight.Normal)
            .color(if (active) EcosystemPalette.textPrimary else EcosystemPalette.textSecondary)
    )
}

@Composable
private fun EcosystemFooter() {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .backgroundColor(EcosystemPalette.surfaceAlt)
            .styleModifier { property("border-top", "1px solid #D2D2D7") },
        contentAlignment = Alignment.Center
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .maxWidth(1080.px)
                .padding(leftRight = 1.5.cssRem, topBottom = 2.cssRem)
                .gap(0.75.cssRem)
        ) {
            SpanText(
                text = "The present-day Indonesian B2B entity operates independently and maintains no formal operational ties to the defunct Neotica Corporation consumer division.",
                modifier = Modifier
                    .fontSize(0.78.cssRem)
                    .lineHeight(1.55)
                    .color(EcosystemPalette.textMuted)
            )

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(1.px)
                    .backgroundColor(EcosystemPalette.borderLight)
            )

            Span(
                attrs = Modifier
                    .fontSize(0.78.cssRem)
                    .lineHeight(1.55)
                    .color(EcosystemPalette.textSecondary)
                    .toAttrs()
            ) {
                Text("\u00A9 2005\u20132015 Neotica Corporation (Palo Alto, CA). Archival Consumer Ecosystem Portal. For enterprise software inquiries, visit ")
                Link(
                    text = "neotica.id",
                    path = "https://neotica.id",
                    modifier = Modifier
                        .color(EcosystemPalette.accentDark)
                        .fontWeight(FontWeight.Medium)
                        .textDecorationLine(TextDecorationLine.None)
                )
                Text(".")
            }
        }
    }
}

@Composable
fun EcosystemEyebrow(text: String, dark: Boolean = false, centered: Boolean = false) {
    SpanText(
        text = text,
        modifier = Modifier
            .fontSize(0.74.cssRem)
            .fontWeight(FontWeight.SemiBold)
            .color(if (dark) EcosystemPalette.darkAccent else EcosystemPalette.accent)
            .textAlign(if (centered) TextAlign.Center else TextAlign.Start)
            .styleModifier {
                property("letter-spacing", "0.08em")
                property("text-transform", "uppercase")
            }
    )
}

fun injectEcosystemHead(title: String, description: String, canonicalUrl: String) {
    val head = window.document.head ?: return
    head.querySelector("meta[name='description']")?.setAttribute("content", description)

    val existing = head.querySelectorAll("meta[property^='og:']")
    for (i in 0 until existing.length) {
        existing.item(i)?.let { head.removeChild(it) }
    }

    fun injectMeta(property: String, content: String) {
        head.appendChild(window.document.createElement("meta").apply {
            setAttribute("property", property)
            setAttribute("content", content)
        })
    }

    injectMeta("og:title", title)
    injectMeta("og:description", description)
    injectMeta("og:type", "website")
    injectMeta("og:url", canonicalUrl)

    head.querySelector("link[rel='canonical']")?.let { head.removeChild(it) }
    head.appendChild(window.document.createElement("link").apply {
        setAttribute("rel", "canonical")
        setAttribute("href", canonicalUrl)
    })
}
