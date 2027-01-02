package id.neotica.neotica.components.retro

import androidx.compose.runtime.Composable
import com.varabyte.kobweb.compose.css.BoxShadow
import com.varabyte.kobweb.compose.css.functions.LinearGradient
import com.varabyte.kobweb.compose.css.functions.linearGradient
import com.varabyte.kobweb.compose.foundation.layout.Box
import com.varabyte.kobweb.compose.ui.Modifier
import com.varabyte.kobweb.compose.ui.graphics.Color
import com.varabyte.kobweb.compose.ui.modifiers.*
import com.varabyte.kobweb.compose.ui.styleModifier
import id.neotica.neotica.components.NeoColor
import kotlinx.browser.window
import org.jetbrains.compose.web.css.LineStyle
import org.jetbrains.compose.web.css.px

object RetroColor {
    val hotPink = Color.rgb(0xFF, 0x69, 0xB4)
    val cyan = Color.rgb(0x00, 0xFF, 0xFF)
    val yellow = Color.rgb(0xFF, 0xFF, 0x00)
    val lime = Color.rgb(0x7F, 0xFF, 0x00)
    val magenta = Color.rgb(0xFF, 0x00, 0xFF)

    val babyBlue = Color.rgb(0xAD, 0xD8, 0xE6)
    val skyBlue = Color.rgb(0x87, 0xCE, 0xEB)
    val royalBlue = Color.rgb(0x41, 0x69, 0xE1)
    val navy = Color.rgb(0x00, 0x00, 0x80)
    val steelBlue = Color.rgb(0x46, 0x82, 0xB4)
    val teal = Color.rgb(0x00, 0x80, 0x80)

    val beige = Color.rgb(0xF5, 0xF5, 0xDC)
    val cream = Color.rgb(0xFF, 0xFD, 0xD0)
    val tan = Color.rgb(0xD2, 0xB4, 0x8C)
}

val RainbowStrip = linearGradient(LinearGradient.Direction.ToRight) {
    add(RetroColor.navy)
    add(RetroColor.steelBlue)
    add(RetroColor.skyBlue)
    add(RetroColor.babyBlue)
    add(RetroColor.cream)
}

/** Subtle dotted starfield wallpaper tiled cleanly at 28px intervals on the retro navy base. */
fun Modifier.retroStarfield(): Modifier = this
    .backgroundColor(NeoColor.backgroundPrimary)
    .styleModifier {
        property("background-image", "radial-gradient(circle, rgba(173, 216, 230, 0.22) 1px, transparent 1.5px)")
        property("background-size", "28px 28px")
    }

fun isRetroRoute(path: String = window.location.pathname): Boolean {
    val normalized = path.removeSuffix("/").ifEmpty { "/" }
    return normalized == "/" || normalized.startsWith("/holomarket") ||
            normalized.startsWith("/guides") ||
            normalized == "/contact" || normalized.startsWith("/orpheum") ||
            normalized == "/auth/reset-password" || normalized.startsWith("/minidroid") ||
            normalized.startsWith("/photobooth") || normalized == "/fh-ltr" || normalized == "/kirsh"
}

@Composable
fun RainbowDivider() {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(4.px)
            .backgroundImage(RainbowStrip)
    )
}

/** Chunky retro 3D button surface: beveled highlight/shade + hard drop shadow. */
fun Modifier.retroBevel(background: Color = RetroColor.babyBlue): Modifier = this
    .backgroundColor(background)
    .border(2.px, LineStyle.Solid, RetroColor.navy)
    .borderRadius(4.px)
    .boxShadow(
        BoxShadow.of(0.px, 1.px, 0.px, 1.px, NeoColor.white.copy(alpha = 200), inset = true),
        BoxShadow.of(0.px, (-1).px, 0.px, 1.px, Color.rgb(0, 0, 0).copy(alpha = 120), inset = true),
        BoxShadow.of(3.px, 3.px, 0.px, 0.px, Color.rgb(0, 0, 0).copy(alpha = 127)),
    )