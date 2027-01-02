package id.neotica.neotica.pages.zalan

internal data class ZalanEntry(
    val section: String,
    val concept: String,
    val clazan: String,
    val metrazan: String,
    val note: String = "",
) {
    /** True when both registers use the exact same word, so one FH-LTR preview serves both. */
    val isShared: Boolean
        get() = clazan == metrazan
}

internal data class ZalanNumber(val value: String, val clazan: String, val metrazan: String)

internal data class ZalanExample(
    val title: String,
    val english: String,
    val clazan: String,
    val metrazan: String,
)

internal data class ZalanDialogueTurn(
    val speaker: String,
    val english: String,
    val clazan: String,
    val metrazan: String,
)

internal data class ZalanGrammarRow(val feature: String, val clazan: String, val metrazan: String)

internal data class ZalanShiftRow(val source: String, val reflex: String, val example: String)

internal object ZalanData {
    const val REPO_KEYBOARD_ANDROID = "https://neotica.id/holomarket/app/id.neotica.keyboard"
    const val ROUTE_FH_LTR = "/fh-ltr"

    private fun e(section: String, concept: String, clazan: String, metrazan: String, note: String = "") =
        ZalanEntry(section, concept, clazan, metrazan, note)

    val sections = listOf(
        "Core",
        "Nouns & People",
        "Verbs",
        "Modifiers",
        "Function Words",
        "Pronouns & Greetings",
        "Nature",
        "Body & Family",
        "Urban & Tech",
    )

    val entries: List<ZalanEntry> = listOf(
        // Core: time, water, pronouns & particles
        e("Core", "sun, day", "az", "az", "Clipped from azo (< PMP *qajaw)"),
        e("Core", "midday", "za", "za", "From Arabic zawal (zenith/midday); visual mirror of az"),
        e("Core", "night, dark", "lam", "lam", "Malay/PMP malam + Arabic zalam (darkness)"),
        e("Core", "inside, deep", "dalam", "dalam", "Derived from lam (into the dark/deep)"),
        e("Core", "water (general)", "air", "air", "Malay contact form; showcases a-i hiatus"),
        e("Core", "river", "vir", "vir", "Native Zalan reflex of PMP *wahiR (vair -> vir)"),
        e("Core", "sea", "sir", "sir", "Aligned onto the -ir water paradigm"),
        e("Core", "I", "ku", "ku", "Single-block pronoun (CV)"),
        e("Core", "you", "ko", "ko", "Single-block pronoun (CV)"),
        e("Core", "they, it", "sa", "sa", "Single-block pronoun (CV)"),
        e("Core", "in, at", "di", "di", "Core locative particle"),
        e("Core", "yes", "ya", "ya", "Shared affirmative"),
        e("Core", "star", "bintang", "bintang", "Shared celestial root"),
        e("Core", "sky", "langit", "langit", "Shared celestial root"),
        e("Core", "year, era", "taun", "taun", "a-u hiatus"),
        e("Core", "edge, bank", "tepi", "tepi", "Used with vir and sir"),
        e("Core", "far", "zau", "zau", "Malay jauh with *j -> z (a-u hiatus)"),

        // Nouns & People
        e("Nouns & People", "name", "ngazan", "nem", "PMP *ngajan vs. English name"),
        e("Nouns & People", "book", "kitab", "buk", "Arabic kitab vs. English book"),
        e("Nouns & People", "archive", "kitab / patulisan", "arsip", "Native/Arabic vs. Dutch archief"),
        e("Nouns & People", "town", "bandar", "ton", "Malay/Persian port-town vs. English town"),
        e("Nouns & People", "city", "kota", "siti", "Malay/Sanskrit vs. English city"),
        e("Nouns & People", "house / home", "ruma", "hom", "PMP *Rumaq vs. English home"),
        e("Nouns & People", "road / path", "zalan", "rod", "PMP *zalan vs. English road"),
        e("Nouns & People", "market / shop", "pasar", "mart", "Malay/Persian vs. urban mart"),
        e("Nouns & People", "person / human", "insan", "man", "Arabic insan vs. English man"),
        e("Nouns & People", "friend", "sobat", "pal", "Arabic suhbah vs. English pal"),
        e("Nouns & People", "news / message", "kabar", "ping", "Arabic khabar vs. tech ping (uses c_ng)"),
        e("Nouns & People", "tool / device", "alat", "tul", "Arabic alah vs. English tool"),
        e("Nouns & People", "thing / matter", "hal", "ting", "Arabic hal vs. English thing (uses c_ng)"),
        e("Nouns & People", "everything", "kul hal", "al ting", "Compound quantifier + noun"),

        // Verbs
        e("Verbs", "write (active)", "manulis", "tulis", "ma- prefix vs. bare stem"),
        e("Verbs", "write (passive)", "nitulis", "ditulis", "Older ni- vs. modern di-"),
        e("Verbs", "hear", "madengar", "hir", "PMP *deneR vs. English hear"),
        e("Verbs", "see", "maliat", "si", "PMP *liqat vs. English see (1 block)"),
        e("Verbs", "go / walk", "malako", "go", "PMP *lakaw vs. English go (1 block)"),
        e("Verbs", "come", "madatang", "kam", "Malay datang (uses c_ng) vs. English come"),
        e("Verbs", "say / speak", "makata", "se", "Malay kata vs. English say (1 block)"),
        e("Verbs", "make / build", "mabangun", "mek", "PMP *bangun (uses c_ng) vs. English make"),
        e("Verbs", "know", "matau", "tau", "PMP *taqu (a-u hiatus) vs. bare stem"),
        e("Verbs", "give", "maberi", "giv", "Malay beri vs. English give (uses c_v)"),
        e("Verbs", "take / get", "maambil", "get", "Malay ambil (a-a hiatus) vs. English get"),
        e("Verbs", "eat", "mamakan", "it", "Malay makan vs. English eat (s_i_init + c_t)"),
        e("Verbs", "drink", "maminum", "sip", "Malay minum vs. English sip"),
        e("Verbs", "sleep / rest", "matidur", "nap", "Malay tidur vs. English nap"),
        e("Verbs", "work", "makarja", "jop", "Malay/Sanskrit kerja vs. urban jop"),
        e("Verbs", "like / love", "masuka", "suka / lav", "Malay suka (like) vs. English love (uses c_v)"),
        e("Verbs", "wait", "mananti", "hol", "Malay nanti vs. English hold"),
        e("Verbs", "stop", "mahenti", "holap", "Malay henti vs. English hold up"),
        e("Verbs", "open / close", "mabuka / matutup", "open / klos", "Malay buka/tutup vs. English open/close"),
        e("Verbs", "start / finish", "mamula / matamat", "stat / fin", "Malay/Arabic mula/tamat vs. English start/finish"),
        e("Verbs", "ask / answer", "matanya / mazavab", "tanya / jawab, ans", "Malay tanya / Arabic jawab vs. English ans"),
        e("Verbs", "find / lose", "macari / mahilang", "fen / los", "Malay cari/hilang vs. Metrazan fen/los (uses c_f)"),
        e("Verbs", "help", "matolong", "tolong", "Malay tolong (ma- dropped in Metrazan; uses c_ng)"),
        e("Verbs", "buy / sell", "mabeli / mazual", "bai / sel", "Malay beli/jual (*j -> z) vs. English buy/sell"),
        e("Verbs", "up / down", "atas / bava", "ap / daun", "PMP *bawah (*w -> v) vs. English up/down"),
        e("Verbs", "left / right", "kiri / kanan", "lef / rait", "Malay kiri/kanan vs. English left/right (uses c_f)"),
        e("Verbs", "ahead / front", "depan", "ahed", "Malay depan vs. English ahead"),

        // Modifiers
        e("Modifiers", "new", "baru", "nu", "Malay baru vs. English new"),
        e("Modifiers", "old", "tua", "ol", "PMP *tuqa vs. English old (ol ton, ol taun)"),
        e("Modifiers", "all / every", "kul", "al", "Arabic kull vs. English all ([al] distinct from [ol])"),
        e("Modifiers", "big", "besar", "big", "Malay besar vs. English big"),
        e("Modifiers", "small / child", "kecil", "cil", "Malay kecil vs. clipped cil"),
        e("Modifiers", "good", "baik", "gud", "Malay baik (a-i hiatus) vs. English good"),
        e("Modifiers", "bad", "ruk", "ruk / bad", "Clipped buruk (in Clazan, buruk is stronger, closer to evil)"),
        e("Modifiers", "fast", "lazu", "fes", "PMP *laju (*j -> z) vs. English fast (uses c_f)"),
        e("Modifiers", "slow", "lambat", "slo", "Malay lambat vs. English slow"),
        e("Modifiers", "hot", "panas", "hot", "Malay panas vs. English hot"),
        e("Modifiers", "cold", "dingin", "kol", "Malay dingin (uses c_ng) vs. English cold"),
        e("Modifiers", "near", "kat / dekat", "nir", "Malay dekat / clipped kat vs. English near"),
        e("Modifiers", "bright / lit", "terang", "lit", "Malay terang (uses c_ng) vs. English lit"),
        e("Modifiers", "true / real", "benar", "ril", "Malay benar vs. English real"),

        // Function Words
        e("Function Words", "and", "da", "ye", "Clazan dan clip vs. Metrazan ye (1 block)"),
        e("Function Words", "but", "tapi", "bat", "Malay tapi vs. English but"),
        e("Function Words", "or", "atau", "or", "Malay atau (a-u hiatus) vs. English or"),
        e("Function Words", "because", "sabab", "koz", "Arabic sabab vs. English 'cause (uses c_z)"),
        e("Function Words", "no / not", "tak", "no", "Malay tak vs. English no (1 block)"),
        e("Function Words", "at / in (alt.)", "kat", "di / \u2205", "Malayic dekat -> kat; Metrazan often omits"),
        e("Function Words", "from", "dari", "from", "Malay dari vs. English from (uses c_f)"),
        e("Function Words", "to / for", "ke / untuk", "ke / for", "Shared ke (to); English for (uses c_f)"),
        e("Function Words", "with", "dengan", "wit", "Malay dengan (c_ng) vs. English with (c_w)"),
        e("Function Words", "before / after", "sabelum / sasuda", "blum / suda", "Clipped Malay belum / sudah"),
        e("Function Words", "until", "sampai", "til", "Malay sampai (a-i hiatus) vs. English till"),
        e("Function Words", "this / that", "ini / itu", "ni / tu", "Clipped ini / itu (tu disambiguated from 2 by context)"),
        e("Function Words", "here / there", "sini / sana", "di ni / der", "di ni avoids hir (hear); English there"),
        e("Function Words", "moment / time", "saat", "ni (this)", "Arabic sa'ah (a-a hiatus) vs. clipped ini"),
        e("Function Words", "now", "kini", "nau", "Malay kini vs. English now (a-u hiatus)"),
        e("Function Words", "later", "nanti", "let", "Malay nanti vs. English later"),
        e("Function Words", "what / who", "apa / siapa", "apa, wat / hu", "Shared apa; English what / who"),
        e("Function Words", "where", "di mana", "diman / wer", "Compressed di mana or English where (c_w)"),
        e("Function Words", "when", "bila", "wen", "Malay bila vs. English when (c_w)"),
        e("Function Words", "why", "mangapa", "ngapa / wai", "Clipped mengapa (c_ng) or English why (c_w)"),
        e("Function Words", "how", "bagimana", "giman / hau", "Clipped bagaimana or English how (a-u hiatus)"),

        // Pronouns & Greetings
        e("Pronouns & Greetings", "we (incl. / excl.)", "kita / kami", "ku al", "PMP *kita/*kami vs. Metrazan I + all"),
        e("Pronouns & Greetings", "you (plural)", "kalian", "ko al", "Malay kalian vs. Metrazan you all"),
        e("Pronouns & Greetings", "they", "mereka", "de", "Malay mereka vs. English they (1 block)"),
        e("Pronouns & Greetings", "want", "mau", "wan / mau", "Malay mau (a-u hiatus) vs. English want (c_w)"),
        e("Pronouns & Greetings", "can / able", "bisa", "ken", "Malay bisa vs. English can"),
        e("Pronouns & Greetings", "must / have to", "vazib", "mas", "Arabic wajib (*w -> v, *j -> z) vs. English must"),
        e("Pronouns & Greetings", "need", "perlu", "nid", "Malay perlu vs. English need"),
        e("Pronouns & Greetings", "will (future)", "akan", "wil", "Malay akan vs. English will (c_w)"),
        e("Pronouns & Greetings", "already (past)", "suda", "uda", "Malay sudah vs. clipped urban uda"),
        e("Pronouns & Greetings", "still (ongoing)", "masi", "stil", "Malay masih vs. English still"),
        e("Pronouns & Greetings", "hello / hi", "salam", "hai / halo", "Arabic salam vs. English hi/hello"),
        e("Pronouns & Greetings", "thank you", "sukur", "tengs", "Arabic shukr vs. English thanks (c_ng)"),
        e("Pronouns & Greetings", "sorry", "maap", "sori", "Arabic ma'af vs. English sorry"),
        e("Pronouns & Greetings", "please", "sila", "plis / tolong", "Malay sila vs. English please"),
        e("Pronouns & Greetings", "goodbye", "salama", "siya", "Clipped selamat vs. si + ya (see ya)"),
        e("Pronouns & Greetings", "okay / fine", "baik", "ok / kay", "Malay baik vs. urban ok / kay"),

        // Nature
        e("Nature", "fire", "api", "fay / api", "PMP *hapuy vs. English fire (uses c_f)"),
        e("Nature", "wind", "angin", "win", "Malay angin (uses c_ng) vs. English wind (uses c_w)"),
        e("Nature", "rain", "uzan", "ren", "PMP *quzan (*q -> dropped) vs. English rain"),
        e("Nature", "earth / land", "tana", "geo / lan", "PMP *tanaq vs. Greek geo / English land"),
        e("Nature", "mountain / hill", "gunung", "gunung / hill", "Malay gunung (shared) / English hill"),
        e("Nature", "tree", "kayu", "pon", "PMP *kayu vs. clipped pohon (avoids tri = 3)"),
        e("Nature", "moon", "bulan", "mun", "PMP *bulan vs. English moon"),
        e("Nature", "cloud", "avan", "klod", "PMP *awan (*w -> v) vs. English cloud"),
        e("Nature", "stone / rock", "batu", "rok", "PMP *batu vs. English rock"),

        // Body & Family
        e("Body & Family", "head", "kapala", "hed", "Malay/Sanskrit kepala vs. English head"),
        e("Body & Family", "eye", "mata", "mata / ay", "PMP *mata (shared) / English eye"),
        e("Body & Family", "hand", "tangan", "tangan", "Shared Malay tangan (uses c_ng)"),
        e("Body & Family", "foot", "kaki", "fut", "Malay kaki vs. English foot (uses c_f)"),
        e("Body & Family", "heart", "ati", "hart", "PMP *qatay vs. English heart"),
        e("Body & Family", "feel", "marasa", "fil", "Malay rasa vs. English feel (uses c_f)"),
        e("Body & Family", "mind", "akal", "akal", "Shared Arabic 'aql"),
        e("Body & Family", "voice / sound", "suara", "vois / son", "Malay/Sanskrit suara vs. English voice / sound"),
        e("Body & Family", "mother", "uma", "ma", "Arabic/Nusantara uma vs. clipped ma (1 block)"),
        e("Body & Family", "father", "aba", "pa", "Arabic/Nusantara aba vs. clipped pa (1 block)"),
        e("Body & Family", "child", "anak", "cil", "Malay anak vs. Metrazan cil (shared with small)"),
        e("Body & Family", "leader / boss", "imam", "bos", "Arabic imam vs. English boss"),
        e("Body & Family", "teacher / expert", "guru", "pro", "Sanskrit/Malay guru vs. urban pro"),

        // Urban & Tech
        e("Urban & Tech", "money", "uang", "kes", "Malay uang (u-a hiatus, c_ng) vs. English cash"),
        e("Urban & Tech", "door / gate", "pintu", "dor", "Malay pintu vs. English door"),
        e("Urban & Tech", "room", "bilik", "rum", "Malay bilik vs. English room"),
        e("Urban & Tech", "glyph / letter", "hurup", "glip", "Arabic huruf vs. English glyph"),
        e("Urban & Tech", "paper / screen", "kertas", "skrin", "Arabic qirtas vs. English screen"),
        e("Urban & Tech", "signal / network", "isyarat", "net", "Arabic isharah vs. English net"),
        e("Urban & Tech", "memory", "ingat", "mem", "Malay ingat (uses c_ng) vs. urban mem"),
        e("Urban & Tech", "power / energy", "daya", "pau", "Malay daya vs. clipped power (a-u hiatus)"),
    )

    val numbers = listOf(
        ZalanNumber("0", "kosong", "nol"),
        ZalanNumber("1", "satu", "van"),
        ZalanNumber("2", "dua", "tu"),
        ZalanNumber("3", "tiga", "tri"),
        ZalanNumber("4", "ampat", "por"),
        ZalanNumber("5", "lima", "lim"),
        ZalanNumber("6", "anam", "sik"),
        ZalanNumber("7", "tuzu", "sev"),
        ZalanNumber("8", "lapan", "et"),
        ZalanNumber("9", "sembilan", "nain"),
        ZalanNumber("10", "sepulu", "ten"),
    )

    val examples = listOf(
        ZalanExample(
            title = "Writing a new name in the archive / book",
            english = "I am writing a new name in the book.",
            clazan = "ku manulis ngazan baru dalam kitab.",
            metrazan = "ku tulis nu nem di arsip.",
        ),
        ZalanExample(
            title = "Stars in the sky written in the old era",
            english = "The stars in the sky were written in the old era.",
            clazan = "bintang di langit nitulis kat taun tua.",
            metrazan = "bintang langit ditulis ol taun.",
        ),
        ZalanExample(
            title = "Hearing the sea, seeing a new day",
            english = "Hearing the sea, and I see a new day.",
            clazan = "ko madengar sir, da ku maliat az baru.",
            metrazan = "ko hir sir, ye ku si nu az.",
        ),
        ZalanExample(
            title = "Walking by the river from midday until dark",
            english = "At midday, I walk the river bank until night.",
            clazan = "di saat za, ku malako tepi vir sampai lam.",
            metrazan = "za ni, ku go tepi vir til lam.",
        ),
        ZalanExample(
            title = "Seeing everything in the old town",
            english = "I see everything in the old town.",
            clazan = "ku maliat kul hal kat bandar tua.",
            metrazan = "ku si al ting di ol ton.",
        ),
        ZalanExample(
            title = "Waiting for a friend at the market because night is coming",
            english = "I wait for a friend at the market, because night is coming.",
            clazan = "ku mananti sobat kat pasar, sabab lam madatang.",
            metrazan = "ku hol pal di mart, koz lam kam.",
        ),
        ZalanExample(
            title = "Building a good house near the river, not far from town",
            english = "They build a good house near the river, not far from town.",
            clazan = "sa mabangun ruma baik dekat vir, tak zau kat bandar.",
            metrazan = "sa mek gud hom nir vir, no zau di ton.",
        ),
        ZalanExample(
            title = "Rain coming to the city; open the door and come inside",
            english = "Rain is coming to the city; open the door and come inside the house.",
            clazan = "uzan madatang kat kota, mabuka pintu da madatang dalam ruma.",
            metrazan = "ren kam di siti, open dor ye kam dalam hom.",
        ),
        ZalanExample(
            title = "The voice of the wind and the light of the moon in the dark",
            english = "The voice of the wind and the light of the moon in the dark.",
            clazan = "suara angin da terang bulan dalam lam.",
            metrazan = "vois win ye lit mun dalam lam.",
        ),
    )

    val dialogue = listOf(
        ZalanDialogueTurn(
            speaker = "A",
            english = "Hi, where are you going now?",
            clazan = "salam, ko mau malako di mana kini.",
            metrazan = "hai, ko wan go wer nau.",
        ),
        ZalanDialogueTurn(
            speaker = "B",
            english = "I want to go to the market with my friend, after that eat.",
            clazan = "ku mau malako ke pasar dengan sobat ku, sasuda itu mamakan.",
            metrazan = "ku wan go ke mart wit ku pal, suda tu it.",
        ),
        ZalanDialogueTurn(
            speaker = "A",
            english = "Okay, hold on, I want to come.",
            clazan = "baik, mananti saat, ku mau madatang.",
            metrazan = "ok, holap, ku wan kam.",
        ),
        ZalanDialogueTurn(
            speaker = "B",
            english = "Thanks, we go fast before rain.",
            clazan = "sukur, kita malako lazu sabelum uzan.",
            metrazan = "tengs, ku al go fes blum ren.",
        ),
    )

    val grammarRows = listOf(
        ZalanGrammarRow("Modifier order", "Noun + Adjective (ngazan baru, taun tua)", "Adjective + Noun (nu nem, ol taun, ol ton)"),
        ZalanGrammarRow("Active voice", "Prefix ma- (manulis, madengar, maliat, malako)", "Bare verb stem (tulis, hir, si, go)"),
        ZalanGrammarRow("Passive voice", "Prefix ni- (nitulis)", "Prefix di- (ditulis)"),
        ZalanGrammarRow(
            "Locative prepositions",
            "di (in/at), kat (at/in, avoids double di), dalam (inside/deep)",
            "di (in/at), often omitted in rapid phrases (bintang langit, za ni)",
        ),
        ZalanGrammarRow("Possession", "Noun + Pronoun (ruma ku, kitab ko)", "Pronoun + Noun (ku hom, ko buk)"),
        ZalanGrammarRow("Word order", "SVO", "SVO"),
    )

    val soundShifts = listOf(
        ZalanShiftRow("PMP *q", "\u2205 (dropped)", "*qajaw -> azo -> az (sun/day); *taqun -> taun (year); *Rumaq -> ruma (house)"),
        ZalanShiftRow("PMP *w", "v", "*wahiR -> vair -> vir (river)"),
        ZalanShiftRow("PMP *j, *z", "z", "*ngajan -> ngazan (name); *laju -> lazu (fast); *tujuq -> tuzu (seven)"),
        ZalanShiftRow("PMP *ng", "ng", "*langit -> langit (sky); *bangun -> mabangun (build)"),
        ZalanShiftRow("PMP *-aw", "-o", "*lakaw -> malako (walk/go); *qajaw -> azo -> az"),
    )
}
