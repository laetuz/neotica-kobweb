package id.neotica.neotica.pages.fhltr

import androidx.compose.runtime.*
import com.varabyte.kobweb.compose.css.Cursor
import com.varabyte.kobweb.compose.css.FontWeight
import com.varabyte.kobweb.compose.css.ObjectFit
import com.varabyte.kobweb.compose.css.Overflow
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
import com.varabyte.kobweb.core.data.add
import com.varabyte.kobweb.core.init.InitRoute
import com.varabyte.kobweb.core.init.InitRouteContext
import com.varabyte.kobweb.core.layout.Layout
import com.varabyte.kobweb.silk.components.graphics.Image
import com.varabyte.kobweb.silk.components.layout.SimpleGrid
import com.varabyte.kobweb.silk.components.layout.numColumns
import com.varabyte.kobweb.silk.components.navigation.Link
import com.varabyte.kobweb.silk.components.text.SpanText
import id.neotica.neotica.components.NeoColor
import id.neotica.neotica.components.layouts.NeoLayoutData
import id.neotica.neotica.components.retro.RainbowDivider
import id.neotica.neotica.components.retro.RetroColor
import id.neotica.neotica.components.retro.retroBevel
import id.neotica.neotica.components.retro.retroStarfield
import id.neotica.neotica.pages.guides.GuideTable
import id.neotica.neotica.pages.guides.injectHoloMarketSeoHead
import id.neotica.neotica.utils.trackAiPageView
import kotlinx.browser.window
import org.jetbrains.compose.web.attributes.placeholder
import org.jetbrains.compose.web.css.FlexWrap
import org.jetbrains.compose.web.css.LineStyle
import org.jetbrains.compose.web.css.StyleScope
import org.jetbrains.compose.web.css.backgroundColor
import org.jetbrains.compose.web.css.border
import org.jetbrains.compose.web.css.borderRadius
import org.jetbrains.compose.web.css.color
import org.jetbrains.compose.web.css.cssRem
import org.jetbrains.compose.web.css.fontFamily
import org.jetbrains.compose.web.css.fontSize
import org.jetbrains.compose.web.css.padding
import org.jetbrains.compose.web.css.percent
import org.jetbrains.compose.web.css.px
import org.jetbrains.compose.web.css.width
import org.jetbrains.compose.web.dom.Text
import org.jetbrains.compose.web.dom.TextInput
import org.w3c.dom.HTMLStyleElement

private const val SEO_TITLE = "FH-LTR \u2014 A Constructed Writing System from 2012 to NeoticaOS | Neotica"
private const val SEO_DESCRIPTION = "The history of FH-LTR: a custom writing system for the Latin alphabet drawn in 2012, rewritten for flow in 2016, and now a font powering NeoticaKeyboard and NeoticaOS."
private const val OG_IMAGE_URL = "https://neotica.id/projects/fh-ltr/og-fh-ltr.png"
private const val OG_IMAGE_ALT = "FH-LTR \u2014 a constructed script for the Latin alphabet"
private const val FONT_STYLE_ID = "fh-ltr-font-face"
private const val KEYBOARD_ANDROID_URL = "https://neotica.id/holomarket/app/id.neotica.keyboard"

private val FH_LTR_JSON_LD = """
{
  "@context": "https://schema.org",
  "@type": "CreativeWork",
  "name": "FH-LTR",
  "alternateName": "FH-LTR Writing System",
  "description": "A custom constructed writing system for the Latin alphabet, first drawn in 2012 and redesigned as a left-to-right abugida in 2016.",
  "dateCreated": "2012",
  "dateModified": "2016",
  "inLanguage": "id",
  "learningResourceType": "Writing system",
  "url": "https://neotica.id/fh-ltr",
  "author": {
    "@type": "Organization",
    "name": "Neotica Systems"
  },
  "sameAs": [
    "https://github.com/neotica-systems/fh-ltr",
    "https://github.com/neotica-systems/NeoticaKeyboard",
    "https://github.com/neotica-systems/NeoticaOS"
  ]
}
""".trimIndent()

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

private fun transliterateFhLtr(input: String): String {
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
                i++
            }
        }
    }
    return out.toString()
}

private data class RepoCard(
    val name: String,
    val role: String,
    val description: String,
    val url: String,
    val androidUrl: String? = null,
)

private val REPOS = listOf(
    RepoCard(
        name = "fh-ltr",
        role = "The font",
        description = "FHLTR-Regular.ttf plus the 2016 handwritten spec, glyph SVG pack, and the full FH-LTR source material.",
        url = FhLtrData.REPO_FONT,
    ),
    RepoCard(
        name = "NeoticaKeyboard",
        role = "The keyboard",
        description = "A custom system keyboard that lets you type in FH-LTR on NeoticaOS and Android.",
        url = FhLtrData.REPO_KEYBOARD,
        androidUrl = KEYBOARD_ANDROID_URL,
    ),
    RepoCard(
        name = "NeoticaOS",
        role = "The system",
        description = "The Android-based system where FH-LTR lives as a first-class writing system.",
        url = FhLtrData.REPO_OS,
    ),
)

@InitRoute
fun initFhLtrPage(ctx: InitRouteContext) {
    ctx.data.add(NeoLayoutData(SEO_TITLE, "/fh-ltr"))
}

@Page(routeOverride = "/fh-ltr")
@Layout(".components.layouts.NeoPageLayout")
@Composable
fun FhLtrPage() {
    LaunchedEffect(Unit) {
        val head = window.document.head
        if (head != null && window.document.getElementById(FONT_STYLE_ID) == null) {
            val style = window.document.createElement("style") as HTMLStyleElement
            style.id = FONT_STYLE_ID
            style.textContent =
                "@font-face { font-family: 'FH-LTR'; src: url('/projects/fh-ltr/FHLTR-Regular.ttf') format('truetype'); font-display: swap; }"
            head.appendChild(style)
        }
        injectHoloMarketSeoHead(
            title = SEO_TITLE,
            description = SEO_DESCRIPTION,
            canonicalUrl = "https://neotica.id/fh-ltr",
            ogType = "article",
            imageUrl = OG_IMAGE_URL,
            imageAlt = OG_IMAGE_ALT,
            siteName = "Neotica Systems",
            jsonLdId = "fh-ltr-jsonld",
            jsonLdContent = FH_LTR_JSON_LD,
        )
        trackAiPageView("/fh-ltr")
    }

    Column(
        modifier = Modifier
            .retroStarfield()
            .fillMaxSize()
            .padding(leftRight = 1.5.cssRem, topBottom = 1.2.cssRem)
            .overflow(Overflow.Auto)
            .gap(1.4.cssRem)
            .fontFamily("VT323", "monospace"),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Column(
            modifier = Modifier.fillMaxWidth().maxWidth(900.px).gap(1.4.cssRem),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            HeroSection()
            RainbowDivider()
            OriginsSection()
            RedesignSection()
            TimelineSection()
            HowItWorksSection()
            GlyphGallerySection()
            SpecimenSection()
            TodaySection()
            DownloadsSection()
        }
    }
}

@Composable
private fun FhLtrText(
    text: String,
    modifier: Modifier = Modifier,
) {
    SpanText(
        text = text,
        modifier = modifier.styleModifier { property("font-family", "'FH-LTR', 'VT323', monospace") }
    )
}

@Composable
private fun PageHeading(text: String) {
    SpanText(
        text = text,
        modifier = Modifier
            .fillMaxWidth()
            .fontSize(1.9.cssRem)
            .fontWeight(FontWeight.Bold)
            .color(RetroColor.skyBlue)
            .textAlign(TextAlign.Start)
            .textShadow(2.px, 2.px, color = Color.rgb(0, 0, 0).copy(alpha = 150))
    )
}

@Composable
private fun AnswerBox(text: String) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .backgroundColor(NeoColor.backgroundPrimaryTransparent)
            .border(2.px, LineStyle.Solid, RetroColor.skyBlue.copy(alpha = 120))
            .borderRadius(4.px)
            .padding(leftRight = 1.1.cssRem, topBottom = 0.85.cssRem)
            .boxShadow(2.px, 2.px, color = Color.rgb(0, 0, 0).copy(alpha = 115))
    ) {
        SpanText(
            text = text,
            modifier = Modifier.fontSize(1.12.cssRem).lineHeight(1.55).color(RetroColor.cream)
        )
    }
}

@Composable
private fun CardBox(
    modifier: Modifier = Modifier,
    content: @Composable () -> Unit,
) {
    Box(
        modifier = modifier
            .backgroundColor(NeoColor.backgroundPrimaryTransparent)
            .border(2.px, LineStyle.Solid, RetroColor.steelBlue.copy(alpha = 95))
            .borderRadius(4.px)
            .padding(1.05.cssRem)
            .boxShadow(2.px, 2.px, color = Color.rgb(0, 0, 0).copy(alpha = 110))
    ) {
        content()
    }
}

@Composable
private fun HeroSection() {
    Column(
        modifier = Modifier.fillMaxWidth().gap(0.6.cssRem),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        SpanText(
            text = "NEOTICA SYSTEMS  \u00B7  CONSTRUCTED SCRIPT",
            modifier = Modifier
                .fontSize(0.92.cssRem)
                .fontWeight(FontWeight.Bold)
                .color(RetroColor.skyBlue)
                .styleModifier { property("letter-spacing", "1.5px") }
        )
        SpanText(
            text = "FH-LTR",
            modifier = Modifier
                .fontSize(3.4.cssRem)
                .fontWeight(FontWeight.Bold)
                .color(RetroColor.babyBlue)
                .textAlign(TextAlign.Center)
                .textShadow(4.px, 4.px, color = RetroColor.navy.copy(alpha = 220))
        )
        Box(
            modifier = Modifier
                .backgroundColor(RetroColor.cream)
                .border(3.px, LineStyle.Solid, RetroColor.navy)
                .borderRadius(6.px)
                .padding(leftRight = 1.4.cssRem, topBottom = 0.45.cssRem)
                .boxShadow(3.px, 3.px, color = Color.rgb(0, 0, 0).copy(alpha = 140))
        ) {
            FhLtrText(
                text = transliterateFhLtr("fh-ltr"),
                modifier = Modifier.fontSize(2.4.cssRem).color(RetroColor.navy)
            )
        }
        SpanText(
            text = "A writing system for the Latin alphabet. Drawn in a notebook in 2012, rewritten for easier flow in 2016, and now a dedicated font powering NeoticaKeyboard and NeoticaOS.",
            modifier = Modifier
                .fontSize(1.12.cssRem)
                .lineHeight(1.55)
                .color(RetroColor.cream)
                .textAlign(TextAlign.Center)
                .maxWidth(720.px)
        )
        Row(
            modifier = Modifier.gap(0.65.cssRem).flexWrap(FlexWrap.Wrap).margin(top = 0.2.cssRem),
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Link(
                path = FhLtrData.REPO_FONT,
                modifier = Modifier
                    .retroBevel(RetroColor.babyBlue)
                    .padding(leftRight = 1.1.cssRem, topBottom = 0.45.cssRem)
                    .cursor(Cursor.Pointer)
            ) {
                SpanText(
                    text = "Explore FH-LTR on GitHub \u2192",
                    modifier = Modifier
                        .fontSize(1.05.cssRem)
                        .fontWeight(FontWeight.Bold)
                        .color(NeoColor.backgroundPrimary)
                        .textDecorationLine(TextDecorationLine.None)
                )
            }
            Link(
                path = "/projects/fh-ltr/FHLTR-Regular.ttf",
                modifier = Modifier
                    .retroBevel(RetroColor.steelBlue)
                    .padding(leftRight = 1.1.cssRem, topBottom = 0.45.cssRem)
                    .cursor(Cursor.Pointer)
            ) {
                SpanText(
                    text = "\u2B07 Download FHLTR-Regular.ttf",
                    modifier = Modifier
                        .fontSize(1.05.cssRem)
                        .fontWeight(FontWeight.Bold)
                        .color(NeoColor.backgroundPrimary)
                        .textDecorationLine(TextDecorationLine.None)
                )
            }
            Link(
                path = KEYBOARD_ANDROID_URL,
                modifier = Modifier
                    .retroBevel(RetroColor.skyBlue)
                    .padding(leftRight = 1.1.cssRem, topBottom = 0.45.cssRem)
                    .cursor(Cursor.Pointer)
            ) {
                SpanText(
                    text = "\u2B07 Get NeoticaKeyboard for Android",
                    modifier = Modifier
                        .fontSize(1.05.cssRem)
                        .fontWeight(FontWeight.Bold)
                        .color(NeoColor.backgroundPrimary)
                        .textDecorationLine(TextDecorationLine.None)
                )
            }
        }
    }
}

@Composable
private fun NotebookPlate(
    imagePath: String,
    caption: String,
    modifier: Modifier = Modifier,
) {
    CardBox(modifier = modifier) {
        Column(modifier = Modifier.fillMaxWidth().gap(0.5.cssRem)) {
            Image(
                src = imagePath,
                modifier = Modifier
                    .fillMaxWidth()
                    .border(2.px, LineStyle.Solid, RetroColor.steelBlue.copy(alpha = 120))
                    .borderRadius(3.px)
            )
            SpanText(
                text = caption,
                modifier = Modifier.fontSize(0.92.cssRem).lineHeight(1.35).color(RetroColor.beige)
            )
        }
    }
}

@Composable
private fun OriginsSection() {
    Column(modifier = Modifier.fillMaxWidth().gap(0.85.cssRem)) {
        PageHeading("2012 \u00B7 The first alphabet")
        AnswerBox(
            "FH-LTR began in 2012 as a personal challenge: redesign the entire Latin alphabet with original shapes. The first notebook version was a 1:1 substitution alphabet \u2014 every letter A\u2013Z had its own geometric glyph, alongside hand-drawn digits, punctuation, and symbols."
        )
        SimpleGrid(
            numColumns = numColumns(base = 1, md = 2),
            modifier = Modifier.fillMaxWidth().gap(1.cssRem)
        ) {
            NotebookPlate(
                imagePath = "/projects/fh-ltr/2012-alphabet.jpg",
                caption = "2012 notebook spread \u2014 the original A\u2013Z alphabet, digits 1\u20139, math symbols, and punctuation.",
                modifier = Modifier.fillMaxWidth()
            )
            CardBox(modifier = Modifier.fillMaxWidth()) {
                Column(modifier = Modifier.fillMaxWidth().gap(0.6.cssRem)) {
                    SpanText(
                        text = "The 2012 rules",
                        modifier = Modifier.fontSize(1.25.cssRem).fontWeight(FontWeight.Bold).color(RetroColor.babyBlue)
                    )
                    BulletList(
                        listOf(
                            "Each Latin letter got a distinct geometric design.",
                            "Digits used stroke-count variants (1 = one slash, 2 = two, and so on).",
                            "Punctuation and math symbols were remade in the same visual language.",
                            "It worked as an alphabet: one written symbol for one Latin letter, written left to right.",
                        )
                    )
                }
            }
        }
    }
}

@Composable
private fun RedesignSection() {
    Column(modifier = Modifier.fillMaxWidth().gap(0.85.cssRem)) {
        PageHeading("2015\u20132016 \u00B7 Rewriting for flow")
        AnswerBox(
            "By 2015 the shapes were settled, but writing whole pages by hand felt slow. In 2016 the system was toned down and rebuilt for flow: strokes were simplified, vowels could attach above consonants, and the 2012 substitution alphabet became an abugida."
        )
        SimpleGrid(
            numColumns = numColumns(base = 1, md = 2),
            modifier = Modifier.fillMaxWidth().gap(1.cssRem)
        ) {
            NotebookPlate(
                imagePath = "/projects/fh-ltr/2015-notes.jpg",
                caption = "2015 field notes \u2014 daily writing tests with the revised forms, dated through the year.",
                modifier = Modifier.fillMaxWidth()
            )
            NotebookPlate(
                imagePath = "/projects/fh-ltr/2016-notes.jpg",
                caption = "2016 notebook page \u2014 the redesigned alphabet in full flow, dated 25-05-15 and marked 2016.",
                modifier = Modifier.fillMaxWidth()
            )
        }
        CardBox(modifier = Modifier.fillMaxWidth()) {
            Column(modifier = Modifier.fillMaxWidth().gap(0.6.cssRem)) {
                SpanText(
                    text = "What changed in 2016",
                    modifier = Modifier.fontSize(1.25.cssRem).fontWeight(FontWeight.Bold).color(RetroColor.babyBlue)
                )
                BulletList(
                    listOf(
                        "Vowels became marks that attach above a preceding consonant.",
                        "Word-initial vowels gained full consonant-sized glyphs (A, I, U, E, O).",
                        "The digraph ng became a single glyph, and punctuation was reduced to a period and comma.",
                        "The script kept its left-to-right direction and places vowels in the diacritic zone; vowels never stack \u2014 a vowel after any vowel uses its full-size initial-vowel glyph.",
                    )
                )
            }
        }
    }
}

@Composable
private fun TimelineSection() {
    Column(modifier = Modifier.fillMaxWidth().gap(0.85.cssRem)) {
        PageHeading("Timeline")
        SimpleGrid(
            numColumns = numColumns(base = 1, sm = 2, md = 4),
            modifier = Modifier.fillMaxWidth().gap(0.85.cssRem)
        ) {
            TimelineCard("2012", "First alphabet", "The Latin alphabet remade by hand as a complete geometric substitution script.")
            TimelineCard("2015", "Flow experiments", "Notebook tests simplify strokes and prepare the shift toward attached vowels.")
            TimelineCard("2016", "FH-LTR 2.0", "The redesigned abugida: 34 glyphs, left-to-right, with composition rules.")
            TimelineCard("Today", "Font & system", "FHLTR-Regular.ttf powers NeoticaKeyboard and NeoticaOS.")
        }
    }
}

@Composable
private fun TimelineCard(year: String, title: String, description: String) {
    CardBox(modifier = Modifier.fillMaxWidth()) {
        Column(modifier = Modifier.fillMaxWidth().gap(0.35.cssRem)) {
            SpanText(
                text = year,
                modifier = Modifier.fontSize(1.9.cssRem).fontWeight(FontWeight.Bold).color(RetroColor.babyBlue)
            )
            SpanText(
                text = title,
                modifier = Modifier.fontSize(1.1.cssRem).fontWeight(FontWeight.Bold).color(RetroColor.cream)
            )
            SpanText(
                text = description,
                modifier = Modifier.fontSize(0.95.cssRem).lineHeight(1.4).color(RetroColor.beige)
            )
        }
    }
}

@Composable
private fun HowItWorksSection() {
    Column(modifier = Modifier.fillMaxWidth().gap(0.85.cssRem)) {
        PageHeading("How FH-LTR works")
        AnswerBox(
            "FH-LTR 2.0 is a left-to-right abugida: consonants carry the main shape and vowels attach above them. The 2016 spec defines 34 glyphs across four groups, a 100\u00D7100 drawing grid, and a small set of composition rules."
        )
        SimpleGrid(
            numColumns = numColumns(base = 2, sm = 3),
            modifier = Modifier.fillMaxWidth().gap(0.7.cssRem)
        ) {
            StatCard("Script type", "Abugida")
            StatCard("Direction", "Left to right")
            StatCard("Glyphs", "34 total")
            StatCard("Codepoints", "U+E000\u2013U+E041")
            StatCard("Consonant zone", "y 34\u201386")
            StatCard("Diacritic zone", "y 6\u201324")
        }
        GuideTable(
            headers = listOf("Rule", "Behaviour"),
            rows = listOf(
                listOf("Digraph ng", "n + g becomes the single glyph c_ng (U+E015)."),
                listOf("After a consonant", "A vowel immediately after a consonant attaches above it as a combining mark (v_a\u2013v_u)."),
                listOf("Word-initial vowels", "At the start of a word, A, I, U, E, O use full consonant-sized glyphs (s_a_init\u2013s_o_init)."),
                listOf("No vowel stacking", "A vowel after any vowel cannot stack \u2014 it uses its full-size initial-vowel glyph (b+a+i \u2192 c_b v_a s_i_init; a+i \u2192 s_a_init s_i_init)."),
                listOf("Punctuation", ". becomes p_period (U+E040), , becomes p_comma (U+E041)."),
                listOf("Grid", "100\u00D7100 viewBox, baseline y 86, stroke width 6."),
            )
        )
    }
}

@Composable
private fun StatCard(label: String, value: String) {
    CardBox(modifier = Modifier.fillMaxWidth()) {
        Column(modifier = Modifier.fillMaxWidth().gap(0.15.cssRem)) {
            SpanText(
                text = label.uppercase(),
                modifier = Modifier.fontSize(0.8.cssRem).fontWeight(FontWeight.Bold).color(RetroColor.skyBlue)
            )
            SpanText(
                text = value,
                modifier = Modifier.fontSize(1.2.cssRem).fontWeight(FontWeight.Bold).color(RetroColor.cream)
            )
        }
    }
}

@Composable
private fun BulletList(items: List<String>) {
    Column(modifier = Modifier.fillMaxWidth().gap(0.35.cssRem)) {
        items.forEach { item ->
            Row(modifier = Modifier.fillMaxWidth().gap(0.45.cssRem)) {
                SpanText(
                    text = "\u2022",
                    modifier = Modifier.fontSize(1.05.cssRem).color(RetroColor.skyBlue)
                )
                SpanText(
                    text = item,
                    modifier = Modifier.fontSize(1.02.cssRem).lineHeight(1.45).color(RetroColor.cream)
                )
            }
        }
    }
}

@Composable
private fun GlyphGallerySection() {
    Column(modifier = Modifier.fillMaxWidth().gap(0.85.cssRem)) {
        PageHeading("Glyph registry")
        AnswerBox(
            "All 34 glyphs from the 2016 handwritten spec. Twelve still carry their hand-drawn strokes from the notebook; the rest were rebuilt on the 100\u00D7100 grid. Each glyph is mapped to a Private Use Area codepoint so FHLTR-Regular.ttf can render it directly."
        )
        GlyphGroup("Consonants", "22 consonants, including the ng digraph", FhLtrData.consonants)
        GlyphGroup("Vowels", "5 combining vowel marks drawn above consonants", FhLtrData.vowels)
        GlyphGroup("Initial Vowels", "5 full-size vowel glyphs used at word start", FhLtrData.initialVowels)
        GlyphGroup("Punctuation", "2 punctuation glyphs", FhLtrData.punctuation)
    }
}

@Composable
private fun GlyphGroup(title: String, subtitle: String, glyphs: List<FhLtrGlyph>) {
    Column(modifier = Modifier.fillMaxWidth().gap(0.55.cssRem)) {
        SpanText(
            text = "$title (${glyphs.size})",
            modifier = Modifier.fontSize(1.3.cssRem).fontWeight(FontWeight.Bold).color(RetroColor.babyBlue)
        )
        SpanText(
            text = subtitle,
            modifier = Modifier.fontSize(0.95.cssRem).color(RetroColor.beige)
        )
        SimpleGrid(
            numColumns = numColumns(base = 3, sm = 4, md = 6),
            modifier = Modifier.fillMaxWidth().gap(0.6.cssRem)
        ) {
            glyphs.forEach { glyph ->
                GlyphCard(glyph)
            }
        }
    }
}

@Composable
private fun GlyphCard(glyph: FhLtrGlyph) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .backgroundColor(NeoColor.backgroundPrimaryTransparent)
            .border(2.px, LineStyle.Solid, RetroColor.steelBlue.copy(alpha = 85))
            .borderRadius(4.px)
            .padding(leftRight = 0.4.cssRem, topBottom = 0.55.cssRem)
            .gap(0.25.cssRem),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Box(
            modifier = Modifier
                .size(54.px)
                .backgroundColor(RetroColor.cream)
                .border(2.px, LineStyle.Solid, RetroColor.navy)
                .borderRadius(5.px)
                .padding(5.px),
            contentAlignment = Alignment.Center
        ) {
            Image(
                src = "/projects/fh-ltr/glyphs/${glyph.id}.svg",
                modifier = Modifier.fillMaxSize().objectFit(ObjectFit.Contain)
            )
        }
        SpanText(
            text = glyph.label,
            modifier = Modifier.fontSize(1.05.cssRem).fontWeight(FontWeight.Bold).color(RetroColor.cream)
        )
        SpanText(
            text = glyph.codepoint,
            modifier = Modifier.fontSize(0.78.cssRem).color(RetroColor.skyBlue)
        )
        if (glyph.handDrawn) {
            SpanText(
                text = "hand-drawn",
                modifier = Modifier.fontSize(0.7.cssRem).color(RetroColor.babyBlue)
            )
        }
    }
}

@Composable
private fun SpecimenSection() {
    var sample by remember { mutableStateOf("holomarket") }
    val rendered = transliterateFhLtr(sample.ifBlank { "fh-ltr" })

    Column(modifier = Modifier.fillMaxWidth().gap(0.85.cssRem)) {
        PageHeading("Specimen")
        AnswerBox(
            "Type a word or phrase in Latin letters below to see it transliterated with the current FH-LTR composition rules (vowels never stack \u2014 a vowel after any vowel uses its full-size initial-vowel glyph) and rendered with FHLTR-Regular.ttf. The font maps every FH-LTR glyph to the Private Use Area range U+E000\u2013U+E041."
        )
        Row(
            modifier = Modifier.fillMaxWidth().gap(0.55.cssRem).flexWrap(FlexWrap.Wrap),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(modifier = Modifier.weight(1f).minWidth(220.px)) {
                TextInput(
                    value = sample,
                    attrs = {
                        placeholder("Type a word...")
                        onInput { sample = it.value }
                        style { fhFieldStyle() }
                    }
                )
            }
            Box(
                modifier = Modifier
                    .retroBevel(RetroColor.babyBlue)
                    .padding(leftRight = 0.9.cssRem, topBottom = 0.45.cssRem)
                    .cursor(Cursor.Pointer)
                    .onClick { sample = "holomarket" }
            ) {
                SpanText(
                    text = "Reset",
                    modifier = Modifier.fontSize(1.cssRem).fontWeight(FontWeight.Bold).color(NeoColor.backgroundPrimary)
                )
            }
        }
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .backgroundColor(RetroColor.cream)
                .border(3.px, LineStyle.Solid, RetroColor.navy)
                .borderRadius(6.px)
                .padding(leftRight = 1.2.cssRem, topBottom = 1.1.cssRem)
                .boxShadow(3.px, 3.px, color = Color.rgb(0, 0, 0).copy(alpha = 130))
        ) {
            Column(
                modifier = Modifier.fillMaxWidth().gap(0.5.cssRem),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                FhLtrText(
                    text = rendered,
                    modifier = Modifier
                        .fontSize(2.5.cssRem)
                        .color(RetroColor.navy)
                        .textAlign(TextAlign.Center)
                )
                SpanText(
                    text = "Latin: ${sample.ifBlank { "fh-ltr" }}",
                    modifier = Modifier.fontSize(0.95.cssRem).color(RetroColor.navy.copy(alpha = 180))
                )
            }
        }
    }
}

@Composable
private fun TodaySection() {
    Column(modifier = Modifier.fillMaxWidth().gap(0.85.cssRem)) {
        PageHeading("From notebook to NeoticaOS")
        AnswerBox(
            "What started as a 2012 handwriting experiment is now a working part of the Neotica software stack: a TrueType font, a system keyboard, and a place inside NeoticaOS."
        )
        SimpleGrid(
            numColumns = numColumns(base = 1, md = 3),
            modifier = Modifier.fillMaxWidth().gap(0.85.cssRem)
        ) {
            REPOS.forEach { repo ->
                CardBox(modifier = Modifier.fillMaxWidth()) {
                    Column(modifier = Modifier.fillMaxWidth().gap(0.4.cssRem)) {
                        SpanText(
                            text = repo.role.uppercase(),
                            modifier = Modifier.fontSize(0.78.cssRem).fontWeight(FontWeight.Bold).color(RetroColor.skyBlue)
                        )
                        SpanText(
                            text = repo.name,
                            modifier = Modifier.fontSize(1.25.cssRem).fontWeight(FontWeight.Bold).color(RetroColor.babyBlue)
                        )
                        SpanText(
                            text = repo.description,
                            modifier = Modifier.fontSize(0.98.cssRem).lineHeight(1.45).color(RetroColor.cream)
                        )
                        repo.androidUrl?.let { url ->
                            Link(
                                path = url,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .retroBevel(RetroColor.skyBlue)
                                    .padding(topBottom = 0.3.cssRem)
                                    .cursor(Cursor.Pointer)
                            ) {
                                Box(modifier = Modifier.fillMaxWidth(), contentAlignment = Alignment.Center) {
                                    SpanText(
                                        text = "\u2B07 Get for Android on HoloMarket",
                                        modifier = Modifier
                                            .fontSize(0.95.cssRem)
                                            .fontWeight(FontWeight.Bold)
                                            .color(NeoColor.backgroundPrimary)
                                            .textDecorationLine(TextDecorationLine.None)
                                    )
                                }
                            }
                        }
                        Link(
                            text = "Open on GitHub \u2192",
                            path = repo.url,
                            modifier = Modifier.fontSize(1.cssRem).fontWeight(FontWeight.Bold).color(RetroColor.skyBlue)
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun DownloadsSection() {
    Column(modifier = Modifier.fillMaxWidth().gap(0.85.cssRem)) {
        PageHeading("Downloads & references")
        CardBox(modifier = Modifier.fillMaxWidth()) {
            Column(modifier = Modifier.fillMaxWidth().gap(0.5.cssRem)) {
                DownloadLink("FHLTR-Regular.ttf (FH-LTR v0.2.0)", "/projects/fh-ltr/FHLTR-Regular.ttf")
                DownloadLink("FH-LTR 2016 spec (JSON)", "/projects/fh-ltr/fh-ltr-2016-spec.json")
                DownloadLink("FH-LTR 2016 spec (Markdown)", "/projects/fh-ltr/FH_LTR_2016_SPEC.md")
                DownloadLink("FH-LTR font repository on GitHub", FhLtrData.REPO_FONT)
                DownloadLink("NeoticaKeyboard for Android (HoloMarket)", KEYBOARD_ANDROID_URL)
                DownloadLink("NeoticaKeyboard repository", FhLtrData.REPO_KEYBOARD)
                DownloadLink("NeoticaOS repository", FhLtrData.REPO_OS)
            }
        }
        SpanText(
            text = "FH-LTR is a Neotica Systems project. Notebook scans are from the original 2012\u20132016 development pages.",
            modifier = Modifier.fontSize(0.88.cssRem).color(RetroColor.beige)
        )
    }
}

@Composable
private fun DownloadLink(label: String, path: String) {
    Link(
        text = "\u2192  $label",
        path = path,
        modifier = Modifier.fontSize(1.02.cssRem).color(RetroColor.skyBlue)
    )
}

private fun StyleScope.fhFieldStyle() {
    padding(10.px)
    width(100.percent)
    fontFamily("VT323", "monospace")
    fontSize(1.15.cssRem)
    backgroundColor(RetroColor.cream)
    color(RetroColor.navy)
    border(2.px, LineStyle.Solid, RetroColor.navy)
    borderRadius(3.px)
}
