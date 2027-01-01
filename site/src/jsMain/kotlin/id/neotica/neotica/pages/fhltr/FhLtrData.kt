package id.neotica.neotica.pages.fhltr

internal data class FhLtrGlyph(
    val id: String,
    val label: String,
    val name: String,
    val group: String,
    val codepoint: String,
    val combining: Boolean,
    val handDrawn: Boolean,
)

internal object FhLtrData {
    const val REPO_FONT = "https://github.com/neotica-systems/fh-ltr"
    const val REPO_KEYBOARD = "https://github.com/neotica-systems/NeoticaKeyboard"
    const val REPO_OS = "https://github.com/neotica-systems/NeoticaOS"

    val glyphs = listOf(
        FhLtrGlyph("c_b", "B", "Consonant B", "consonants", "U+E001", false, false),
        FhLtrGlyph("c_c", "C", "Consonant C", "consonants", "U+E002", false, false),
        FhLtrGlyph("c_d", "D", "Consonant D", "consonants", "U+E003", false, false),
        FhLtrGlyph("c_f", "F", "Consonant F", "consonants", "U+E004", false, true),
        FhLtrGlyph("c_g", "G", "Consonant G", "consonants", "U+E006", false, false),
        FhLtrGlyph("c_h", "H", "Consonant H", "consonants", "U+E007", false, true),
        FhLtrGlyph("c_j", "J", "Consonant J", "consonants", "U+E008", false, false),
        FhLtrGlyph("c_k", "K", "Consonant K", "consonants", "U+E00A", false, true),
        FhLtrGlyph("c_l", "L", "Consonant L", "consonants", "U+E00B", false, true),
        FhLtrGlyph("c_m", "M", "Consonant M", "consonants", "U+E00C", false, true),
        FhLtrGlyph("c_n", "N", "Consonant N", "consonants", "U+E00D", false, false),
        FhLtrGlyph("c_p", "P", "Consonant P", "consonants", "U+E00E", false, false),
        FhLtrGlyph("c_q", "Q", "Consonant Q", "consonants", "U+E00F", false, true),
        FhLtrGlyph("c_r", "R", "Consonant R", "consonants", "U+E010", false, false),
        FhLtrGlyph("c_s", "S", "Consonant S", "consonants", "U+E011", false, true),
        FhLtrGlyph("c_t", "T", "Consonant T", "consonants", "U+E012", false, true),
        FhLtrGlyph("c_v", "V", "Consonant V", "consonants", "U+E013", false, true),
        FhLtrGlyph("c_w", "W", "Consonant W", "consonants", "U+E014", false, true),
        FhLtrGlyph("c_ng", "NG", "Digraph NG", "consonants", "U+E015", false, false),
        FhLtrGlyph("c_x", "X", "Consonant X", "consonants", "U+E016", false, true),
        FhLtrGlyph("c_y", "Y", "Consonant Y", "consonants", "U+E017", false, false),
        FhLtrGlyph("c_z", "Z", "Consonant Z", "consonants", "U+E018", false, false),
        FhLtrGlyph("v_a", "a", "Vowel A (Δ)", "vowels", "U+E030", true, false),
        FhLtrGlyph("v_e", "e", "Vowel E (\\)", "vowels", "U+E031", true, false),
        FhLtrGlyph("v_i", "i", "Vowel I (.)", "vowels", "U+E032", true, false),
        FhLtrGlyph("v_o", "o", "Vowel O (°)", "vowels", "U+E033", true, false),
        FhLtrGlyph("v_u", "u", "Vowel U (-)", "vowels", "U+E034", true, false),
        FhLtrGlyph("s_o_init", "O", "Initial Vowel O (⊗)", "init_vowels", "U+E000", false, false),
        FhLtrGlyph("s_u_init", "U", "Initial Vowel U (⊥)", "init_vowels", "U+E035", false, false),
        FhLtrGlyph("s_e_init", "E", "Initial Vowel E (▷)", "init_vowels", "U+E036", false, false),
        FhLtrGlyph("s_a_init", "A", "Initial Vowel A (Δ)", "init_vowels", "U+E037", false, false),
        FhLtrGlyph("s_i_init", "I", "Initial Vowel I (Ȯ)", "init_vowels", "U+E038", false, true),
        FhLtrGlyph("p_period", ".", "Period (x)", "punct", "U+E040", false, false),
        FhLtrGlyph("p_comma", ",", "Comma (□)", "punct", "U+E041", false, false),
    )

    val consonants = glyphs.filter { it.group == "consonants" }
    val vowels = glyphs.filter { it.group == "vowels" }
    val initialVowels = glyphs.filter { it.group == "init_vowels" }
    val punctuation = glyphs.filter { it.group == "punct" }
}
