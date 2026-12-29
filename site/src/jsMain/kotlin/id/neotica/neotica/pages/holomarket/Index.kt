package id.neotica.neotica.pages.holomarket

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import com.varabyte.kobweb.compose.css.Cursor
import com.varabyte.kobweb.compose.css.FontWeight
import com.varabyte.kobweb.compose.css.Overflow
import com.varabyte.kobweb.compose.css.TextAlign
import com.varabyte.kobweb.compose.css.TextDecorationLine
import com.varabyte.kobweb.compose.css.BoxShadow
import com.varabyte.kobweb.compose.foundation.layout.Arrangement
import com.varabyte.kobweb.compose.foundation.layout.Box
import com.varabyte.kobweb.compose.foundation.layout.Column
import com.varabyte.kobweb.compose.foundation.layout.Row
import com.varabyte.kobweb.compose.ui.Alignment
import com.varabyte.kobweb.compose.ui.Modifier
import com.varabyte.kobweb.compose.ui.graphics.Color
import com.varabyte.kobweb.compose.ui.modifiers.*
import com.varabyte.kobweb.compose.ui.toAttrs
import com.varabyte.kobweb.core.Page
import com.varabyte.kobweb.core.data.add
import com.varabyte.kobweb.core.init.InitRoute
import com.varabyte.kobweb.core.init.InitRouteContext
import com.varabyte.kobweb.core.layout.Layout
import com.varabyte.kobweb.silk.components.graphics.Image
import com.varabyte.kobweb.silk.components.navigation.Link
import com.varabyte.kobweb.silk.components.text.SpanText
import com.varabyte.kobweb.silk.style.CssStyle
import com.varabyte.kobweb.silk.style.base
import com.varabyte.kobweb.silk.style.toModifier
import id.neotica.neotica.components.NeoColor
import id.neotica.neotica.components.layouts.NeoLayoutData
import id.neotica.neotica.components.others.NeoText
import id.neotica.neotica.components.resources.NeoResources
import id.neotica.neotica.components.retro.RainbowDivider
import id.neotica.neotica.components.retro.RetroColor
import id.neotica.neotica.components.retro.retroStarfield
import id.neotica.neotica.components.retro.retroBevel
import id.neotica.neotica.pages.guides.HoloMarketGuideInfo
import id.neotica.neotica.pages.guides.injectHoloMarketSeoHead
import id.neotica.neotica.utils.Constants
import id.neotica.neotica.utils.trackAiDownload
import id.neotica.neotica.utils.trackAiPageView
import kotlinx.browser.window
import kotlinx.coroutines.await
import kotlinx.coroutines.delay
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement
import org.jetbrains.compose.web.css.LineStyle
import org.jetbrains.compose.web.css.color
import org.jetbrains.compose.web.css.cssRem
import org.jetbrains.compose.web.css.fontSize
import org.jetbrains.compose.web.css.percent
import org.jetbrains.compose.web.css.px
import org.jetbrains.compose.web.css.textAlign
import org.jetbrains.compose.web.css.width
import org.jetbrains.compose.web.dom.Article
import org.jetbrains.compose.web.dom.H1
import org.jetbrains.compose.web.dom.H2
import org.jetbrains.compose.web.dom.Main
import org.jetbrains.compose.web.dom.P
import org.jetbrains.compose.web.dom.Section
import org.jetbrains.compose.web.dom.Span
import org.jetbrains.compose.web.dom.Text
import kotlin.time.Duration.Companion.milliseconds

private const val HOLOMARKET_SEO_TITLE = "HoloMarket \u2014 Legacy Android App Store (Android 1.5\u20134.4+) | Neotica"
private const val HOLOMARKET_SEO_DESC = "HoloMarket legacy Android app store by Neotica is a free, open-source app store for Android 1.5 Cupcake (minSdkVersion 3) through Android 4.4 KitKat and newer, with zero Google Play Services or modern TLS required."

private val HOLOMARKET_JSON_LD = """
{
  "@context": "https://schema.org",
  "@type": "SoftwareApplication",
  "name": "HoloMarket",
  "alternateName": "HoloMarket Legacy Android App Store",
  "applicationCategory": "UtilitiesApplication",
  "operatingSystem": "Android 1.5 and up (API 3+)",
  "url": "https://neotica.id/holomarket",
  "downloadUrl": "${HoloMarketGuideInfo.LATEST_APK_URL}",
  "image": "https://neotica.id/projects/holomarket/icon.png",
  "screenshot": "https://neotica.id/projects/holomarket/ss-holomarket-1.png",
  "softwareVersion": "${HoloMarketGuideInfo.LATEST_VERSION}",
  "fileSize": "${HoloMarketGuideInfo.LATEST_APK_SIZE_SCHEMA}",
  "isAccessibleForFree": true,
  "offers": {
    "@type": "Offer",
    "price": "0",
    "priceCurrency": "USD"
  },
  "description": "HoloMarket is an open-source legacy Android app store supporting Android 1.5 Cupcake (minSdkVersion 3) and newer without requiring Google Play Services or modern TLS 1.2/1.3 root certificates.",
  "publisher": {
    "@type": "Organization",
    "name": "Neotica",
    "url": "https://neotica.id"
  },
  "sameAs": [
    "${HoloMarketGuideInfo.GITHUB_URL}"
  ]
}
""".trimIndent()

@Serializable
private data class HoloMarketLatest(
    @SerialName("version_name") val versionName: String = "",
    @SerialName("version_code") val versionCode: Int = 0,
    @SerialName("file_url") val fileUrl: String = "",
    @SerialName("changelog") val changelog: String = "",
    @SerialName("min_sdk") val minSdk: Int = 0,
    @SerialName("max_sdk") val maxSdk: Int = 0,
    @SerialName("created_at") val createdAt: JsonElement? = null,
)

val FeatureCardStyle = CssStyle.base {
    Modifier
        .backgroundColor(NeoColor.backgroundPrimaryTransparent)
        .border(2.px, LineStyle.Solid, RetroColor.steelBlue.copy(alpha = 90))
        .borderRadius(4.px)
        .padding(1.2.cssRem)
        .gap(0.8.cssRem)
        .boxShadow(2.px, 2.px, color = Color.rgb(0, 0, 0).copy(alpha = 115))
}

@InitRoute
fun initHoloMarketLanding(ctx: InitRouteContext) {
    ctx.data.add(NeoLayoutData(HOLOMARKET_SEO_TITLE))
}

@Page(routeOverride = "/holomarket")
@Layout(".components.layouts.NeoPageLayout")
@Composable
fun HoloMarketLandingPage() {
    var latestVersion by remember { mutableStateOf("v${HoloMarketGuideInfo.LATEST_VERSION}") }
    var downloadUrl by remember { mutableStateOf(HoloMarketGuideInfo.LATEST_APK_URL) }
    var errorMessage by remember { mutableStateOf<String?>(null) }
    var fetchAttempt by remember { mutableStateOf(0) }

    LaunchedEffect(fetchAttempt) {
        errorMessage = null
        try {
            val response = window.fetch("${Constants.PUBLIC_API_URL}/holomarket/latest").await()
            if (response.ok) {
                val text = response.text().await()
                val release = publicApiJson.decodeFromString<HoloMarketLatest>(text)
                release.versionName.takeIf { it.isNotBlank() }?.let { latestVersion = it }
                resolvePublicUrl(release.fileUrl)?.let { downloadUrl = it }
            } else if (response.status.toInt() == 429) {
                val retryAfterSeconds = response.headers.get("Retry-After")?.toIntOrNull() ?: 60
                errorMessage = "Sorry, try again in $retryAfterSeconds seconds"
            }
        } catch (e: Throwable) {
            console.error("Failed to fetch latest release: ${e.message}", e)
        }
    }

    LaunchedEffect(Unit) {
        injectHoloMarketSeoHead(
            title = HOLOMARKET_SEO_TITLE,
            description = HOLOMARKET_SEO_DESC,
            canonicalUrl = "https://neotica.id/holomarket",
            ogType = "website",
            imageUrl = HoloMarketGuideInfo.OG_IMAGE_URL,
            jsonLdId = "holomarket-jsonld",
            jsonLdContent = HOLOMARKET_JSON_LD,
        )
        trackAiPageView("/holomarket")
    }

    Main(
        attrs = Modifier
            .retroStarfield()
            .fillMaxSize()
            .padding(leftRight = 2.cssRem, topBottom = 1.cssRem)
            .overflow(Overflow.Auto)
            .fontFamily("VT323", "monospace")
            .toAttrs()
    ) {
        Article(attrs = Modifier.fillMaxWidth().toAttrs()) {
            Column(
                modifier = Modifier.fillMaxWidth().gap(1.5.cssRem),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                ErrorBanner(
                    message = errorMessage,
                    onDismiss = { errorMessage = null },
                    onRetry = { fetchAttempt++ }
                )

                HeroSection()

                RainbowDivider()

                DownloadSection(latestVersion, downloadUrl)

                RainbowDivider()

                ScreenshotsSection()

                RainbowDivider()

                DescriptionSection()

                RainbowDivider()

                FeatureSection()

                RainbowDivider()

                RequirementsSection()

                RainbowDivider()

                GuidesSection()
            }
        }
    }
}

@Composable
private fun ErrorBanner(message: String?, onDismiss: () -> Unit, onRetry: () -> Unit) {
    if (message == null) return

    LaunchedEffect(message) {
        delay(5000.milliseconds)
        onDismiss()
    }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .backgroundColor(RetroColor.royalBlue)
            .border(2.px, LineStyle.Solid, RetroColor.navy)
            .borderRadius(4.px)
            .padding(leftRight = 1.cssRem, topBottom = 0.8.cssRem)
            .gap(0.5.cssRem)
            .boxShadow(3.px, 3.px, color = Color.rgb(0, 0, 0).copy(alpha = 127))
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            SpanText(
                text = message,
                modifier = Modifier
                    .fontSize(1.cssRem)
                    .color(RetroColor.cream)
                    .fontWeight(FontWeight.Bold)
                    .weight(1)
            )
            Box(
                modifier = Modifier
                    .cursor(Cursor.Pointer)
                    .onClick { onDismiss() }
                    .padding(leftRight = 0.5.cssRem)
            ) {
                SpanText(
                    text = "\u00D7",
                    modifier = Modifier
                        .fontSize(1.3.cssRem)
                        .fontWeight(FontWeight.Bold)
                        .color(RetroColor.cream)
                )
            }
        }

        Box(
            modifier = Modifier
                .cursor(Cursor.Pointer)
                .borderRadius(4.px)
                .padding(leftRight = 0.8.cssRem, topBottom = 0.3.cssRem)
                .onClick { onRetry() }
                .backgroundColor(RetroColor.babyBlue)
                .border(2.px, LineStyle.Solid, RetroColor.navy)
                .boxShadow(2.px, 2.px, color = Color.rgb(0, 0, 0).copy(alpha = 127))
        ) {
            SpanText(
                text = "TRY AGAIN",
                modifier = Modifier
                    .fontSize(0.9.cssRem)
                    .fontWeight(FontWeight.Bold)
                    .color(RetroColor.navy)
            )
        }
    }
}

@Composable
private fun HeroSection() {
    Column(
        modifier = Modifier.fillMaxWidth().gap(1.cssRem),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Box(
            modifier = Modifier
                .size(260.px)
//                .border(3.px, LineStyle.Solid, RetroColor.steelBlue)
//                .backgroundColor(NeoColor.white.copy(alpha = 37))
//                .borderRadius(4.px)
//                .padding(16.px)
//                .boxShadow(4.px, 4.px, color = Color.rgb(0, 0, 0).copy(alpha = 127))
        ) {
            Image(
                NeoResources.HOLOMARKET_ICON,
                "HoloMarket Android app store icon",
                Modifier.fillMaxSize()
            )
        }

        H1(
            attrs = Modifier
                .margin(top = 0.5.cssRem, right = 0.cssRem, bottom = 0.cssRem, left = 0.cssRem)
                .fontSize(3.cssRem)
                .fontWeight(FontWeight.Bold)
                .color(RetroColor.babyBlue)
                .textAlign(TextAlign.Center)
                .textShadow(3.px, 3.px, color = RetroColor.navy.copy(alpha = 200))
                .toAttrs()
        ) {
            Text("\u2726  HoloMarket  \u2726")
        }

        SpanText(
            text = "HoloMarket legacy Android app store for Android 1.5\u20134.4+",
            modifier = Modifier
                .fontSize(1.2.cssRem)
                .color(RetroColor.cream)
                .textAlign(TextAlign.Center)
        )

        P(
            attrs = Modifier
                .margin(top = 0.5.cssRem, right = 0.cssRem, bottom = 0.cssRem, left = 0.cssRem)
                .fontSize(0.95.cssRem)
                .color(NeoColor.white)
                .textAlign(TextAlign.Center)
                .lineHeight(1.6)
                .maxWidth(620.px)
                .toAttrs()
        ) {
            Text("HoloMarket is Neotica's free, open-source legacy Android app store supporting Android 1.5 Cupcake (minSdkVersion 3) through modern Android in a ${HoloMarketGuideInfo.LATEST_APK_SIZE} APK\u2014with zero Google Play Services or modern TLS 1.2/1.3 certificates required.")
        }
    }
}

@Composable
private fun DescriptionSection() {
    Section(attrs = Modifier.fillMaxWidth().maxWidth(700.px).toAttrs()) {
        Column(
            modifier = Modifier.fillMaxWidth().gap(1.cssRem),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            SectionHeading("Introducing HoloMarket", accent = RetroColor.skyBlue)

            P(
                attrs = Modifier
                    .margin(0.px)
                    .fontSize(0.95.cssRem)
                    .color(NeoColor.white)
                    .lineHeight(1.7)
                    .textAlign(TextAlign.Center)
                    .toAttrs()
            ) {
                Text("HoloMarket is an open-source legacy Android app store built by Neotica to keep vintage Android phones and tablets usable after official store shutdowns. HoloMarket runs natively on Android 1.5 Cupcake (minSdkVersion 3) through Android 4.4 KitKat and newer, using a legacy-compatible HTTP/JSON transport with zero Google Play Services dependency.")
            }

            P(
                attrs = Modifier
                    .margin(0.px)
                    .fontSize(0.95.cssRem)
                    .color(NeoColor.white)
                    .lineHeight(1.7)
                    .textAlign(TextAlign.Center)
                    .toAttrs()
            ) {
                Text("Whether you are using an Android 4.0 Ice Cream Sandwich handset, Android 2.3 Gingerbread phone, or an original Android 1.5 Cupcake device, HoloMarket brings a curated catalog of tested applications, games, and tools in a decluttered Holo UI.")
            }
        }
    }
}

@Composable
private fun FeatureSection() {
    Section(attrs = Modifier.fillMaxWidth().maxWidth(700.px).toAttrs()) {
        Column(
            modifier = Modifier.fillMaxWidth().gap(1.cssRem),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            SectionHeading("Features", accent = RetroColor.babyBlue)

            P(
                attrs = Modifier
                    .margin(0.px)
                    .fontSize(0.95.cssRem)
                    .color(RetroColor.beige)
                    .lineHeight(1.6)
                    .textAlign(TextAlign.Center)
                    .toAttrs()
            ) {
                Text("HoloMarket legacy Android app store combines a curated catalog of over 1,000 applications with category feeds, keyword search, version history, and one-tap APK installation directly on vintage Android hardware.")
            }

            Column(modifier = Modifier.fillMaxWidth().gap(1.cssRem)) {
                FeatureCard(
                    "OVER 1000+ Applications!!",
                    "We manage a lot of legacy applications in our ecosystem! We have more than 1000s of applications within our database, more than 100 are personally tested and used by our CEO to pass our quality checking. We will add review systems in the future to include You as our quality tester as well."
                )
                FeatureCard(
                    "Browse by Category",
                    "Explore apps sorted into APPLICATION, GAME, and SIMULATOR categories with paginated feeds. Find exactly what you need without endless scrolling."
                )
                FeatureCard(
                    "Featured Carousel",
                    "A showcase of highlighted apps on the home screen. Discover great software you might have otherwise missed."
                )
                FeatureCard(
                    "Search",
                    "Find apps by keyword across the entire catalog. Fast client-side filtering with server-side pagination for larger result sets."
                )
                FeatureCard(
                    "App Detail & Version History",
                    "View full app descriptions, ratings (upcoming), and a complete version history with changelogs. Download any previous version you need."
                )
                FeatureCard(
                    "One-Tap Download & Install",
                    "APK downloads with a progress bar via DownloadTask. Auto-launches the system package installer when the download completes."
                )
                FeatureCard(
                    "Account & Sync",
                    "Register, log in, and persist your session with JWT tokens stored in SharedPreferences. Your username is fetched from the API and cached locally."
                )
            }
        }
    }
}

@Composable
private fun FeatureCard(title: String, description: String) {
    Row(
        modifier = FeatureCardStyle.toModifier().fillMaxWidth(),
        verticalAlignment = Alignment.Top
    ) {
        Column(modifier = Modifier.gap(0.3.cssRem)) {
            SpanText(
                text = title,
                modifier = Modifier
                    .fontSize(1.1.cssRem)
                    .fontWeight(FontWeight.Bold)
                    .color(RetroColor.babyBlue)
            )
            NeoText(
                text = description,
                modifier = Modifier.fontSize(0.9.cssRem).lineHeight(1.6)
            )
        }
    }
}

@Composable
private fun RequirementsSection() {
    Section(attrs = Modifier.fillMaxWidth().maxWidth(700.px).toAttrs()) {
        Column(
            modifier = Modifier.fillMaxWidth().gap(1.cssRem),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            SectionHeading("Compatibility", accent = RetroColor.royalBlue)

            P(
                attrs = Modifier
                    .margin(0.px)
                    .fontSize(0.95.cssRem)
                    .color(RetroColor.beige)
                    .lineHeight(1.6)
                    .textAlign(TextAlign.Center)
                    .toAttrs()
            ) {
                Text("HoloMarket targets minSdkVersion 3 (Android 1.5 Cupcake) and runs without Google Play Services or modern TLS 1.2/1.3 root certificates. HoloMarket v${HoloMarketGuideInfo.LATEST_VERSION} installs from a ${HoloMarketGuideInfo.LATEST_APK_SIZE} APK on both vintage and modern Android devices.")
            }

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .backgroundColor(NeoColor.backgroundPrimaryTransparent)
                    .border(2.px, LineStyle.Solid, RetroColor.steelBlue.copy(alpha = 80))
                    .borderRadius(4.px)
                    .padding(1.2.cssRem)
                    .boxShadow(2.px, 2.px, color = Color.rgb(0, 0, 0).copy(alpha = 115))
            ) {
                Column(modifier = Modifier.gap(0.5.cssRem).fillMaxWidth()) {
                    RequirementRow("Android Version", "1.5 (Cupcake) and up", 0)
                    RequirementRow("Minimum SDK", "minSdkVersion 3 (API 3)", 1)
                    RequirementRow("Target SDK", "21+", 2)
                    RequirementRow("Google Play Services", "Not required", 3)
                    RequirementRow("Network", "Legacy-compatible HTTP/JSON (no TLS 1.2/1.3 required)", 4)
                    RequirementRow("APK Size", "${HoloMarketGuideInfo.LATEST_APK_SIZE} (v${HoloMarketGuideInfo.LATEST_VERSION})", 5)
                }
            }
        }
    }
}

@Composable
private fun RequirementRow(label: String, value: String, index: Int) {
    val stripe = if (index % 2 == 0) RetroColor.steelBlue.copy(alpha = 22) else RetroColor.navy.copy(alpha = 22)
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .backgroundColor(stripe)
            .padding(leftRight = 0.5.cssRem, topBottom = 0.2.cssRem),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        SpanText(
            text = label,
            modifier = Modifier
                .fontSize(0.9.cssRem)
                .color(RetroColor.skyBlue)
                .weight(1)
        )
        NeoText(
            text = value,
            modifier = Modifier.fontSize(0.9.cssRem).textAlign(TextAlign.End)
        )
    }
}

@Composable
private fun ScreenshotsSection() {
    Section(attrs = Modifier.fillMaxWidth().maxWidth(700.px).toAttrs()) {
        Column(
            modifier = Modifier.fillMaxWidth().gap(1.cssRem),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            SectionHeading("Screenshots", accent = RetroColor.steelBlue)

            SpanText(
                text = "HoloMarket legacy Android app store running on Android 2.3 (Gingerbread)",
                modifier = Modifier.fontSize(0.85.cssRem).color(RetroColor.skyBlue).textAlign(TextAlign.Center)
            )

            Row(
                modifier = Modifier.fillMaxWidth().gap(1.cssRem),
                horizontalArrangement = Arrangement.Center
            ) {
                listOf(
                    NeoResources.HOLOMARKET_SS_1,
                    NeoResources.HOLOMARKET_SS_2,
                    NeoResources.HOLOMARKET_SS_3,
                ).forEachIndexed { index, url ->
                    Box(
                        modifier = Modifier
                            .width(200.px)
                            .backgroundColor(NeoColor.backgroundPrimaryTransparent)
                            .border(1.px, LineStyle.Solid, NeoColor.colorPrimary.copy(alpha = 25))
                            .borderRadius(8.px)
                            .overflow(Overflow.Hidden)
                    ) {
                        Image(
                            url,
                            "HoloMarket legacy Android app store screenshot ${index + 1}",
                            Modifier.fillMaxSize()
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun DownloadSection(tag: String, apkUrl: String) {
    Section(attrs = Modifier.fillMaxWidth().maxWidth(700.px).toAttrs()) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .gap(1.cssRem),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            SectionHeading("Get HoloMarket", accent = RetroColor.skyBlue)

            P(
                attrs = Modifier
                    .margin(0.px)
                    .fontSize(0.95.cssRem)
                    .color(NeoColor.white)
                    .textAlign(TextAlign.Center)
                    .lineHeight(1.6)
                    .toAttrs()
            ) {
                Text("Download the HoloMarket legacy Android app store APK ($tag, ${HoloMarketGuideInfo.LATEST_APK_SIZE}) and sideload it onto any Android 1.5 Cupcake through 4.4 KitKat or newer device. HoloMarket is free and open source.")
            }

            Link(
                path = apkUrl,
                modifier = Modifier
                    .backgroundColor(RetroColor.babyBlue)
                    .border(2.px, LineStyle.Solid, RetroColor.navy)
                    .borderRadius(4.px)
                    .padding(leftRight = 2.cssRem, topBottom = 0.8.cssRem)
                    .margin(top = 0.5.cssRem)
                    .cursor(Cursor.Pointer)
                    .boxShadow(
                        BoxShadow.of(0.px, 1.px, 0.px, 1.px, NeoColor.white.copy(alpha = 200), inset = true),
                        BoxShadow.of(0.px, (-1).px, 0.px, 1.px, Color.rgb(0, 0, 0).copy(alpha = 120), inset = true),
                        BoxShadow.of(3.px, 3.px, 0.px, 0.px, Color.rgb(0, 0, 0).copy(alpha = 127)),
                    )
                    .onClick { trackAiDownload(apkUrl, "/holomarket") }
            ) {
                SpanText(
                    text = "DOWNLOAD HOLOMARKET $tag",
                    modifier = Modifier
                        .fontSize(1.3.cssRem)
                        .fontWeight(FontWeight.Bold)
                        .color(NeoColor.backgroundPrimary)
                        .textDecorationLine(TextDecorationLine.None)
                )
            }

            NeoText(
                text = "$tag \u00B7 ${HoloMarketGuideInfo.LATEST_APK_SIZE} \u00B7 Requires Android 1.5+ (minSdkVersion 3)",
                modifier = Modifier.fontSize(0.8.cssRem).color(NeoColor.white.copy(alpha = 153))
            )

            Link(
                path = "/holomarket/apps",
                modifier = Modifier
                    .retroBevel(RetroColor.steelBlue)
                    .padding(leftRight = 2.cssRem, topBottom = 0.6.cssRem)
                    .margin(top = 0.8.cssRem)
                    .cursor(Cursor.Pointer)
            ) {
                SpanText(
                    text = "\uD83D\uDCE6  Browse all apps",
                    modifier = Modifier
                        .fontSize(1.1.cssRem)
                        .fontWeight(FontWeight.Bold)
                        .color(NeoColor.backgroundPrimary)
                        .textDecorationLine(TextDecorationLine.None)
                )
            }

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .backgroundColor(NeoColor.backgroundPrimaryTransparent)
                    .border(1.px, LineStyle.Solid, NeoColor.colorPrimary.copy(alpha = 25))
                    .borderRadius(8.px)
                    .padding(1.cssRem)
                    .margin(top = 1.cssRem)
            ) {
                Column(modifier = Modifier.gap(0.3.cssRem)) {
                    NeoText(
                        text = "Installation Instructions",
                        modifier = Modifier.fontSize(0.9.cssRem).fontWeight(FontWeight.Bold)
                    )
                    NeoText(
                        text = "1. Download the APK file above to your device.",
                        modifier = Modifier.fontSize(0.85.cssRem)
                    )
                    NeoText(
                        text = "2. Open Settings, go to Applications (Android 1.5\u20132.3) or Security (Android 4.0+), and check 'Unknown sources'.",
                        modifier = Modifier.fontSize(0.85.cssRem)
                    )
                    NeoText(
                        text = "3. Open the downloaded APK and follow the on-screen prompts to install.",
                        modifier = Modifier.fontSize(0.85.cssRem)
                    )
                    NeoText(
                        text = "4. Launch HoloMarket and start exploring.",
                        modifier = Modifier.fontSize(0.85.cssRem)
                    )
                    Link(
                        text = "Read full step-by-step legacy Android installation guide \u2192",
                        path = HoloMarketGuideInfo.ROUTE_HOW_TO_INSTALL,
                        modifier = Modifier
                            .margin(top = 0.35.cssRem)
                            .fontSize(0.85.cssRem)
                            .color(RetroColor.skyBlue)
                    )
                }
            }

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .margin(top = 0.5.cssRem)
                    .gap(0.6.cssRem),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Span(
                    attrs = {
                        style {
                            fontSize(0.8.cssRem)
                            color(NeoColor.white)
                            textAlign("center")
                            width(100.percent)
                        }
                    }
                ) {
                    Text("HoloMarket is open source. Source code available on ")
                    Link(
                        text = "GitHub.",
                        path = HoloMarketGuideInfo.GITHUB_URL,
                        modifier = Modifier
                            .fontSize(0.8.cssRem)
                            .color(RetroColor.skyBlue)
                    )
                }

                Link(
                    text = "\u2726  Submit an app for review  \u2726",
                    path = "/holomarket/upload",
                    modifier = Modifier
                        .fontSize(0.85.cssRem)
                        .color(RetroColor.babyBlue)
                        .textAlign(TextAlign.Center)
                        .fillMaxWidth()
                )

                Link(
                    text = "\u2726  Join the Neotica Discord community  \u2726",
                    path = Constants.DISCORD_INVITE_URL,
                    modifier = Modifier
                        .fontSize(0.85.cssRem)
                        .color(RetroColor.skyBlue)
                        .textAlign(TextAlign.Center)
                        .fillMaxWidth()
                )
            }
        }
    }
}

@Composable
private fun GuidesSection() {
    Section(attrs = Modifier.fillMaxWidth().maxWidth(700.px).toAttrs()) {
        Column(
            modifier = Modifier.fillMaxWidth().gap(1.cssRem),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            SectionHeading("Legacy Android Guides", accent = RetroColor.babyBlue)

            P(
                attrs = Modifier
                    .margin(0.px)
                    .fontSize(0.95.cssRem)
                    .color(RetroColor.beige)
                    .lineHeight(1.6)
                    .textAlign(TextAlign.Center)
                    .toAttrs()
            ) {
                Text("Explore HoloMarket's technical guides for restoring Android 1.5 Cupcake through Android 4.4 KitKat devices, comparing third-party legacy Android app stores, and sideloading APKs without Google Play Store.")
            }

            Column(modifier = Modifier.fillMaxWidth().gap(0.85.cssRem)) {
                HoloMarketGuideInfo.allGuides.forEach { guide ->
                    Box(
                        modifier = FeatureCardStyle.toModifier().fillMaxWidth()
                    ) {
                        Column(modifier = Modifier.fillMaxWidth().gap(0.35.cssRem)) {
                            Link(
                                text = guide.title,
                                path = guide.path,
                                modifier = Modifier
                                    .fontSize(1.1.cssRem)
                                    .fontWeight(FontWeight.Bold)
                                    .color(RetroColor.babyBlue)
                            )
                            NeoText(
                                text = guide.shortSummary,
                                modifier = Modifier.fontSize(0.9.cssRem).lineHeight(1.55)
                            )
                        }
                    }
                }
            }

            Column(
                modifier = Modifier.fillMaxWidth().gap(0.45.cssRem),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Link(
                    text = "\u2726  Browse all Official Neotica Guides  \u2726",
                    path = HoloMarketGuideInfo.ROUTE_GUIDES_INDEX,
                    modifier = Modifier.fontSize(0.95.cssRem).color(RetroColor.skyBlue)
                )
                Link(
                    text = "\u2726  Read Devlogs & Opinions on Neotica Forum  \u2726",
                    path = "/forum",
                    modifier = Modifier.fontSize(0.95.cssRem).color(RetroColor.babyBlue)
                )
            }
        }
    }
}

@Composable
private fun SectionHeading(text: String, accent: Color = RetroColor.skyBlue) {
    H2(
        attrs = Modifier
            .margin(0.px)
            .fontSize(1.6.cssRem)
            .fontWeight(FontWeight.Bold)
            .color(accent)
            .textAlign(TextAlign.Center)
            .fillMaxWidth()
            .textShadow(2.px, 2.px, color = Color.rgb(0, 0, 0).copy(alpha = 153))
            .toAttrs()
    ) {
        Text("\u2726  $text  \u2726")
    }
}
