package id.neotica.neotica.pages.forum

import androidx.compose.runtime.Composable
import com.varabyte.kobweb.compose.css.Cursor
import com.varabyte.kobweb.compose.css.FontWeight
import com.varabyte.kobweb.compose.css.TextAlign
import com.varabyte.kobweb.compose.foundation.layout.Arrangement
import com.varabyte.kobweb.compose.foundation.layout.Box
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
import id.neotica.neotica.utils.Constants
import org.jetbrains.compose.web.css.DisplayStyle
import org.jetbrains.compose.web.css.FlexWrap
import org.jetbrains.compose.web.css.LineStyle
import org.jetbrains.compose.web.css.px
import org.jetbrains.compose.web.dom.Footer
import org.jetbrains.compose.web.dom.Nav
import org.jetbrains.compose.web.dom.Text

data class ForumPostMeta(
    val route: String,
    val title: String,
    val summary: String,
    val topic: String,
    val tags: List<String>,
    val prefix: String,
    val author: String,
    val role: String,
    val date: String,
    val sticky: Boolean,
)

object ForumTheme {
    val pageBg = Color.rgb(0x14, 0x17, 0x2E)
    val surface = Color.rgb(0x1B, 0x20, 0x40)
    val surfaceAlt = Color.rgb(0x1F, 0x25, 0x4A)
    val surfaceDeep = Color.rgb(0x16, 0x1A, 0x36)
    val surfaceSubtle = Color.rgb(0x17, 0x1B, 0x38)
    val primary = Color.rgb(0x5D, 0x6E, 0xE0)
    val border = Color.rgb(0x3A, 0x43, 0x7A)
    val borderSubtle = Color.rgb(0x2B, 0x32, 0x60)
    val textPrimary = Color.rgb(0xFF, 0xFF, 0xFF)
    val textBody = Color.rgb(0xE8, 0xEC, 0xF8)
    val textSecondary = Color.rgb(0xA6, 0xB2, 0xDC)
    val textMuted = Color.rgb(0x8A, 0x96, 0xC4)
    val link = Color.rgb(0x9B, 0xB0, 0xFF)
    val badgeStickyBg = Color.rgb(0x2F, 0x5C, 0x45)
    val badgeStickyBorder = Color.rgb(0x4C, 0xA6, 0x77)
    val badgeStickyText = Color.rgb(0xD2, 0xFF, 0xE6)
    val badgePrimaryBg = Color.rgb(0x36, 0x45, 0x9E)
    val badgePrimaryBorder = Color.rgb(0x6E, 0x7F, 0xF0)
    val badgePrimaryText = Color.rgb(0xE4, 0xE9, 0xFF)
    val badgeSubtleBg = Color.rgb(0x26, 0x2C, 0x54)
    val badgeSubtleBorder = Color.rgb(0x4A, 0x55, 0x96)
    val badgeSubtleText = Color.rgb(0xB7, 0xC4, 0xF5)
}

val FORUM_TOPICS = listOf("HoloMarket", "Neoverse", "MiniDroid", "Legacy Android", "Ecosystem")

/**
 * Preset topic tabs followed by any custom topics used by posts (case-insensitive, deduped, sorted).
 * This lets a post with a topic outside [FORUM_TOPICS] get its own filter tab automatically.
 */
fun forumTopicsWithExtras(posts: List<ForumPostMeta>): List<String> {
    val extras = posts.map { it.topic.trim() }
        .filter { it.isNotEmpty() }
        .filter { topic -> FORUM_TOPICS.none { it.equals(topic, ignoreCase = true) } }
        .distinctBy { it.lowercase() }
        .sortedBy { it.lowercase() }
    return FORUM_TOPICS + extras
}

fun topicIconPath(topic: String): String? = when (topic.trim().lowercase()) {
    "holomarket" -> "/projects/holomarket/icon.png"
    "neoverse" -> "/projects/neoverse-logo.png"
    "ecosystem" -> "/neotica-logo-legacy.png"
    else -> null
}

fun topicLandingPath(topic: String): String = when (topic.trim().lowercase()) {
    "holomarket" -> "/holomarket"
    "neoverse" -> "/neoverse"
    "minidroid" -> "/minidroid"
    "ecosystem" -> "/ecosystem"
    else -> "/guides"
}

fun formatForumDate(iso: String): String {
    val parts = iso.trim().split("-")
    if (parts.size != 3) return iso
    val months = listOf("Jan", "Feb", "Mar", "Apr", "May", "Jun", "Jul", "Aug", "Sep", "Oct", "Nov", "Dec")
    val m = parts[1].toIntOrNull()?.let { if (it in 1..12) months[it - 1] else null } ?: return iso
    val d = parts[2].toIntOrNull() ?: return iso
    return "$m $d, ${parts[0]}"
}

@Composable
fun ForumTopicIcon(topic: String, sizePx: Int = 26) {
    val path = topicIconPath(topic)
    if (path != null) {
        Image(
            src = path,
            alt = "$topic icon",
            modifier = Modifier
                .size(sizePx.px)
                .borderRadius(4.px)
                .display(DisplayStyle.Block)
        )
    } else {
        val letter = topic.trim().firstOrNull()?.uppercaseChar()?.toString() ?: "N"
        Box(
            modifier = Modifier
                .size(sizePx.px)
                .borderRadius(4.px)
                .border(1.px, LineStyle.Solid, ForumTheme.primary)
                .styleModifier {
                    property("background", "linear-gradient(180deg, #3A468E 0%, #232A5C 100%)")
                    property("flex-shrink", "0")
                },
            contentAlignment = Alignment.Center
        ) {
            SpanText(
                text = letter,
                modifier = Modifier
                    .fontSize((sizePx / 2).px)
                    .fontWeight(FontWeight.Bold)
                    .color(ForumTheme.badgePrimaryText)
            )
        }
    }
}

@Composable
fun ForumBadge(
    label: String,
    sticky: Boolean = false,
    subtle: Boolean = false,
) {
    val (bg, border, text) = when {
        sticky -> Triple(ForumTheme.badgeStickyBg, ForumTheme.badgeStickyBorder, ForumTheme.badgeStickyText)
        subtle -> Triple(ForumTheme.badgeSubtleBg, ForumTheme.badgeSubtleBorder, ForumTheme.badgeSubtleText)
        else -> Triple(ForumTheme.badgePrimaryBg, ForumTheme.badgePrimaryBorder, ForumTheme.badgePrimaryText)
    }
    Box(
        modifier = Modifier
            .backgroundColor(bg)
            .border(1.px, LineStyle.Solid, border)
            .borderRadius(2.px)
            .padding(top = 1.px, right = 6.px, bottom = 1.px, left = 6.px)
    ) {
        SpanText(
            text = label.uppercase(),
            modifier = Modifier
                .fontSize(10.px)
                .fontWeight(FontWeight.Bold)
                .color(text)
                .styleModifier { property("letter-spacing", "0.04em") }
        )
    }
}

@Composable
fun ForumTopBar() {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .styleModifier {
                property("background", "linear-gradient(180deg, #2D3466 0%, #1E2347 100%)")
                property("border-bottom", "2px solid #5D6EE0")
                property("box-shadow", "0 2px 6px rgba(0, 0, 0, 0.45)")
            },
        contentAlignment = Alignment.Center
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .maxWidth(1040.px)
                .padding(top = 10.px, right = 20.px, bottom = 10.px, left = 20.px)
                .gap(12.px)
                .flexWrap(FlexWrap.Wrap),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Link(
                path = "/forum",
                variant = UndecoratedLinkVariant.then(UncoloredLinkVariant)
            ) {
                Row(modifier = Modifier.gap(10.px), verticalAlignment = Alignment.CenterVertically) {
                    Image(
                        src = "/neotica-logo-legacy.png",
                        alt = "Neotica logo",
                        modifier = Modifier.height(28.px).display(DisplayStyle.Block)
                    )
                    SpanText(
                        text = "neotica.id",
                        modifier = Modifier
                            .fontSize(20.px)
                            .fontWeight(FontWeight.Bold)
                            .color(ForumTheme.textPrimary)
                            .styleModifier { property("letter-spacing", "-0.02em") }
                    )
                    Box(
                        modifier = Modifier
                            .borderRadius(3.px)
                            .padding(top = 2.px, right = 7.px, bottom = 2.px, left = 7.px)
                            .styleModifier {
                                property("background", "linear-gradient(180deg, #7484F0 0%, #4E5ED1 100%)")
                                property("border", "1px solid #8A98F8")
                            }
                    ) {
                        SpanText(
                            text = "FORUM",
                            modifier = Modifier
                                .fontSize(10.px)
                                .fontWeight(FontWeight.Bold)
                                .color(ForumTheme.textPrimary)
                                .styleModifier { property("letter-spacing", "0.06em") }
                        )
                    }
                }
            }

            Nav(attrs = Modifier.toAttrs { attr("aria-label", "Forum navigation") }) {
                Row(
                    modifier = Modifier.gap(16.px).flexWrap(FlexWrap.Wrap),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    ForumNavLink("Ecosystem", "/ecosystem")
                    ForumNavLink("HoloMarket", "/holomarket")
                    ForumNavLink("Neoverse", "/neoverse")
                    ForumNavLink("Guides", "/guides")
                    ForumNavLink("Forum", "/forum", active = true)
                    ForumNavLink("Discord", Constants.DISCORD_INVITE_URL)
                }
            }
        }
    }
}

@Composable
private fun ForumNavLink(label: String, path: String, active: Boolean = false) {
    Link(
        path = path,
        text = label,
        variant = UndecoratedLinkVariant.then(UncoloredLinkVariant),
        modifier = Modifier
            .fontSize(13.px)
            .fontWeight(FontWeight.SemiBold)
            .color(if (active) ForumTheme.textPrimary else Color.rgb(0xCB, 0xD4, 0xF5))
            .padding(bottom = 2.px)
            .cursor(Cursor.Pointer)
            .styleModifier {
                if (active) {
                    property("border-bottom", "2px solid #7E8EF5")
                }
            }
    )
}

@Composable
fun ForumFooter() {
    Footer(
        attrs = Modifier
            .fillMaxWidth()
            .backgroundColor(Color.rgb(0x12, 0x15, 0x2A))
            .padding(top = 14.px, right = 20.px, bottom = 14.px, left = 20.px)
            .textAlign(TextAlign.Center)
            .fontSize(12.px)
            .color(Color.rgb(0x87, 0x93, 0xC2))
            .styleModifier { property("border-top", "1px solid #2C3466") }
            .toAttrs()
    ) {
        Text("Neotica Forum \u00B7 Part of the Neotica Ecosystem \u00B7 \u00A9 Neotica.id 2026")
    }
}
