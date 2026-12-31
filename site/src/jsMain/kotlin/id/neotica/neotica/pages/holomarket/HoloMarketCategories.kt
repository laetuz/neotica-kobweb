package id.neotica.neotica.pages.holomarket

import androidx.compose.runtime.Composable
import com.varabyte.kobweb.compose.css.FontWeight
import com.varabyte.kobweb.compose.foundation.layout.Box
import com.varabyte.kobweb.compose.ui.Modifier
import com.varabyte.kobweb.compose.ui.modifiers.*
import com.varabyte.kobweb.silk.components.text.SpanText
import id.neotica.neotica.components.retro.RetroColor
import org.jetbrains.compose.web.css.LineStyle
import org.jetbrains.compose.web.css.cssRem
import org.jetbrains.compose.web.css.px

data class HoloMarketCategory(
    val slug: String,
    val label: String,
    val blurb: String,
)

object HoloMarketCategories {
    const val ROUTE_APPS = "/holomarket/apps"
    const val ROUTE_CATEGORY_PREFIX = "/holomarket/category/"

    val featured = listOf(
        HoloMarketCategory(
            slug = "application",
            label = "Applications",
            blurb = "General Android applications and utilities packaged for legacy Android hardware.",
        ),
        HoloMarketCategory(
            slug = "game",
            label = "Games",
            blurb = "Classic Android games playable on vintage and modern devices alike.",
        ),
    )

    val more = listOf(
        HoloMarketCategory(
            slug = "tools",
            label = "Tools",
            blurb = "Utilities, file managers, and power-user tools for old Android phones.",
        ),
        HoloMarketCategory(
            slug = "personalization",
            label = "Personalization",
            blurb = "Themes, wallpapers, and home screen customization for legacy Android.",
        ),
        HoloMarketCategory(
            slug = "launcher",
            label = "Launchers",
            blurb = "Lightweight home screen replacements built for vintage Android devices.",
        ),
        HoloMarketCategory(
            slug = "live-wallpaper",
            label = "Live Wallpapers",
            blurb = "Animated and live wallpapers to bring your home screen back to life.",
        ),
        HoloMarketCategory(
            slug = "music-and-audio",
            label = "Music & Audio",
            blurb = "Music players, recorders, and audio tools that still run on old Android.",
        ),
        HoloMarketCategory(
            slug = "communication",
            label = "Communication",
            blurb = "Messaging, calling, and social apps compatible with legacy Android.",
        ),
        HoloMarketCategory(
            slug = "productivity",
            label = "Productivity",
            blurb = "Notes, calendars, office, and productivity apps for retro devices.",
        ),
        HoloMarketCategory(
            slug = "browsers",
            label = "Browsers",
            blurb = "Lightweight web browsers for old Android devices and limited hardware.",
        ),
        HoloMarketCategory("arcade", "Arcade", "Arcade-style Android games."),
        HoloMarketCategory("casual", "Casual", "Casual pick-up-and-play Android games."),
        HoloMarketCategory("puzzle", "Puzzle", "Puzzle games for Android."),
        HoloMarketCategory("action", "Action", "Action games for Android."),
        HoloMarketCategory("racing", "Racing", "Racing games for Android."),
        HoloMarketCategory("adventure", "Adventure", "Adventure games for Android."),
        HoloMarketCategory("strategy", "Strategy", "Strategy games for Android."),
        HoloMarketCategory("card", "Card", "Card games for Android."),
        HoloMarketCategory("simulation", "Simulation", "Simulation games for Android."),
        HoloMarketCategory("role-playing", "Role Playing", "Role-playing games for Android."),
        HoloMarketCategory("sports", "Sports", "Sports games and apps for Android."),
        HoloMarketCategory("music", "Music", "Music apps for Android."),
        HoloMarketCategory("utilities", "Utilities", "Android utilities and system tools."),
        HoloMarketCategory("video-players-and-editors", "Video Players & Editors", "Video players and editors for Android."),
    )

    val all: List<HoloMarketCategory> = featured + more

    private val bySlugMap: Map<String, HoloMarketCategory> = all.associateBy { it.slug }

    fun bySlug(slug: String): HoloMarketCategory? = bySlugMap[slug.trim().lowercase()]

    fun labelFor(slug: String): String = bySlug(slug)?.label
        ?: slug.trim().replace('-', ' ').replaceFirstChar { it.uppercase() }

    fun blurbFor(slug: String): String = bySlug(slug)?.blurb
        ?: "Browse ${labelFor(slug).lowercase()} Android apps on HoloMarket."

    fun routeFor(slug: String): String = ROUTE_CATEGORY_PREFIX + slug.trim().lowercase()
}

@Composable
internal fun CategoryTag(label: String, modifier: Modifier = Modifier) {
    Box(
        modifier = modifier
            .backgroundColor(RetroColor.steelBlue.copy(alpha = 60))
            .border(1.px, LineStyle.Solid, RetroColor.skyBlue.copy(alpha = 140))
            .borderRadius(4.px)
            .padding(leftRight = 0.5.cssRem, topBottom = 0.05.cssRem)
    ) {
        SpanText(
            text = label,
            modifier = Modifier.fontSize(0.8.cssRem).fontWeight(FontWeight.Bold).color(RetroColor.cream)
        )
    }
}
