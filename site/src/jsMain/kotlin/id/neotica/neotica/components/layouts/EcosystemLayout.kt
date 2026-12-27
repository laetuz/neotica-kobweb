package id.neotica.neotica.components.layouts

import androidx.compose.runtime.Composable
import com.varabyte.kobweb.compose.css.FontWeight
import com.varabyte.kobweb.compose.foundation.layout.Box
import com.varabyte.kobweb.compose.foundation.layout.Column
import com.varabyte.kobweb.compose.foundation.layout.Row
import com.varabyte.kobweb.compose.ui.Alignment
import com.varabyte.kobweb.compose.ui.Modifier
import com.varabyte.kobweb.compose.ui.graphics.Color
import com.varabyte.kobweb.compose.ui.modifiers.*
import com.varabyte.kobweb.compose.ui.styleModifier
import com.varabyte.kobweb.compose.ui.toAttrs
import com.varabyte.kobweb.silk.components.graphics.Image
import com.varabyte.kobweb.silk.components.navigation.Link
import com.varabyte.kobweb.silk.components.navigation.UncoloredLinkVariant
import com.varabyte.kobweb.silk.components.navigation.UndecoratedLinkVariant
import com.varabyte.kobweb.silk.components.text.SpanText
import id.neotica.neotica.components.retro.RetroColor
import id.neotica.neotica.utils.Constants
import kotlinx.browser.window
import org.jetbrains.compose.web.css.DisplayStyle
import org.jetbrains.compose.web.css.px
import org.jetbrains.compose.web.dom.Span
import org.jetbrains.compose.web.dom.Text

/**
 * Shared palette and early-2010s OEM corporate portal chrome for Neotica Ecosystem pages
 * (/ecosystem, /neoverse). Styled with Neotica primary (#5D6EE0) and background (#232850).
 */
object EcosystemTheme {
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

@Composable
fun EcosystemHeaderBar() {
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
                        "/neotica-logo-legacy.png",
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
fun EcosystemServiceChip(label: String, path: String) {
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
fun EcosystemPortalFooter() {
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
                text = "The present-day Indonesian B2B entity operates independently and maintains no formal operational ties to the defunct Neotica Corporation consumer division.",
                modifier = Modifier.fontSize(11.px).lineHeight(1.45).color(EcosystemTheme.textMuted)
            )
            Span(
                attrs = Modifier
                    .fontSize(11.px)
                    .lineHeight(1.45)
                    .color(EcosystemTheme.textSecondary)
                    .toAttrs()
            ) {
                Text("\u00A9 2005\u20132015 Neotica Corporation (Palo Alto, CA). Archival Consumer Ecosystem Portal. For enterprise software inquiries, visit ")
                Link(
                    text = "neotica.id",
                    path = "https://neotica.id",
                    variant = UndecoratedLinkVariant.then(UncoloredLinkVariant),
                    modifier = Modifier.color(EcosystemTheme.primaryBright)
                )
                Text(" \u00B7 Join the community on ")
                Link(
                    text = "Discord",
                    path = Constants.DISCORD_INVITE_URL,
                    variant = UndecoratedLinkVariant.then(UncoloredLinkVariant),
                    modifier = Modifier.color(EcosystemTheme.primaryBright)
                )
                Text(".")
            }
        }
    }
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
