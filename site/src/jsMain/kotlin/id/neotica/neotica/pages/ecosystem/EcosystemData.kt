package id.neotica.neotica.pages.ecosystem

internal data class EcoLore(
    val division: String,
    val introduced: String,
    val historicalRival: String,
    val archiveCode: String,
    val note: String,
)

internal data class EcoLink(
    val label: String,
    val url: String,
)

internal data class EcoPlatformApp(
    val name: String,
    val category: String,
    val summary: String,
    val linkLabel: String,
    val linkUrl: String,
)

internal data class EcoProduct(
    val id: String,
    val name: String,
    val route: String,
    val category: String,
    val iconUrl: String?,
    val platforms: List<String>,
    val unifiedLogin: Boolean,
    val tagline: String,
    val cardSummary: String,
    val ctaLabel: String,
    val secondaryLinks: List<EcoLink>,
    val lore: EcoLore?,
)

internal data class EcoTimelineItem(
    val year: String,
    val location: String,
    val title: String,
    val summary: String,
)

internal object EcosystemContent {
    const val META_TITLE = "Neotica Ecosystem \u2014 Consumer Software Division"
    const val HERO_EYEBROW = "Neotica Corporation \u00B7 Consumer Division Archive"
    const val HERO_HEADLINE = "Built for Android. Engineered to endure."
    const val HERO_SUBHEADLINE =
        "One vertically integrated suite of software\u2014distribution, messaging, streaming, and system firmware\u2014unified by Neoserver."

    const val NEOSERVER_HEADLINE = "One Neoserver account. Every Neotica service."
    const val NEOSERVER_DESC =
        "A single unified login powered by Neoserver connects your identity seamlessly across HoloMarket, Orpheum, and Neoverse\u2014bridging modern and legacy Android hardware without fragmented credentials."

    const val SEPARATION_NOTICE =
        "The present-day Indonesian B2B entity operates independently and maintains no formal operational ties to the defunct Neotica Corporation consumer division."
    const val FOOTER_NOTICE_PREFIX =
        "\u00A9 2005\u20132015 Neotica Corporation (Palo Alto, CA). Archival Consumer Ecosystem Portal. For enterprise software inquiries, visit "

    const val PLATFORM_HEADLINE = "NeoticaOS & Platform"
    const val PLATFORM_SUBHEADLINE = "Open-source firmware & system software"
    const val NEOTICA_SYSTEMS_DESC =
        "Neotica Systems is the firmware and platform arm of the Neotica ecosystem. It builds NeoticaOS, the preinstalled system apps, emoji and font infrastructure, and the low-level libraries that power the fleet \u2014 all open source on GitHub."
    const val NEOTICAOS_TAGLINE = "Custom AOSP firmware with modern internet, fonts, and apps."
    const val NEOTICAOS_DESC =
        "NeoticaOS rebuilds classic AOSP Donut 1.6 and Froyo 2.2 for the Neotica ecosystem. Both releases ship NeoticaSetup, NeoticaKeyboard, HoloMarket, and Neoverse out of the box, plus a modern root-CA store, modern emoji and FH-LTR fonts, and over-the-air firmware updates through MiniDroid."
    const val NEOTICAOS_PLATFORMS =
        "NeoticaOS 1.6 (Donut) \u00B7 NeoticaOS 2.2 (Froyo) \u00B7 MiniDroid (Android & macOS)"

    val neoticaOsLinks = listOf(
        EcoLink("Releases", "https://github.com/neotica-systems/NeoticaOS/releases"),
        EcoLink("Source", "https://github.com/neotica-systems/NeoticaOS"),
        EcoLink("Neotica Systems on GitHub", "https://github.com/neotica-systems"),
    )

    val products = listOf(
        EcoProduct(
            id = "holomarket",
            name = "HoloMarket",
            route = "/holomarket",
            category = "Distribution",
            iconUrl = "/projects/holomarket/icon.png",
            platforms = listOf("Android (Legacy & Modern)", "Web Directory"),
            unifiedLogin = true,
            tagline = "The independent storefront for every generation of Android.",
            cardSummary = "Browse, install, and manage classic and community Android applications through a lightweight storefront built to bypass modern web friction on vintage hardware.",
            ctaLabel = "Explore HoloMarket",
            secondaryLinks = listOf(
                EcoLink("GitHub", "https://github.com/neotica/HoloMarket")
            ),
            lore = EcoLore(
                division = "Neotica Distribution",
                introduced = "2009",
                historicalRival = "Android Market",
                archiveCode = "NTC-DIST-09",
                note = "Engineered immediately after the Palo Alto relocation as Neotica's proprietary alternative to Android Market."
            )
        ),
        EcoProduct(
            id = "neoverse",
            name = "Neoverse",
            route = "/neoverse",
            category = "Communications",
            iconUrl = "/projects/neoverse-logo.png",
            platforms = listOf("Android (Modern \u2014 Google Play)", "Android (Legacy \u2014 HoloMarket)"),
            unifiedLogin = true,
            tagline = "Direct, real-time messaging across every era of Android.",
            cardSummary = "A fast, focused Android chat application connecting modern handsets and legacy devices on a single unified network, stripped of social clutter.",
            ctaLabel = "Explore Neoverse",
            secondaryLinks = listOf(
                EcoLink("Google Play", "https://play.google.com/store/apps/details?id=id.neotica.neoverse"),
                EcoLink("Neoverse Legacy", "/holomarket/app/id.neotica.neoverse.legacy"),
                EcoLink("GitHub", "https://github.com/neotica/Neoverse"),
            ),
            lore = EcoLore(
                division = "Neotica Communications",
                introduced = "2010",
                historicalRival = "BBM & WhatsApp",
                archiveCode = "NTC-COMM-10",
                note = "Built during the height of mobile instant messaging to combine enterprise-grade reliability with open Android accessibility."
            )
        ),
        EcoProduct(
            id = "orpheum",
            name = "Orpheum",
            route = "/orpheum",
            category = "Media",
            iconUrl = "/projects/orpheum/icon.png",
            platforms = listOf("Android (Legacy)", "Web Player"),
            unifiedLogin = true,
            tagline = "Ultra-lightweight music streaming built for real hardware limits.",
            cardSummary = "Stream audio seamlessly from the web or an ultra-compact Android client engineered to perform smoothly where modern streaming apps fail.",
            ctaLabel = "Explore Orpheum",
            secondaryLinks = listOf(
                EcoLink("GitHub", "https://github.com/laetuz/Orpheum-Legacy")
            ),
            lore = EcoLore(
                division = "Neotica Media",
                introduced = "2011",
                historicalRival = "Spotify",
                archiveCode = "NTC-MED-11",
                note = "Launched during the 2011 mobile streaming wave to deliver low-overhead digital audio on constrained hardware."
            )
        ),
        EcoProduct(
            id = "minidroid",
            name = "MiniDroid",
            route = "/minidroid",
            category = "System Firmware",
            iconUrl = null,
            platforms = listOf("Android 1.6 (Custom ROM)"),
            unifiedLogin = false,
            tagline = "Compact Android firmware deeply integrated with the Neotica Ecosystem.",
            cardSummary = "A stripped-down custom Android distribution designed for speed and minimal footprint, with Neotica's core apps built in.",
            ctaLabel = "Explore MiniDroid",
            secondaryLinks = listOf(
                EcoLink("GitHub", "https://github.com/neotica/MiniDroid")
            ),
            lore = null
        ),
    )

    val platformApps = listOf(
        EcoPlatformApp(
            name = "NeoticaKeyboard",
            category = "Input \u00B7 System app",
            summary = "Neotica Indigo keyboard with the full Emoji 18 catalog on modern Android, a legacy Emoji 17 fallback on older OS versions, and FH-LTR support. Preinstalled in NeoticaOS and available on HoloMarket.",
            linkLabel = "HoloMarket",
            linkUrl = "/holomarket/app/id.neotica.keyboard"
        ),
        EcoPlatformApp(
            name = "NeoticaSetup",
            category = "Onboarding \u00B7 System app",
            summary = "First-boot setup wizard and Neotica Account onboarding, preinstalled in NeoticaOS so a fresh device boots straight into the ecosystem.",
            linkLabel = "GitHub",
            linkUrl = "https://github.com/neotica-systems/NeoticaSetup"
        ),
        EcoPlatformApp(
            name = "NeoticaEmoji",
            category = "Fonts & Emoji \u00B7 Library",
            summary = "Dual-mode Color and Monochrome Emoji 18.0 engine with 1,923 catalog entries, ZWJ sequences, flags, keycaps, and skin tones \u2014 bundled into NeoticaOS and NeoticaKeyboard.",
            linkLabel = "GitHub",
            linkUrl = "https://github.com/neotica-systems/NeoticaEmoji"
        ),
        EcoPlatformApp(
            name = "NeoticaUI",
            category = "Design \u00B7 Shared assets",
            summary = "Shared Neotica UI components, icons, status-bar art, lockscreen layouts, and the FH-LTR typeface used across NeoticaOS releases.",
            linkLabel = "GitHub",
            linkUrl = "https://github.com/neotica-systems/NeoticaUI"
        ),
        EcoPlatformApp(
            name = "NeoticaCore",
            category = "Native core \u00B7 Library",
            summary = "Memory-safe #![no_std] Rust core compiled as an ARMv5TE static library, providing TLS 1.3 primitives, X.509 verification, emoji parsing, and audio resampling for legacy firmware.",
            linkLabel = "GitHub",
            linkUrl = "https://github.com/neotica-systems/NeoticaCore"
        ),
        EcoPlatformApp(
            name = "NeoticaClock",
            category = "Clock \u00B7 In development",
            summary = "A standalone Clock app for the Neotica Retro Ecosystem, ported from AOSP Froyo DeskClock (id.neotica.clock) for classic and modern Android devices.",
            linkLabel = "GitHub",
            linkUrl = "https://github.com/neotica-systems/NeoticaClock"
        ),
    )

    val timeline = listOf(
        EcoTimelineItem(
            year = "2005",
            location = "Jakarta",
            title = "Foundation & Symbian Era",
            summary = "Founded by Joe Kenzo in Jakarta as a mobile software engineering firm focused on Symbian OS utilities and applications."
        ),
        EcoTimelineItem(
            year = "2008\u20132009",
            location = "Palo Alto",
            title = "The Android Pivot",
            summary = "Following the 2008 global financial crisis, Neotica relocated headquarters to Palo Alto and committed exclusively to an integrated Android software ecosystem."
        ),
        EcoTimelineItem(
            year = "2009",
            location = "Palo Alto",
            title = "HoloMarket Debuts",
            summary = "Launched as Neotica's independent application storefront built to compete directly with Android Market across early Android devices."
        ),
        EcoTimelineItem(
            year = "2010",
            location = "Palo Alto",
            title = "Neoverse Launches",
            summary = "Introduced as a dedicated real-time Android instant messenger engineered to rival BBM and WhatsApp."
        ),
        EcoTimelineItem(
            year = "2011",
            location = "Palo Alto",
            title = "Orpheum Enters Digital Audio",
            summary = "Unveiled as Neotica's lightweight music streaming service designed to challenge Spotify on low-spec mobile hardware and constrained networks."
        ),
        EcoTimelineItem(
            year = "2015",
            location = "Palo Alto",
            title = "Dissolution & Asset Liquidation",
            summary = "Following catastrophic financial collapse, Neotica Corporation dissolved. Core patents, implementations, and consumer assets were acquired by Google, Amazon, and Samsung."
        ),
        EcoTimelineItem(
            year = "Present",
            location = "Indonesia",
            title = "B2B Reconstitution & Ecosystem Preservation",
            summary = "Reconstituted in Indonesia as an independent B2B software house (neotica.id), while surviving consumer division services remain accessible through this portal."
        ),
    )
}
