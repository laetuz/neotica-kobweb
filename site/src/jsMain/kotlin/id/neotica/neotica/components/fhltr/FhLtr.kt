package id.neotica.neotica.components.fhltr

import androidx.compose.runtime.Composable
import com.varabyte.kobweb.compose.ui.Modifier
import com.varabyte.kobweb.compose.ui.modifiers.*
import com.varabyte.kobweb.compose.ui.styleModifier
import com.varabyte.kobweb.silk.components.text.SpanText
import kotlinx.browser.window
import org.w3c.dom.HTMLStyleElement

const val FH_LTR_FONT_STYLE_ID = "fh-ltr-font-face"

private val CONSONANTS = mapOf(
    'b' to '\uE001', 'c' to '\uE002', 'd' to '\uE003', 'f' to '\uE004',
    'g' to '\uE006', 'h' to '\uE007', 'j' to '\uE008', 'k' to '\uE00A',
    'l' to '\uE00B', 'm' to '\uE00C', 'n' to '\uE00D', 'p' to '\uE00E',
    'q' to '\uE00F', 'r' to '\uE010', 's' to '\uE011', 't' to '\uE012',
    'v' to '\uE013', 'w' to '\uE014', 'x' to '\uE016', 'y' to '\uE017',
    'z' to '\uE018',
)

private val COMBINING_VOWELS = mapOf(
    'a' to '\uE030', 'e' to '\uE031', 'i' to '\uE032', 'o' to '\uE033', 'u' to '\uE034',
)

private val INITIAL_VOWELS = mapOf(
    'a' to '\uE037', 'i' to '\uE038', 'u' to '\uE035', 'e' to '\uE036', 'o' to '\uE000',
)

fun ensureFhLtrFont() {
    val head = window.document.head ?: return
    if (window.document.getElementById(FH_LTR_FONT_STYLE_ID) != null) return
    val style = window.document.createElement("style") as HTMLStyleElement
    style.id = FH_LTR_FONT_STYLE_ID
    style.textContent =
        "@font-face { font-family: 'FH-LTR'; src: url('/projects/fh-ltr/FHLTR-Regular.ttf') format('truetype'); font-display: swap; }"
    head.appendChild(style)
}

fun transliterateFhLtr(input: String): String {
    val text = input.lowercase()
    val out = StringBuilder()
    var i = 0
    while (i < text.length) {
        val ch = text[i]
        when {
            ch.isWhitespace() -> {
                out.append(ch)
                i++
            }
            ch == '.' -> {
                out.append('\uE040')
                i++
            }
            ch == ',' -> {
                out.append('\uE041')
                i++
            }
            ch == 'n' && i + 1 < text.length && text[i + 1] == 'g' -> {
                out.append('\uE015')
                i += 2
            }
            ch in CONSONANTS -> {
                out.append(CONSONANTS.getValue(ch))
                i++
                // Only a consonant base accepts a combining vowel directly after it.
                if (i < text.length && text[i] in COMBINING_VOWELS) {
                    out.append(COMBINING_VOWELS.getValue(text[i]))
                    i++
                }
            }
            ch in COMBINING_VOWELS -> {
                // Vowels never stack: at word start, or after any vowel/combining mark,
                // the next vowel is written with its full-size initial-vowel glyph.
                out.append(INITIAL_VOWELS.getValue(ch))
                i++
            }
            else -> {
                out.append(ch)
                i++
            }
        }
    }
    return out.toString()
}

@Composable
fun FhLtrText(
    text: String,
    modifier: Modifier = Modifier,
) {
    SpanText(
        text = text,
        modifier = modifier.styleModifier { property("font-family", "'FH-LTR', 'VT323', monospace") }
    )
}
