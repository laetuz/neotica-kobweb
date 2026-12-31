package id.neotica.neotica.pages.holomarket

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import com.varabyte.kobweb.compose.css.Cursor
import com.varabyte.kobweb.compose.css.FontWeight
import com.varabyte.kobweb.compose.css.TextAlign
import com.varabyte.kobweb.compose.css.TextDecorationLine
import com.varabyte.kobweb.compose.foundation.layout.Column
import com.varabyte.kobweb.compose.ui.Alignment
import com.varabyte.kobweb.compose.ui.Modifier
import com.varabyte.kobweb.compose.ui.modifiers.*
import com.varabyte.kobweb.core.Page
import com.varabyte.kobweb.core.data.add
import com.varabyte.kobweb.core.init.InitRoute
import com.varabyte.kobweb.core.init.InitRouteContext
import com.varabyte.kobweb.core.layout.Layout
import com.varabyte.kobweb.core.rememberPageContext
import com.varabyte.kobweb.silk.components.navigation.Link
import com.varabyte.kobweb.silk.components.text.SpanText
import id.neotica.neotica.components.NeoColor
import id.neotica.neotica.components.layouts.NeoLayoutData
import id.neotica.neotica.components.retro.RainbowDivider
import id.neotica.neotica.components.retro.RetroColor
import id.neotica.neotica.components.retro.retroBevel
import id.neotica.neotica.components.retro.retroStarfield
import id.neotica.neotica.pages.guides.injectHoloMarketSeoHead
import id.neotica.neotica.utils.trackAiPageView
import org.jetbrains.compose.web.css.cssRem
import org.jetbrains.compose.web.css.px

@InitRoute
fun initCategoryPage(ctx: InitRouteContext) {
    ctx.data.add(NeoLayoutData("Browse by Category \u2014 HoloMarket Legacy Android App Store"))
}

@Page(routeOverride = "/holomarket/category/{slug}")
@Layout(".components.layouts.NeoPageLayout")
@Composable
fun HoloMarketCategoryPage() {
    val ctx = rememberPageContext()
    val slug = ctx.route.params["slug"]?.trim()?.lowercase() ?: ""
    val category = HoloMarketCategories.bySlug(slug)

    if (category == null) {
        CategoryNotFound(slug)
        return
    }

    LaunchedEffect(category.slug) {
        val canonical = "https://neotica.id${HoloMarketCategories.routeFor(category.slug)}"
        val description = "${category.blurb} Browse ${category.label.lowercase()} APKs for legacy Android on HoloMarket."
        val jsonLd = """
            {
              "@context": "https://schema.org",
              "@type": "CollectionPage",
              "name": "${category.label} \u2014 HoloMarket Legacy Android App Store",
              "description": "${category.blurb}",
              "url": "$canonical",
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
                    "name": "${category.label}",
                    "item": "$canonical"
                  }
                ]
              }
            }
        """.trimIndent()
        injectHoloMarketSeoHead(
            title = "${category.label} \u2014 HoloMarket Legacy Android App Store | Neotica",
            description = description,
            canonicalUrl = canonical,
            ogType = "website",
            jsonLdId = "holomarket-category-jsonld",
            jsonLdContent = jsonLd,
        )
        trackAiPageView("/holomarket/category/${category.slug}")
    }

    HoloMarketAppBrowser(fixedCategory = category, categoryRoutes = true)
}

@Composable
private fun CategoryNotFound(slug: String) {
    Column(
        modifier = Modifier
            .retroStarfield()
            .fillMaxSize()
            .padding(leftRight = 1.cssRem, topBottom = 0.85.cssRem)
            .gap(0.85.cssRem)
            .fontFamily("VT323", "monospace"),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        SpanText(
            text = "\u2726  Category not found  \u2726",
            modifier = Modifier
                .fontSize(2.2.cssRem)
                .fontWeight(FontWeight.Bold)
                .color(RetroColor.babyBlue)
                .textAlign(TextAlign.Center)
        )
        SpanText(
            text = if (slug.isBlank()) "No category was specified." else "\"$slug\" is not a HoloMarket category.",
            modifier = Modifier.fontSize(1.1.cssRem).color(RetroColor.cream).textAlign(TextAlign.Center)
        )
        RainbowDivider()
        Link(
            path = HoloMarketCategories.ROUTE_APPS,
            modifier = Modifier
                .retroBevel(RetroColor.babyBlue)
                .padding(leftRight = 1.2.cssRem, topBottom = 0.5.cssRem)
                .cursor(Cursor.Pointer)
        ) {
            SpanText(
                text = "\u2190  Browse all apps",
                modifier = Modifier
                    .fontSize(1.05.cssRem)
                    .fontWeight(FontWeight.Bold)
                    .color(NeoColor.backgroundPrimary)
                    .textDecorationLine(TextDecorationLine.None)
            )
        }
    }
}
