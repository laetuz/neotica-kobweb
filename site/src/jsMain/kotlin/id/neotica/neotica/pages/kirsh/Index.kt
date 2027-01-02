package id.neotica.neotica.pages.kirsh

import androidx.compose.runtime.*
import com.varabyte.kobweb.compose.css.Cursor
import com.varabyte.kobweb.compose.css.FontWeight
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
import com.varabyte.kobweb.core.Page
import com.varabyte.kobweb.core.data.add
import com.varabyte.kobweb.core.init.InitRoute
import com.varabyte.kobweb.core.init.InitRouteContext
import com.varabyte.kobweb.core.layout.Layout
import com.varabyte.kobweb.silk.components.layout.SimpleGrid
import com.varabyte.kobweb.silk.components.layout.numColumns
import com.varabyte.kobweb.silk.components.navigation.Link
import com.varabyte.kobweb.silk.components.text.SpanText
import id.neotica.neotica.components.NeoColor
import id.neotica.neotica.components.fhltr.FhLtrText
import id.neotica.neotica.components.fhltr.ensureFhLtrFont
import id.neotica.neotica.components.fhltr.transliterateFhLtr
import id.neotica.neotica.components.layouts.NeoLayoutData
import id.neotica.neotica.components.retro.RainbowDivider
import id.neotica.neotica.components.retro.RetroColor
import id.neotica.neotica.components.retro.retroBevel
import id.neotica.neotica.components.retro.retroStarfield
import id.neotica.neotica.pages.guides.GuideTable
import id.neotica.neotica.pages.guides.injectHoloMarketSeoHead
import id.neotica.neotica.utils.trackAiPageView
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
import org.jetbrains.compose.web.dom.TextInput

private const val SEO_TITLE = "Kirsh (Kirsa) \u2014 Kulakirsh & Nukirsh in FH-LTR | Neotica Systems"
private const val SEO_DESCRIPTION = "Kirsh (Kirsa) is a constructed Nusantaran language family written in the FH-LTR 2016 abugida, with two living modern registers: Kulakirsh (Kulakirsa) and Nukirsh (Nukirsa). Explore its mythic origin, grammar, sound shifts, dictionary, calendar, and parallel sentences."
private const val OG_IMAGE_URL = "https://neotica.id/projects/kirsh/og-kirsh.png"
private const val OG_IMAGE_ALT = "Kirsh \u2014 Kulakirsh & Nukirsh written in FH-LTR"

private val KIRSH_JSON_LD = """
{
  "@context": "https://schema.org",
  "@type": "CreativeWork",
  "name": "Kirsh",
  "alternateName": ["Kirsa", "Kulakirsh", "Nukirsh"],
  "description": "Kirsh (Kirsa) is a constructed Nusantaran language family written in the FH-LTR 2016 abugida with two living modern registers: Kulakirsh (Kulakirsa) and Nukirsh (Nukirsa).",
  "inLanguage": "kirsh",
  "url": "https://neotica.id/kirsh",
  "author": {
    "@type": "Organization",
    "name": "Neotica Systems"
  },
  "isBasedOn": "https://neotica.id/fh-ltr",
  "sameAs": [
    "https://github.com/neotica-systems/fh-ltr",
    "https://github.com/neotica-systems/NeoticaKeyboard"
  ]
}
""".trimIndent()

@InitRoute
fun initKirshPage(ctx: InitRouteContext) {
    ctx.data.add(NeoLayoutData(SEO_TITLE, "/kirsh"))
}

@Page(routeOverride = "/kirsh")
@Layout(".components.layouts.NeoPageLayout")
@Composable
fun KirshPage() {
    LaunchedEffect(Unit) {
        ensureFhLtrFont()
        injectHoloMarketSeoHead(
            title = SEO_TITLE,
            description = SEO_DESCRIPTION,
            canonicalUrl = "https://neotica.id/kirsh",
            ogType = "article",
            imageUrl = OG_IMAGE_URL,
            imageAlt = OG_IMAGE_ALT,
            siteName = "Neotica Systems",
            jsonLdId = "kirsh-jsonld",
            jsonLdContent = KIRSH_JSON_LD,
        )
        trackAiPageView("/kirsh")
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
            modifier = Modifier.fillMaxWidth().maxWidth(920.px).gap(1.4.cssRem),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            HeroSection()
            RainbowDivider()
            OverviewSection()
            PhonologySection()
            GrammarSection()
            CoreSection()
            DictionarySection()
            ExamplesSection()
            DialogueSection()
            UsageSection()
        }
    }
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
private fun SubHeading(text: String) {
    SpanText(
        text = text,
        modifier = Modifier
            .fillMaxWidth()
            .fontSize(1.3.cssRem)
            .fontWeight(FontWeight.Bold)
            .color(RetroColor.babyBlue)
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
private fun BodyText(text: String, modifier: Modifier = Modifier) {
    SpanText(
        text = text,
        modifier = modifier.fontSize(1.05.cssRem).lineHeight(1.5).color(RetroColor.cream)
    )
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
private fun Chip(label: String, active: Boolean, onClick: () -> Unit) {
    Box(
        modifier = Modifier
            .backgroundColor(if (active) RetroColor.babyBlue else NeoColor.backgroundPrimaryTransparent)
            .border(2.px, LineStyle.Solid, if (active) RetroColor.navy else RetroColor.steelBlue.copy(alpha = 90))
            .borderRadius(4.px)
            .padding(leftRight = 0.65.cssRem, topBottom = 0.25.cssRem)
            .cursor(Cursor.Pointer)
            .onClick { onClick() }
    ) {
        SpanText(
            text = label,
            modifier = Modifier
                .fontSize(0.96.cssRem)
                .fontWeight(FontWeight.Bold)
                .color(if (active) NeoColor.backgroundPrimary else RetroColor.cream)
        )
    }
}

@Composable
private fun Crest(
    label: String,
    word: String,
    accent: Color,
) {
    Column(modifier = Modifier.gap(0.2.cssRem)) {
        SpanText(
            text = label.uppercase(),
            modifier = Modifier.fontSize(0.78.cssRem).fontWeight(FontWeight.Bold).color(RetroColor.skyBlue)
        )
        SpanText(
            text = word,
            modifier = Modifier.fontSize(1.18.cssRem).fontWeight(FontWeight.Bold).color(accent)
        )
        Box(
            modifier = Modifier
                .backgroundColor(RetroColor.cream)
                .border(1.px, LineStyle.Solid, RetroColor.navy)
                .borderRadius(4.px)
                .padding(leftRight = 0.5.cssRem, topBottom = 0.2.cssRem)
        ) {
            FhLtrText(
                text = transliterateFhLtr(word),
                modifier = Modifier.fontSize(1.25.cssRem).color(RetroColor.navy)
            )
        }
    }
}

@Composable
private fun HeroSection() {
    Column(
        modifier = Modifier.fillMaxWidth().gap(0.6.cssRem),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        SpanText(
            text = "NEOTICA SYSTEMS  \u00B7  CONSTRUCTED LANGUAGE",
            modifier = Modifier
                .fontSize(0.92.cssRem)
                .fontWeight(FontWeight.Bold)
                .color(RetroColor.skyBlue)
                .styleModifier { property("letter-spacing", "1.5px") }
        )
        SpanText(
            text = "KIRSH",
            modifier = Modifier
                .fontSize(3.2.cssRem)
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
                .padding(leftRight = 1.3.cssRem, topBottom = 0.4.cssRem)
                .boxShadow(3.px, 3.px, color = Color.rgb(0, 0, 0).copy(alpha = 140))
        ) {
            FhLtrText(
                text = transliterateFhLtr("kirsa"),
                modifier = Modifier.fontSize(2.4.cssRem).color(RetroColor.navy)
            )
        }
        SpanText(
            text = "Two living registers of Kirsh (Kirsa) \u2014 Kulakirsh & Nukirsh \u2014 written in the FH-LTR 2016 abugida (v0.2.1) and designed for FHLTR-Regular.ttf and NeoticaKeyboard.",
            modifier = Modifier
                .fontSize(1.12.cssRem)
                .lineHeight(1.55)
                .color(RetroColor.cream)
                .textAlign(TextAlign.Center)
                .maxWidth(720.px)
        )
        Row(
            modifier = Modifier.gap(0.5.cssRem).flexWrap(FlexWrap.Wrap).margin(top = 0.15.cssRem),
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically
        ) {
            SpanText("Kulakirsh", Modifier.fontSize(0.95.cssRem).fontWeight(FontWeight.Bold).color(RetroColor.cream))
            SpanText("Nukirsh", Modifier.fontSize(0.95.cssRem).fontWeight(FontWeight.Bold).color(RetroColor.cream))
            SpanText("FH-LTR v0.2.1", Modifier.fontSize(0.95.cssRem).fontWeight(FontWeight.Bold).color(RetroColor.cream))
            SpanText("18 core consonants", Modifier.fontSize(0.95.cssRem).fontWeight(FontWeight.Bold).color(RetroColor.cream))
        }
        Row(
            modifier = Modifier.gap(0.65.cssRem).flexWrap(FlexWrap.Wrap).margin(top = 0.15.cssRem),
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Link(
                path = "/fh-ltr",
                modifier = Modifier
                    .retroBevel(RetroColor.babyBlue)
                    .padding(leftRight = 1.1.cssRem, topBottom = 0.45.cssRem)
                    .cursor(Cursor.Pointer)
            ) {
                SpanText(
                    text = "Read FH-LTR history \u2192",
                    modifier = Modifier
                        .fontSize(1.05.cssRem)
                        .fontWeight(FontWeight.Bold)
                        .color(NeoColor.backgroundPrimary)
                        .textDecorationLine(TextDecorationLine.None)
                )
            }
            Link(
                path = KirshData.REPO_KEYBOARD_ANDROID,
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
private fun OverviewSection() {
    Column(modifier = Modifier.fillMaxWidth().gap(0.85.cssRem)) {
        PageHeading("Overview & mythic origin")
        AnswerBox(
            "Kirsh (native FH-LTR endonym: kirsa; Kirsh is the Westernized exonym) is the language of several Nusantaran lineages bound by an ancestral myth: that they are descended from sharks. Much like classical imperial descent myths, their exact homeland, the first carving of the angular FH-LTR script, and the ancient routes that carried Arab, Mandarin, and Nordic traces into their speech are intentionally left shrouded in mystery."
        )
        BodyText("What survives in legend is a three-stage lineage:")
        SimpleGrid(
            numColumns = numColumns(base = 1, md = 3),
            modifier = Modifier.fillMaxWidth().gap(0.85.cssRem)
        ) {
            CardBox(modifier = Modifier.fillMaxWidth()) {
                Column(modifier = Modifier.fillMaxWidth().gap(0.5.cssRem)) {
                    SubHeading("Ancient Kirsh (Kirsa)")
                    BodyText("Said to be the primordial tongue spoken by their shark-like ancestor\u2014the only era in which kirsa itself meant \"shark\" (modern speakers use hiu).")
                }
            }
            CardBox(modifier = Modifier.fillMaxWidth()) {
                Column(modifier = Modifier.fillMaxWidth().gap(0.5.cssRem)) {
                    SubHeading("Kulakirsh (Kulakirsa \u2014 Classic Modern Kirsh)")
                    BodyText("Preserved in quieter countryside and conservative communities. Grounded in Nusantara and Arabic cadence (kula = lineage/clan, echoing kul \"all\"), keeping verbal voice prefixes (ma- / ni-) and noun-first modifiers.")
                }
            }
            CardBox(modifier = Modifier.fillMaxWidth()) {
                Column(modifier = Modifier.fillMaxWidth().gap(0.5.cssRem)) {
                    SubHeading("Nukirsh (Nukirsa \u2014 Urban Kirsh)")
                    BodyText("Spoken in fast-paced city life and modern screens (pirulam). Drops prefixes, flips to adjective-first order (nu + kirsa), and compresses speech by adopting the most efficient roots from every tongue it touches.")
                }
            }
        }
    }
}

@Composable
private fun PhonologySection() {
    Column(modifier = Modifier.fillMaxWidth().gap(0.85.cssRem)) {
        PageHeading("Phonology & FH-LTR orthography")
        AnswerBox(
            "Kirsh uses the 18 core FH-LTR consonants (b c d g h j k l m n ng p r s t v y z) plus f and w in Nukirsh loanwords, with five vowels (a e i o u). Syllables follow (C)V(C): bare consonants serve cleanly as syllable-final codas without a vowel-killer mark."
        )
        CardBox(modifier = Modifier.fillMaxWidth()) {
            Column(modifier = Modifier.fillMaxWidth().gap(0.55.cssRem)) {
                SubHeading("FH-LTR v0.2.1 writing rules")
                BulletList(
                    listOf(
                        "n + g composes automatically into the dedicated c_ng glyph (U+E015): ngazan, bintang, langit, madengar, ting.",
                        "Combining vowel marks (U+E030\u2013U+E034) attach above consonants.",
                        "Vowels never stack: word-initial and hiatus vowels (air, taun, saat, sampai, az, al, ol, arsip) render as full-size independent vowel glyphs (s_a_init\u2013s_u_init).",
                        "Spoken distinction: keep v cleanly voiced ([v]) so the minimal pair vir (river) and sir (sea) stay distinct.",
                        "Every word and sentence on this page is rendered with FHLTR-Regular.ttf using these rules.",
                    )
                )
            }
        }
        SubHeading("Historical sound shifts (PMP -> Kirsh)")
        GuideTable(
            headers = listOf("PMP Source", "Kirsh Reflex", "Example"),
            rows = KirshData.soundShifts.map { listOf(it.source, it.reflex, it.example) },
        )
    }
}

@Composable
private fun GrammarSection() {
    Column(modifier = Modifier.fillMaxWidth().gap(0.85.cssRem)) {
        PageHeading("Grammar contrast: Kulakirsh vs. Nukirsh")
        AnswerBox(
            "Kulakirsh preserves older Austronesian/Arabic grammar: modifiers follow nouns, active verbs take ma-, passives take ni-, and possession is noun + pronoun. Nukirsh streamlines the same ideas for speed: modifiers come first, active verbs are bare stems, passives take di-, and possession is pronoun + noun. Both registers keep SVO word order."
        )
        GuideTable(
            headers = listOf("Feature", "Kulakirsh (Kulakirsa)", "Nukirsh (Nukirsa)"),
            rows = KirshData.grammarRows.map { listOf(it.feature, it.kulakirsh, it.nukirsh) },
        )
    }
}

@Composable
private fun CoreSection() {
    val core = KirshData.entries.filter { it.section == "Core" }
    val timeWords = core.take(4)
    val waterWords = core.drop(4).take(3)
    val particles = core.drop(7)

    Column(modifier = Modifier.fillMaxWidth().gap(0.85.cssRem)) {
        PageHeading("Shared Kirsh core")
        AnswerBox(
            "Both registers share these core anchors, keeping countryside and city speech mutually intelligible: the Time & Depth triad, the Water triad, and core pronouns, particles, and everyday nouns."
        )
        CoreGroup("Time & Depth triad", timeWords)
        CoreGroup("Water triad", waterWords)
        CoreGroup("Pronouns, particles & shared nouns", particles)
    }
}

@Composable
private fun CoreGroup(title: String, entries: List<KirshEntry>) {
    Column(modifier = Modifier.fillMaxWidth().gap(0.5.cssRem)) {
        SubHeading(title)
        SimpleGrid(
            numColumns = numColumns(base = 2, sm = 3, md = 4),
            modifier = Modifier.fillMaxWidth().gap(0.65.cssRem)
        ) {
            entries.forEach { entry ->
                CardBox(modifier = Modifier.fillMaxWidth()) {
                    Column(modifier = Modifier.fillMaxWidth().gap(0.3.cssRem)) {
                        SpanText(
                            text = entry.concept,
                            modifier = Modifier.fontSize(1.02.cssRem).fontWeight(FontWeight.Bold).color(RetroColor.cream)
                        )
                        Row(modifier = Modifier.fillMaxWidth().gap(0.5.cssRem).flexWrap(FlexWrap.Wrap)) {
                            if (entry.isShared) {
                                Crest("Kulakirsh & Nukirsh", entry.kulakirsh, RetroColor.cream)
                            } else {
                                Crest("Kulakirsh", entry.kulakirsh, RetroColor.babyBlue)
                                Crest("Nukirsh", entry.nukirsh, RetroColor.skyBlue)
                            }
                        }
                        if (entry.note.isNotBlank()) {
                            SpanText(
                                text = entry.note,
                                modifier = Modifier.fontSize(0.82.cssRem).lineHeight(1.35).color(RetroColor.beige)
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun DictionarySection() {
    var query by remember { mutableStateOf("") }
    var selectedSection by remember { mutableStateOf("All") }
    val filtered = KirshData.entries.filter { entry ->
        (selectedSection == "All" || entry.section == selectedSection) &&
                (query.isBlank() || listOf(entry.concept, entry.kulakirsh, entry.nukirsh, entry.note)
                    .any { it.contains(query.trim(), ignoreCase = true) })
    }

    Column(modifier = Modifier.fillMaxWidth().gap(0.85.cssRem)) {
        PageHeading("Dictionary")
        AnswerBox(
            "Search the full Kirsh lexicon across both registers. Each entry shows the concept, the Kulakirsh and Nukirsh words, and FH-LTR glyph renderings — shared words are previewed once for both registers. Use the category chips to narrow the list."
        )
        Box(modifier = Modifier.fillMaxWidth()) {
            TextInput(
                value = query,
                attrs = {
                    placeholder("Search concept, Kulakirsh, Nukirsh, or note...")
                    onInput { query = it.value }
                    style { kirshFieldStyle() }
                }
            )
        }
        Row(
            modifier = Modifier.fillMaxWidth().gap(0.35.cssRem).flexWrap(FlexWrap.Wrap),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Chip("All (${KirshData.entries.size})", selectedSection == "All") { selectedSection = "All" }
            KirshData.sections.forEach { section ->
                val count = KirshData.entries.count { it.section == section }
                Chip("$section ($count)", selectedSection == section) { selectedSection = section }
            }
        }
        SpanText(
            text = "Showing ${filtered.size} of ${KirshData.entries.size} entries",
            modifier = Modifier.fontSize(0.9.cssRem).color(RetroColor.skyBlue)
        )
        if (filtered.isEmpty()) {
            AnswerBox("No entries match \"$query\" in $selectedSection.")
        } else {
            Column(modifier = Modifier.fillMaxWidth().gap(0.55.cssRem)) {
                filtered.forEach { entry ->
                    DictionaryEntryCard(entry)
                }
            }
        }
        SubHeading("Numbers (0\u201310)")
        SimpleGrid(
            numColumns = numColumns(base = 2, sm = 3, md = 4),
            modifier = Modifier.fillMaxWidth().gap(0.55.cssRem)
        ) {
            KirshData.numbers.forEach { num ->
                CardBox(modifier = Modifier.fillMaxWidth()) {
                    Column(modifier = Modifier.fillMaxWidth().gap(0.2.cssRem)) {
                        SpanText(
                            text = num.value,
                            modifier = Modifier.fontSize(1.25.cssRem).fontWeight(FontWeight.Bold).color(RetroColor.babyBlue)
                        )
                        Row(modifier = Modifier.fillMaxWidth().gap(0.55.cssRem).flexWrap(FlexWrap.Wrap)) {
                            Crest("Kulakirsh", num.kulakirsh, RetroColor.cream)
                            Crest("Nukirsh", num.nukirsh, RetroColor.cream)
                        }
                    }
                }
            }
        }
        SubHeading("Calendar: Days, Months & Frequency")
        BodyText("Mandarin-numbered maritime calendar shared across Kulakirsh and Nukirsh.")
        SubHeading("Days")
        SimpleGrid(
            numColumns = numColumns(base = 2, sm = 3, md = 4),
            modifier = Modifier.fillMaxWidth().gap(0.55.cssRem)
        ) {
            KirshData.days.forEach { day ->
                CardBox(modifier = Modifier.fillMaxWidth()) {
                    Crest(day.label, day.kirsh, RetroColor.cream)
                }
            }
        }
        SubHeading("Months")
        SimpleGrid(
            numColumns = numColumns(base = 2, sm = 3, md = 4),
            modifier = Modifier.fillMaxWidth().gap(0.55.cssRem)
        ) {
            KirshData.months.forEach { month ->
                CardBox(modifier = Modifier.fillMaxWidth()) {
                    Crest(month.label, month.kirsh, RetroColor.cream)
                }
            }
        }
        SubHeading("Frequency")
        SimpleGrid(
            numColumns = numColumns(base = 1, sm = 2),
            modifier = Modifier.fillMaxWidth().gap(0.55.cssRem)
        ) {
            KirshData.frequencies.forEach { freq ->
                CardBox(modifier = Modifier.fillMaxWidth()) {
                    Column(modifier = Modifier.fillMaxWidth().gap(0.2.cssRem)) {
                        SpanText(
                            text = freq.concept.replaceFirstChar { it.uppercase() },
                            modifier = Modifier.fontSize(1.15.cssRem).fontWeight(FontWeight.Bold).color(RetroColor.babyBlue)
                        )
                        Row(modifier = Modifier.fillMaxWidth().gap(0.55.cssRem).flexWrap(FlexWrap.Wrap)) {
                            Crest("Kulakirsh", freq.kulakirsh, RetroColor.cream)
                            Crest("Nukirsh", freq.nukirsh, RetroColor.cream)
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun DictionaryEntryCard(entry: KirshEntry) {
    CardBox(modifier = Modifier.fillMaxWidth()) {
        Column(modifier = Modifier.fillMaxWidth().gap(0.3.cssRem)) {
            Row(
                modifier = Modifier.fillMaxWidth().gap(0.5.cssRem).flexWrap(FlexWrap.Wrap),
                verticalAlignment = Alignment.CenterVertically
            ) {
                SpanText(
                    text = entry.concept,
                    modifier = Modifier.fontSize(1.08.cssRem).fontWeight(FontWeight.Bold).color(RetroColor.cream)
                )
                SpanText(
                    text = entry.section.uppercase(),
                    modifier = Modifier.fontSize(0.75.cssRem).fontWeight(FontWeight.Bold).color(RetroColor.skyBlue)
                )
            }
            Row(modifier = Modifier.fillMaxWidth().gap(0.85.cssRem).flexWrap(FlexWrap.Wrap)) {
                if (entry.isShared) {
                    Crest("Kulakirsh & Nukirsh", entry.kulakirsh, RetroColor.cream)
                } else {
                    Crest("Kulakirsh", entry.kulakirsh, RetroColor.babyBlue)
                    Crest("Nukirsh", entry.nukirsh, RetroColor.skyBlue)
                }
            }
            if (entry.note.isNotBlank()) {
                SpanText(
                    text = entry.note,
                    modifier = Modifier.fontSize(0.86.cssRem).lineHeight(1.35).color(RetroColor.beige)
                )
            }
        }
    }
}

@Composable
private fun RegisterToggle(register: String, onSelect: (String) -> Unit) {
    Row(
        modifier = Modifier.fillMaxWidth().gap(0.4.cssRem).flexWrap(FlexWrap.Wrap),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Chip("Both", register == "both") { onSelect("both") }
        Chip("Kulakirsh", register == "kulakirsh") { onSelect("kulakirsh") }
        Chip("Nukirsh", register == "nukirsh") { onSelect("nukirsh") }
    }
}

@Composable
private fun SentenceBlock(label: String, sentence: String, accent: Color) {
    Column(modifier = Modifier.fillMaxWidth().gap(0.25.cssRem)) {
        SpanText(
            text = label.uppercase(),
            modifier = Modifier.fontSize(0.8.cssRem).fontWeight(FontWeight.Bold).color(RetroColor.skyBlue)
        )
        SpanText(
            text = sentence,
            modifier = Modifier.fontSize(1.08.cssRem).fontWeight(FontWeight.Bold).color(accent)
        )
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .backgroundColor(RetroColor.cream)
                .border(2.px, LineStyle.Solid, RetroColor.navy)
                .borderRadius(4.px)
                .padding(leftRight = 0.7.cssRem, topBottom = 0.45.cssRem)
        ) {
            FhLtrText(
                text = transliterateFhLtr(sentence),
                modifier = Modifier.fontSize(1.5.cssRem).lineHeight(1.45).color(RetroColor.navy)
            )
        }
    }
}

@Composable
private fun ExamplesSection() {
    var register by remember { mutableStateOf("both") }
    Column(modifier = Modifier.fillMaxWidth().gap(0.85.cssRem)) {
        PageHeading("Canonical parallel sentences")
        AnswerBox(
            "The same nine sentences in both registers, each rendered in Latin Kirsh and in FH-LTR. Switch the register filter to focus on Kulakirsh or Nukirsh, or keep both side by side."
        )
        RegisterToggle(register) { register = it }
        KirshData.examples.forEachIndexed { index, example ->
            CardBox(modifier = Modifier.fillMaxWidth()) {
                Column(modifier = Modifier.fillMaxWidth().gap(0.55.cssRem)) {
                    SpanText(
                        text = "${index + 1}. ${example.title}",
                        modifier = Modifier.fontSize(1.18.cssRem).fontWeight(FontWeight.Bold).color(RetroColor.babyBlue)
                    )
                    BodyText("\u201C${example.english}\u201D")
                    if (register != "nukirsh") {
                        SentenceBlock("Kulakirsh", example.kulakirsh, RetroColor.cream)
                    }
                    if (register != "kulakirsh") {
                        SentenceBlock("Nukirsh", example.nukirsh, RetroColor.cream)
                    }
                }
            }
        }
    }
}

@Composable
private fun DialogueSection() {
    var register by remember { mutableStateOf("both") }
    Column(modifier = Modifier.fillMaxWidth().gap(0.85.cssRem)) {
        PageHeading("Everyday dialogue sample")
        AnswerBox(
            "A short conversation showing how Kulakirsh and Nukirsh sound in everyday use. Both registers are fully typable in NeoticaKeyboard and render in FH-LTR."
        )
        RegisterToggle(register) { register = it }
        KirshData.dialogue.forEach { turn ->
            CardBox(modifier = Modifier.fillMaxWidth()) {
                Column(modifier = Modifier.fillMaxWidth().gap(0.45.cssRem)) {
                    SpanText(
                        text = "Speaker ${turn.speaker}",
                        modifier = Modifier.fontSize(1.05.cssRem).fontWeight(FontWeight.Bold).color(RetroColor.babyBlue)
                    )
                    BodyText("\u201C${turn.english}\u201D")
                    if (register != "nukirsh") {
                        SentenceBlock("Kulakirsh", turn.kulakirsh, RetroColor.cream)
                    }
                    if (register != "kulakirsh") {
                        SentenceBlock("Nukirsh", turn.nukirsh, RetroColor.cream)
                    }
                }
            }
        }
    }
}

@Composable
private fun UsageSection() {
    Column(modifier = Modifier.fillMaxWidth().gap(0.85.cssRem)) {
        PageHeading("How Kirsh uses FH-LTR")
        AnswerBox(
            "Kirsh is engineered around FH-LTR 2016 v0.2.1: its sound system maps cleanly to the 18 core consonants and five vowels, its ng digraph uses c_ng, and its vowel sequences follow the no-stacking rule with full-size initial vowel glyphs. Every word and sentence on this page is displayed through FHLTR-Regular.ttf."
        )
        CardBox(modifier = Modifier.fillMaxWidth()) {
            Column(modifier = Modifier.fillMaxWidth().gap(0.55.cssRem)) {
                SubHeading("Try it on Android")
                BodyText("NeoticaKeyboard lets you type FH-LTR directly on NeoticaOS and Android. Install it from HoloMarket, or read how the script was designed on the FH-LTR history page.")
                Row(
                    modifier = Modifier.fillMaxWidth().gap(0.65.cssRem).flexWrap(FlexWrap.Wrap),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Link(
                        path = KirshData.REPO_KEYBOARD_ANDROID,
                        modifier = Modifier
                            .retroBevel(RetroColor.skyBlue)
                            .padding(leftRight = 1.cssRem, topBottom = 0.4.cssRem)
                            .cursor(Cursor.Pointer)
                    ) {
                        SpanText(
                            text = "\u2B07 Get NeoticaKeyboard for Android",
                            modifier = Modifier
                                .fontSize(1.02.cssRem)
                                .fontWeight(FontWeight.Bold)
                                .color(NeoColor.backgroundPrimary)
                                .textDecorationLine(TextDecorationLine.None)
                        )
                    }
                    Link(
                        path = KirshData.ROUTE_FH_LTR,
                        modifier = Modifier
                            .retroBevel(RetroColor.steelBlue)
                            .padding(leftRight = 1.cssRem, topBottom = 0.4.cssRem)
                            .cursor(Cursor.Pointer)
                    ) {
                        SpanText(
                            text = "Explore FH-LTR \u2192",
                            modifier = Modifier
                                .fontSize(1.02.cssRem)
                                .fontWeight(FontWeight.Bold)
                                .color(NeoColor.backgroundPrimary)
                                .textDecorationLine(TextDecorationLine.None)
                        )
                    }
                }
            }
        }
    }
}

private fun StyleScope.kirshFieldStyle() {
    padding(10.px)
    width(100.percent)
    fontFamily("VT323", "monospace")
    fontSize(1.15.cssRem)
    backgroundColor(RetroColor.cream)
    color(RetroColor.navy)
    border(2.px, LineStyle.Solid, RetroColor.navy)
    borderRadius(3.px)
}
