package id.neotica.neotica.pages.holomarket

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
import com.varabyte.kobweb.core.rememberPageContext
import com.varabyte.kobweb.silk.components.graphics.Image
import com.varabyte.kobweb.silk.components.navigation.Link
import com.varabyte.kobweb.silk.components.text.SpanText
import com.varabyte.kobweb.silk.style.breakpoint.Breakpoint
import com.varabyte.kobweb.silk.style.breakpoint.displayIfAtLeast
import com.varabyte.kobweb.silk.style.breakpoint.displayUntil
import id.neotica.neotica.components.NeoColor
import id.neotica.neotica.components.icons.NeoIcons
import id.neotica.neotica.components.layouts.NeoLayoutData
import id.neotica.neotica.components.retro.RainbowDivider
import id.neotica.neotica.components.retro.RetroColor
import id.neotica.neotica.components.retro.retroStarfield
import id.neotica.neotica.components.retro.retroBevel
import id.neotica.neotica.pages.guides.HoloMarketGuideInfo
import id.neotica.neotica.pages.guides.injectHoloMarketSeoHead
import id.neotica.neotica.utils.Constants
import id.neotica.neotica.utils.encodeQueryComponent
import id.neotica.neotica.utils.trackAiDownload
import id.neotica.neotica.utils.trackAiPageView
import kotlinx.browser.window
import kotlinx.coroutines.await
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
import org.jetbrains.compose.web.dom.Button
import org.jetbrains.compose.web.dom.TextInput

private const val PAGE_LIMIT = 12
private const val PROMO_DISMISSED_KEY = "neotica:holoMarketPromoDismissed"

@InitRoute
fun initAppsPage(ctx: InitRouteContext) {
    ctx.data.add(NeoLayoutData("HoloMarket \u2014 Browse All Android Apps | Neotica"))
}

@Page
@Layout(".components.layouts.NeoPageLayout")
@Composable
fun HoloMarketAppsPage() {
    LaunchedEffect(Unit) {
        val description = "Browse the HoloMarket catalog of Android apps, games, and tools by category."
        val jsonLd = """
            {
              "@context": "https://schema.org",
              "@type": "CollectionPage",
              "name": "HoloMarket \u2014 Browse All Android Apps",
              "description": "$description",
              "url": "https://neotica.id/holomarket/apps",
              "isPartOf": {
                "@type": "WebSite",
                "name": "Neotica",
                "url": "https://neotica.id"
              },
              "breadcrumb": {
                "@type": "BreadcrumbList",
                "itemListElement": [
                  {
                    "@type": "ListItem",
                    "position": 1,
                    "name": "Home",
                    "item": "https://neotica.id/"
                  },
                  {
                    "@type": "ListItem",
                    "position": 2,
                    "name": "HoloMarket",
                    "item": "https://neotica.id/holomarket"
                  },
                  {
                    "@type": "ListItem",
                    "position": 3,
                    "name": "All Apps",
                    "item": "https://neotica.id/holomarket/apps"
                  }
                ]
              }
            }
        """.trimIndent()
        injectHoloMarketSeoHead(
            title = "HoloMarket \u2014 Browse All Android Apps | Neotica",
            description = description,
            canonicalUrl = "https://neotica.id/holomarket/apps",
            ogType = "website",
            jsonLdId = "holomarket-apps-jsonld",
            jsonLdContent = jsonLd,
        )
        trackAiPageView("/holomarket/apps")
    }
    HoloMarketAppBrowser()
}

/**
 * Shared catalog browser used by both `/holomarket/apps` and `/holomarket/category/{slug}`.
 * When [categoryRoutes] is true, selecting a category changes the path to its dedicated category
 * page; otherwise the category is tracked as a `?category=` query parameter.
 */
@Composable
internal fun HoloMarketAppBrowser(
    fixedCategory: HoloMarketCategory? = null,
    categoryRoutes: Boolean = fixedCategory != null,
) {
    val ctx = rememberPageContext()
    val initialSlug = fixedCategory?.slug
        ?: ctx.route.queryParams["category"]?.trim()?.lowercase()?.takeIf { it.isNotBlank() }
    var activeSlug by remember { mutableStateOf(initialSlug) }
    var showMore by remember { mutableStateOf(false) }
    val activeCategory = activeSlug?.let { slug ->
        HoloMarketCategories.bySlug(slug)
            ?: HoloMarketCategory(slug, HoloMarketCategories.labelFor(slug), HoloMarketCategories.blurbFor(slug))
    }

    val initialPage = ctx.route.queryParams["page"]?.toIntOrNull()?.coerceAtLeast(1) ?: 1
    val initialSearch = ctx.route.queryParams["search"] ?: ""
    var page by remember { mutableStateOf(initialPage) }
    var searchInput by remember { mutableStateOf(initialSearch) }
    var appliedSearch by remember { mutableStateOf(initialSearch) }
    var retryTick by remember { mutableStateOf(0) }

    var items by remember { mutableStateOf<List<PublicFeedItem>>(emptyList()) }
    var totalPages by remember { mutableStateOf(1) }
    var totalItems by remember { mutableStateOf(0L) }
    var isLoading by remember { mutableStateOf(true) }
    var errorMessage by remember { mutableStateOf<String?>(null) }

    fun selectCategory(slug: String?) {
        if (slug == activeSlug) return
        activeSlug = slug
        page = 1
    }

    LaunchedEffect(page, appliedSearch, activeSlug, retryTick) {
        isLoading = true
        errorMessage = null
        val path = if (categoryRoutes) {
            activeSlug?.let { HoloMarketCategories.routeFor(it) } ?: HoloMarketCategories.ROUTE_APPS
        } else {
            HoloMarketCategories.ROUTE_APPS
        }
        val targetUrl = buildBrowserUrl(
            path = path,
            categorySlug = activeSlug,
            search = appliedSearch,
            page = page,
            includeCategoryQuery = !categoryRoutes,
        )
        if (window.location.pathname + window.location.search != targetUrl) {
            window.history.pushState(null, "", targetUrl)
        }
        try {
            val searchQuery = appliedSearch.trim().let { if (it.isBlank()) "" else "&search=${encodeQueryComponent(it)}" }
            val categoryQuery = activeSlug?.takeIf { it.isNotBlank() }
                ?.let { "&category=${encodeQueryComponent(it)}" } ?: ""
            val url = "${Constants.PUBLIC_API_URL}/feed?page=$page&limit=$PAGE_LIMIT$searchQuery$categoryQuery"
            val response = window.fetch(url).await()
            when {
                response.ok -> {
                    val body = response.text().await()
                    try {
                        val feed = publicApiJson.decodeFromString<PublicFeedResponse>(body)
                        items = feed.data
                        totalPages = feed.totalPages.coerceAtLeast(1)
                        totalItems = feed.totalItems
                    } catch (e: Throwable) {
                        console.error("Failed to parse feed response: ${e.message}", e)
                        errorMessage = "Failed to parse apps response: ${e.message ?: "invalid JSON"}"
                    }
                }
                response.status.toInt() == 429 -> {
                    val seconds = response.headers.get("Retry-After")?.toIntOrNull() ?: 60
                    errorMessage = "Too many requests. Please try again in $seconds seconds."
                }
                else -> errorMessage = "Failed to load apps (HTTP ${response.status})."
            }
        } catch (e: Throwable) {
            console.error("Failed to load feed: ${e.message}", e)
            errorMessage = "Network error. Please try again."
        }
        isLoading = false
    }

    val activeLabel = activeCategory?.label
    val showLongTail = showMore || (activeSlug != null && HoloMarketCategories.more.any { it.slug == activeSlug })

    Column(
        modifier = Modifier
            .retroStarfield()
            .fillMaxSize()
            .padding(leftRight = 1.cssRem, topBottom = 0.85.cssRem)
            .overflow(Overflow.Auto)
            .gap(0.85.cssRem)
            .fontFamily("VT323", "monospace"),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Column(
            modifier = Modifier.fillMaxWidth().gap(0.25.cssRem),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            SpanText(
                text = if (activeLabel != null) "\u2726  $activeLabel  \u2726" else "\u2726  All Apps  \u2726",
                modifier = Modifier
                    .fontSize(2.2.cssRem)
                    .fontWeight(FontWeight.Bold)
                    .color(RetroColor.babyBlue)
                    .textAlign(TextAlign.Center)
                    .textShadow(3.px, 3.px, color = RetroColor.navy.copy(alpha = 200))
            )
            SpanText(
                text = when {
                    totalItems > 0 && activeLabel != null -> "$totalItems apps in $activeLabel"
                    totalItems > 0 -> "$totalItems apps in the catalog"
                    activeLabel != null -> "Browse $activeLabel apps on HoloMarket"
                    else -> "Browse the HoloMarket catalog"
                },
                modifier = Modifier.fontSize(1.05.cssRem).color(RetroColor.cream).textAlign(TextAlign.Center)
            )
        }

        RainbowDivider()

        Row(
            modifier = Modifier.fillMaxWidth().maxWidth(760.px).gap(0.65.cssRem).flexWrap(FlexWrap.Wrap),
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Link(
                path = "/holomarket",
                modifier = Modifier
                    .retroBevel(RetroColor.steelBlue)
                    .padding(leftRight = 1.cssRem, topBottom = 0.4.cssRem)
                    .cursor(Cursor.Pointer)
            ) {
                SpanText(
                    text = "\uD83C\uDFE0  HoloMarket home",
                    modifier = Modifier
                        .fontSize(1.05.cssRem)
                        .fontWeight(FontWeight.Bold)
                        .color(NeoColor.backgroundPrimary)
                        .textDecorationLine(TextDecorationLine.None)
                )
            }
            Link(
                path = "/holomarket/upload",
                modifier = Modifier
                    .retroBevel(RetroColor.babyBlue)
                    .padding(leftRight = 1.cssRem, topBottom = 0.4.cssRem)
                    .cursor(Cursor.Pointer)
            ) {
                SpanText(
                    text = "\u2B06  Submit app",
                    modifier = Modifier
                        .fontSize(1.05.cssRem)
                        .fontWeight(FontWeight.Bold)
                        .color(NeoColor.backgroundPrimary)
                        .textDecorationLine(TextDecorationLine.None)
                )
            }
            Link(
                path = Constants.DISCORD_INVITE_URL,
                modifier = Modifier
                    .retroBevel(RetroColor.skyBlue)
                    .padding(leftRight = 0.9.cssRem, topBottom = 0.4.cssRem)
                    .cursor(Cursor.Pointer)
                    .displayIfAtLeast(Breakpoint.MD)
            ) {
                Row(
                    modifier = Modifier.gap(0.4.cssRem),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Image(
                        src = NeoIcons.DISCORD,
                        height = 18
                    )
                    SpanText(
                        text = "Join Discord",
                        modifier = Modifier
                            .fontSize(1.05.cssRem)
                            .fontWeight(FontWeight.Bold)
                            .color(NeoColor.backgroundPrimary)
                            .textDecorationLine(TextDecorationLine.None)
                    )
                }
            }
        }

        Row(
            modifier = Modifier.fillMaxWidth().maxWidth(760.px).gap(0.5.cssRem),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(modifier = Modifier.weight(1f)) {
                TextInput(
                    value = searchInput,
                    attrs = {
                        placeholder("Search apps...")
                        onInput { searchInput = it.value }
                        style { retroFieldStyle() }
                    }
                )
            }
            Box(
                modifier = Modifier
                    .retroBevel(RetroColor.babyBlue)
                    .padding(leftRight = 1.cssRem, topBottom = 0.6.cssRem)
                    .cursor(Cursor.Pointer)
                    .onClick {
                        appliedSearch = searchInput
                        page = 1
                    }
            ) {
                SpanText(
                    text = "Search",
                    modifier = Modifier.fontSize(1.05.cssRem).fontWeight(FontWeight.Bold).color(NeoColor.backgroundPrimary)
                )
            }
        }

        HoloMarketApkPromo()

        Row(
            modifier = Modifier.fillMaxWidth().maxWidth(760.px).gap(0.35.cssRem).flexWrap(FlexWrap.Wrap),
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically
        ) {
            CategoryChip(label = "All", active = activeSlug == null, onClick = { selectCategory(null) })
            HoloMarketCategories.featured.forEach { cat ->
                CategoryChip(
                    label = cat.label,
                    active = activeSlug == cat.slug,
                    onClick = { selectCategory(cat.slug) }
                )
            }
            if (showLongTail) {
                HoloMarketCategories.more.forEach { cat ->
                    CategoryChip(
                        label = cat.label,
                        active = activeSlug == cat.slug,
                        onClick = { selectCategory(cat.slug) }
                    )
                }
            }
            CategoryChip(
                label = if (showMore) "Less \u25B4" else "More \u25BE",
                active = false,
                onClick = { showMore = !showMore }
            )
        }

        when {
            isLoading -> SpanText(
                text = "Loading apps...",
                modifier = Modifier.fontSize(1.4.cssRem).color(RetroColor.cyan)
            )
            errorMessage != null -> Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier.gap(0.6.cssRem)
            ) {
                SpanText(
                    text = errorMessage!!,
                    modifier = Modifier.fontSize(1.3.cssRem).color(NeoColor.negativePrimary).textAlign(TextAlign.Center)
                )
                Box(
                    modifier = Modifier
                        .retroBevel(RetroColor.babyBlue)
                        .padding(leftRight = 1.2.cssRem, topBottom = 0.5.cssRem)
                        .cursor(Cursor.Pointer)
                        .onClick { retryTick++ }
                ) {
                    SpanText("TRY AGAIN", Modifier.fontSize(1.05.cssRem).fontWeight(FontWeight.Bold).color(NeoColor.backgroundPrimary))
                }
            }
            items.isEmpty() -> SpanText(
                text = if (activeLabel != null) "No apps found in $activeLabel." else "No apps found.",
                modifier = Modifier.fontSize(1.3.cssRem).color(RetroColor.cream).textAlign(TextAlign.Center)
            )
        }

        if (items.isNotEmpty()) {
            Column(
                modifier = Modifier.fillMaxWidth().maxWidth(760.px).gap(0.45.cssRem)
            ) {
                items.forEach { item -> AppListRow(item) }
            }
        }

        if (!isLoading && errorMessage == null && items.isNotEmpty()) {
            PaginationFooter(page, totalPages) { newPage -> page = newPage }
        }

        Link(
            path = Constants.DISCORD_INVITE_URL,
            modifier = Modifier
                .displayUntil(Breakpoint.MD)
                .retroBevel(RetroColor.skyBlue)
                .padding(leftRight = 1.1.cssRem, topBottom = 0.45.cssRem)
                .cursor(Cursor.Pointer)
        ) {
            Row(
                modifier = Modifier.gap(0.45.cssRem),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Image(
                    src = NeoIcons.DISCORD,
                    height = 18
                )
                SpanText(
                    text = "Join the Neotica Discord community",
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

private fun buildBrowserUrl(
    path: String,
    categorySlug: String?,
    search: String,
    page: Int,
    includeCategoryQuery: Boolean,
): String {
    val params = buildList {
        if (includeCategoryQuery && !categorySlug.isNullOrBlank()) {
            add("category=${encodeQueryComponent(categorySlug)}")
        }
        if (search.isNotBlank()) add("search=${encodeQueryComponent(search.trim())}")
        if (page > 1) add("page=$page")
    }
    return if (params.isEmpty()) path else "$path?${params.joinToString("&")}"
}

@Composable
private fun HoloMarketApkPromo() {
    var dismissed by remember {
        mutableStateOf(
            try {
                window.localStorage.getItem(PROMO_DISMISSED_KEY) == "true"
            } catch (e: Throwable) {
                false
            }
        )
    }
    if (dismissed) return

    var latestVersion by remember { mutableStateOf(HoloMarketGuideInfo.LATEST_VERSION) }
    var downloadUrl by remember { mutableStateOf(HoloMarketGuideInfo.LATEST_APK_URL) }
    var iconUrl by remember { mutableStateOf("https://neotica.id/projects/holomarket/icon.png") }

    LaunchedEffect(Unit) {
        try {
            val response = window.fetch("${Constants.PUBLIC_API_URL}/holomarket/latest").await()
            if (response.ok) {
                val release = publicApiJson.decodeFromString<HoloMarketLatest>(response.text().await())
                release.versionName.takeIf { it.isNotBlank() }?.let { latestVersion = it }
                resolvePublicUrl(release.fileUrl)?.let { downloadUrl = it }
                resolvePublicUrl(release.iconUrl)?.let { iconUrl = it }
            }
        } catch (e: Throwable) {
            console.error("Failed to fetch latest HoloMarket release: ${e.message}", e)
        }
    }

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .maxWidth(760.px)
            .backgroundColor(RetroColor.navy.copy(alpha = 190))
            .border(2.px, LineStyle.Solid, RetroColor.royalBlue)
            .borderRadius(4.px)
            .padding(leftRight = 0.8.cssRem, topBottom = 0.55.cssRem)
            .boxShadow(3.px, 3.px, color = Color.rgb(0, 0, 0).copy(alpha = 120))
    ) {
        Row(
            modifier = Modifier.fillMaxWidth().gap(0.65.cssRem).flexWrap(FlexWrap.Wrap),
            verticalAlignment = Alignment.CenterVertically
        ) {
            AppIcon(iconUrl = iconUrl, size = 40)
            Column(
                modifier = Modifier.weight(1f).minWidth(190.px).gap(0.05.cssRem)
            ) {
                SpanText(
                    text = "\u2726 Official app \u00B7 HoloMarket APK",
                    modifier = Modifier
                        .fontSize(1.05.cssRem)
                        .fontWeight(FontWeight.Bold)
                        .color(RetroColor.babyBlue)
                )
                SpanText(
                    text = "v$latestVersion \u00B7 Android 1.5+ \u00B7 Free & open source",
                    modifier = Modifier.fontSize(0.9.cssRem).color(RetroColor.cream)
                )
            }
            Row(
                modifier = Modifier.gap(0.45.cssRem).flexWrap(FlexWrap.Wrap),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Link(
                    path = downloadUrl,
                    modifier = Modifier
                        .retroBevel(RetroColor.royalBlue)
                        .padding(leftRight = 0.9.cssRem, topBottom = 0.35.cssRem)
                        .cursor(Cursor.Pointer)
                        .onClick { trackAiDownload(downloadUrl, "/holomarket/apps") }
                ) {
                    SpanText(
                        text = "\u2B07 Get HoloMarket APK",
                        modifier = Modifier
                            .fontSize(1.cssRem)
                            .fontWeight(FontWeight.Bold)
                            .color(RetroColor.cream)
                            .textDecorationLine(TextDecorationLine.None)
                    )
                }
                Link(
                    path = HoloMarketGuideInfo.ROUTE_HOW_TO_INSTALL,
                    modifier = Modifier
                        .fontSize(0.9.cssRem)
                        .color(RetroColor.skyBlue)
                        .textDecorationLine(TextDecorationLine.Underline)
                ) {
                    SpanText(
                        text = "How to install",
                        modifier = Modifier
                            .fontSize(0.9.cssRem)
                            .color(RetroColor.skyBlue)
                            .textDecorationLine(TextDecorationLine.Underline)
                    )
                }
                Box(
                    modifier = Modifier
                        .padding(leftRight = 0.2.cssRem, topBottom = 0.1.cssRem)
                        .cursor(Cursor.Pointer)
                        .onClick {
                            dismissed = true
                            try {
                                window.localStorage.setItem(PROMO_DISMISSED_KEY, "true")
                            } catch (e: Throwable) {
                                console.warn("Unable to persist promo dismissal: ${e.message}")
                            }
                        }
                ) {
                    SpanText(
                        text = "\u2715",
                        modifier = Modifier
                            .fontSize(0.95.cssRem)
                            .fontWeight(FontWeight.Bold)
                            .color(RetroColor.cream)
                    )
                }
            }
        }
    }
}

@Composable
private fun CategoryChip(label: String, active: Boolean, onClick: () -> Unit) {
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
                .fontSize(0.95.cssRem)
                .fontWeight(FontWeight.Bold)
                .color(if (active) NeoColor.backgroundPrimary else RetroColor.cream)
        )
    }
}

@Composable
private fun AppListRow(item: PublicFeedItem) {
    val detailPath = "/holomarket/app/${item.packageName}"

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .backgroundColor(NeoColor.backgroundPrimaryTransparent)
            .border(2.px, LineStyle.Solid, RetroColor.steelBlue.copy(alpha = 90))
            .borderRadius(4.px)
            .padding(top = 0.45.cssRem, right = 0.7.cssRem, bottom = 0.45.cssRem, left = 0.6.cssRem)
            .gap(0.75.cssRem)
            .boxShadow(2.px, 2.px, color = Color.rgb(0, 0, 0).copy(alpha = 115)),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Link(
            path = detailPath,
            modifier = Modifier
                .textDecorationLine(TextDecorationLine.None)
                .styleModifier { property("flex-shrink", "0") }
        ) {
            AppIcon(iconUrl = item.iconUrl, size = 44)
        }

        Column(
            modifier = Modifier
                .weight(1f)
                .minWidth(0.px)
                .gap(0.05.cssRem)
        ) {
            Link(
                path = detailPath,
                modifier = Modifier.textDecorationLine(TextDecorationLine.None)
            ) {
                SpanText(
                    text = item.title.ifBlank { item.packageName },
                    modifier = Modifier
                        .fontSize(1.15.cssRem)
                        .fontWeight(FontWeight.Bold)
                        .color(RetroColor.cream)
                )
            }
            Row(
                modifier = Modifier.gap(0.4.cssRem).flexWrap(FlexWrap.Wrap),
                verticalAlignment = Alignment.CenterVertically
            ) {
                if (item.developer.isNotBlank()) {
                    SpanText(
                        text = item.developer,
                        modifier = Modifier
                            .fontSize(0.92.cssRem)
                            .color(RetroColor.skyBlue)
                    )
                }
                if (item.category.isNotBlank()) {
                    CategoryTag(label = HoloMarketCategories.labelFor(item.category))
                }
            }
        }

        resolvePublicUrl(item.downloadUrl)?.let { downloadUrl ->
            Link(
                path = downloadUrl,
                modifier = Modifier
                    .retroBevel(RetroColor.babyBlue)
                    .padding(leftRight = 0.8.cssRem, topBottom = 0.35.cssRem)
                    .cursor(Cursor.Pointer)
                    .styleModifier { property("flex-shrink", "0") }
                    .onClick { trackAiDownload(downloadUrl, "/holomarket/apps") }
            ) {
                SpanText(
                    text = "\u2B07 Download",
                    modifier = Modifier
                        .fontSize(1.cssRem)
                        .fontWeight(FontWeight.Bold)
                        .color(NeoColor.backgroundPrimary)
                        .textDecorationLine(TextDecorationLine.None)
                )
            }
        }
    }
}

@Composable
internal fun AppIcon(iconUrl: String?, size: Int) {
    val resolved = resolvePublicUrl(iconUrl)
    Box(
        modifier = Modifier
            .size(size.px)
            .border(2.px, LineStyle.Solid, RetroColor.navy)
            .backgroundColor(RetroColor.navy.copy(alpha = 200))
            .borderRadius(6.px)
            .overflow(Overflow.Hidden)
            .styleModifier { property("flex-shrink", "0") },
        contentAlignment = Alignment.Center
    ) {
        if (resolved != null) {
            Image(
                src = resolved,
                modifier = Modifier.fillMaxSize().objectFit(ObjectFit.Cover)
            )
        } else {
            SpanText(
                text = "\uD83D\uDCE6",
                modifier = Modifier.fontSize(1.2.cssRem)
            )
        }
    }
}

@Composable
private fun PaginationFooter(currentPage: Int, totalPages: Int, onPageChange: (Int) -> Unit) {
    Row(
        modifier = Modifier.fillMaxWidth().padding(topBottom = 0.8.cssRem).gap(0.5.cssRem),
        horizontalArrangement = Arrangement.Center,
        verticalAlignment = Alignment.CenterVertically
    ) {
        RetroPageButton(
            text = "\u00AB Prev",
            enabled = currentPage > 1,
            active = false,
            onClick = { if (currentPage > 1) onPageChange(currentPage - 1) }
        )

        val visiblePages = buildList {
            val rangeStart = (currentPage - 2).coerceAtLeast(1)
            val rangeEnd = (currentPage + 2).coerceAtMost(totalPages)
            if (rangeStart > 1) {
                add(1)
                if (rangeStart > 2) add(-1)
            }
            for (i in rangeStart..rangeEnd) add(i)
            if (rangeEnd < totalPages) {
                if (rangeEnd < totalPages - 1) add(-1)
                add(totalPages)
            }
        }

        visiblePages.forEach { p ->
            if (p == -1) {
                SpanText(
                    text = "\u2026",
                    modifier = Modifier.color(RetroColor.cream).margin(leftRight = 0.4.cssRem).fontSize(1.2.cssRem)
                )
            } else {
                RetroPageButton(
                    text = p.toString(),
                    enabled = true,
                    active = p == currentPage,
                    onClick = { onPageChange(p) }
                )
            }
        }

        RetroPageButton(
            text = "Next \u00BB",
            enabled = currentPage < totalPages,
            active = false,
            onClick = { if (currentPage < totalPages) onPageChange(currentPage + 1) }
        )
    }
}

@Composable
private fun RetroPageButton(text: String, enabled: Boolean, active: Boolean, onClick: () -> Unit) {
    Button(
        attrs = Modifier
            .backgroundColor(
                when {
                    active -> RetroColor.babyBlue
                    enabled -> NeoColor.backgroundPrimaryTransparent
                    else -> NeoColor.backgroundPrimaryTransparent.copy(alpha = 60)
                }
            )
            .border(2.px, LineStyle.Solid, if (active) RetroColor.navy else RetroColor.steelBlue.copy(alpha = 90))
            .borderRadius(4.px)
            .padding(10.px)
            .cursor(if (enabled) Cursor.Pointer else Cursor.NotAllowed)
            .onClick { if (enabled) onClick() }
            .toAttrs { if (!enabled) attr("disabled", "true") }
    ) {
        SpanText(
            text = text,
            modifier = Modifier
                .fontSize(1.1.cssRem)
                .fontWeight(FontWeight.Bold)
                .color(
                    when {
                        active -> NeoColor.backgroundPrimary
                        enabled -> RetroColor.cream
                        else -> NeoColor.white.copy(alpha = 120)
                    }
                )
        )
    }
}

private fun StyleScope.retroFieldStyle() {
    padding(10.px)
    width(100.percent)
    fontFamily("VT323", "monospace")
    fontSize(1.1.cssRem)
    backgroundColor(RetroColor.cream)
    color(RetroColor.navy)
    border(2.px, LineStyle.Solid, RetroColor.navy)
    borderRadius(3.px)
}
