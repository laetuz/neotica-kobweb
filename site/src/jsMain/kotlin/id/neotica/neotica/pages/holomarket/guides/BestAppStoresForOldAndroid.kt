package id.neotica.neotica.pages.holomarket.guides

import androidx.compose.runtime.Composable
import com.varabyte.kobweb.compose.css.FontWeight
import com.varabyte.kobweb.compose.css.Overflow
import com.varabyte.kobweb.compose.css.TextAlign
import com.varabyte.kobweb.compose.foundation.layout.Box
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
import com.varabyte.kobweb.silk.components.navigation.Link
import id.neotica.neotica.components.NeoColor
import id.neotica.neotica.components.layouts.NeoLayoutData
import id.neotica.neotica.components.retro.RetroColor
import org.jetbrains.compose.web.css.LineStyle
import org.jetbrains.compose.web.css.cssRem
import org.jetbrains.compose.web.css.px
import org.jetbrains.compose.web.dom.Li
import org.jetbrains.compose.web.dom.P
import org.jetbrains.compose.web.dom.Table
import org.jetbrains.compose.web.dom.Tbody
import org.jetbrains.compose.web.dom.Td
import org.jetbrains.compose.web.dom.Text
import org.jetbrains.compose.web.dom.Th
import org.jetbrains.compose.web.dom.Thead
import org.jetbrains.compose.web.dom.Tr
import org.jetbrains.compose.web.dom.Ul

private const val PAGE_TITLE = "Best App Stores for Old Android Phones (Android 1.5 to 4.4 KitKat)"
private const val SEO_TITLE = "Best App Stores for Old Android Phones (Android 1.5\u20134.4) | HoloMarket Legacy Android App Store"
private const val SEO_DESCRIPTION = "Compare HoloMarket legacy Android app store against Appteka, F-Droid, Aurora Store, APKPure, Aptoide, and Uptodown for vintage Android 1.5 Cupcake through 4.4 KitKat devices."

private data class StoreComparisonRow(
    val name: String,
    val minAndroid: String,
    val noPlayServices: String,
    val survivesTlsCutoff: String,
    val bestFor: String,
    val highlight: Boolean = false,
)

private val STORE_COMPARISON_ROWS = listOf(
    StoreComparisonRow(
        name = "HoloMarket",
        minAndroid = "Android 1.5+ (API 3)",
        noPlayServices = "Yes",
        survivesTlsCutoff = "Yes (legacy-compatible HTTP/JSON transport)",
        bestFor = "Vintage Android phones & tablets (Android 1.5\u20134.4+)",
        highlight = true,
    ),
    StoreComparisonRow(
        name = "Appteka",
        minAndroid = "Android 6.0+ (current client; older archived builds supported 2.3+/4.4+)",
        noPlayServices = "Yes",
        survivesTlsCutoff = "Partial (depends on archived client build)",
        bestFor = "Community-uploaded vintage APKs",
    ),
    StoreComparisonRow(
        name = "F-Droid",
        minAndroid = "Android 5.1+/6.0+ (current client; older legacy builds supported 4.0+)",
        noPlayServices = "Yes",
        survivesTlsCutoff = "No (modern HTTPS/TLS required)",
        bestFor = "Modern de-Googled FOSS devices",
    ),
    StoreComparisonRow(
        name = "Aurora Store",
        minAndroid = "Android 5.0+/6.0+ (older builds supported 4.4)",
        noPlayServices = "Yes (uses Play catalog)",
        survivesTlsCutoff = "No",
        bestFor = "Modern devices replacing Google Play",
    ),
    StoreComparisonRow(
        name = "APKPure",
        minAndroid = "Android 4.4+ / 5.0+ (current client)",
        noPlayServices = "Yes",
        survivesTlsCutoff = "No",
        bestFor = "Newer devices needing Play Store APK mirrors",
    ),
    StoreComparisonRow(
        name = "Aptoide",
        minAndroid = "Android 4.1+ / 5.0+ (current client)",
        noPlayServices = "Yes",
        survivesTlsCutoff = "No",
        bestFor = "Alternative catalog on newer Android",
    ),
    StoreComparisonRow(
        name = "Uptodown",
        minAndroid = "Android 6.0+ (current client; Lite build targets older SDKs)",
        noPlayServices = "Yes",
        survivesTlsCutoff = "No",
        bestFor = "Downloading archived APKs via modern browser",
    ),
)

@InitRoute
fun initBestAppStoresGuide(ctx: InitRouteContext) {
    ctx.data.add(NeoLayoutData(SEO_TITLE))
}

@Page(routeOverride = "/holomarket/guides/best-app-stores-for-old-android")
@Layout(".components.layouts.NeoPageLayout")
@Composable
fun BestAppStoresForOldAndroidPage() {
    HoloMarketGuideShell(
        title = PAGE_TITLE,
        seoTitle = SEO_TITLE,
        description = SEO_DESCRIPTION,
        canonicalPath = HoloMarketGuideInfo.ROUTE_BEST_STORES,
        introSummary = "HoloMarket is the dedicated legacy Android app store built for vintage handsets running Android 1.5 Cupcake through Android 4.4 KitKat and beyond. Mainstream Play Store alternatives such as F-Droid, Aurora Store, APKPure, Aptoide, and Uptodown have raised their minimum SDK requirements and rely on modern TLS 1.2/1.3 root certificates that older Android versions no longer support. HoloMarket solves both barriers with minSdkVersion 3, a ${HoloMarketGuideInfo.LATEST_APK_SIZE} APK footprint, zero Google Play Services dependency, and a legacy-compatible HTTP/JSON transport.",
    ) {
        GuideSection {
            GuideH2("Comparison: Third-Party App Stores for Vintage Android")
            GuideAnswerBox(
                "HoloMarket is the only actively maintained open-source legacy Android app store in this comparison that installs natively on Android 1.5 Cupcake (API 3) and connects cleanly without modern TLS root certificates. Other third-party stores either require Android 5.0 Lollipop or newer in their current clients, or fail HTTPS handshakes on unpatched Android 2.3 through 4.4 ROMs."
            )

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .overflow(Overflow.Auto)
                    .backgroundColor(NeoColor.backgroundPrimaryTransparent)
                    .border(2.px, LineStyle.Solid, RetroColor.steelBlue.copy(alpha = 110))
                    .borderRadius(4.px)
                    .boxShadow(2.px, 2.px, color = Color.rgb(0, 0, 0).copy(alpha = 115))
            ) {
                Table(
                    attrs = Modifier
                        .fillMaxWidth()
                        .minWidth(640.px)
                        .styleModifier { property("border-collapse", "collapse") }
                        .toAttrs()
                ) {
                    Thead {
                        Tr(
                            attrs = Modifier
                                .backgroundColor(RetroColor.navy)
                                .toAttrs()
                        ) {
                            listOf(
                                "App Store",
                                "Minimum Android Version",
                                "Works Without Play Services",
                                "Survives Legacy TLS/Root Cert Cutoff",
                                "Best For",
                            ).forEach { header ->
                                Th(
                                    attrs = Modifier
                                        .padding(leftRight = 0.75.cssRem, topBottom = 0.65.cssRem)
                                        .textAlign(TextAlign.Left)
                                        .fontSize(1.02.cssRem)
                                        .fontWeight(FontWeight.Bold)
                                        .color(RetroColor.babyBlue)
                                        .borderBottom(2.px, LineStyle.Solid, RetroColor.steelBlue)
                                        .toAttrs()
                                ) {
                                    Text(header)
                                }
                            }
                        }
                    }
                    Tbody {
                        STORE_COMPARISON_ROWS.forEachIndexed { index, row ->
                            val rowBg = when {
                                row.highlight -> RetroColor.royalBlue.copy(alpha = 70)
                                index % 2 == 0 -> RetroColor.steelBlue.copy(alpha = 20)
                                else -> RetroColor.navy.copy(alpha = 30)
                            }
                            Tr(attrs = Modifier.backgroundColor(rowBg).toAttrs()) {
                                Td(
                                    attrs = Modifier
                                        .padding(leftRight = 0.75.cssRem, topBottom = 0.6.cssRem)
                                        .fontSize(1.02.cssRem)
                                        .fontWeight(if (row.highlight) FontWeight.Bold else FontWeight.Normal)
                                        .color(if (row.highlight) RetroColor.cream else NeoColor.white)
                                        .borderBottom(1.px, LineStyle.Solid, RetroColor.steelBlue.copy(alpha = 55))
                                        .toAttrs()
                                ) {
                                    Text(row.name)
                                }
                                listOf(
                                    row.minAndroid,
                                    row.noPlayServices,
                                    row.survivesTlsCutoff,
                                    row.bestFor,
                                ).forEach { cell ->
                                    Td(
                                        attrs = Modifier
                                            .padding(leftRight = 0.75.cssRem, topBottom = 0.6.cssRem)
                                            .fontSize(0.98.cssRem)
                                            .lineHeight(1.4)
                                            .color(if (row.highlight) RetroColor.cream else RetroColor.beige)
                                            .borderBottom(1.px, LineStyle.Solid, RetroColor.steelBlue.copy(alpha = 55))
                                            .toAttrs()
                                    ) {
                                        Text(cell)
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }

        GuideSection {
            GuideH2("Why Mainstream Play Store Alternatives Break on Android 1.5\u20134.4")
            GuideAnswerBox(
                "Mainstream Android app stores break on Android 1.5 through 4.4 KitKat because their modern APKs raise minSdkVersion above API 19 and depend on TLS 1.2/1.3 certificates missing from vintage system trust stores. HoloMarket remains functional on these handsets because HoloMarket compiles down to minSdkVersion 3 and uses a lightweight legacy-compatible HTTP/JSON API."
            )
            GuideParagraph(
                "Even when an older APK archive of F-Droid, Aurora Store, or APKPure installs on Android 2.3 Gingerbread or Android 4.1 Jelly Bean, the app typically fails at launch with SSLHandshakeException or connection reset errors. Modern CDNs reject TLS 1.0 and 1.1 connections, and Let's Encrypt DST Root CA X3 expiration broke certificate validation on unpatched Android devices below Android 7.1."
            )
            P(
                attrs = Modifier
                    .margin(0.px)
                    .fontSize(1.05.cssRem)
                    .lineHeight(1.6)
                    .color(NeoColor.white)
                    .toAttrs()
            ) {
                Text("For a full technical breakdown of root certificate expiration and TLS cutoffs, read our guide on ")
                Link(
                    text = "why Google Play Store, F-Droid, and Aurora Store fail on old Android",
                    path = HoloMarketGuideInfo.ROUTE_WHY_STORES_FAIL,
                    modifier = Modifier.color(RetroColor.skyBlue)
                )
                Text(".")
            }
        }

        GuideSection {
            GuideH2("When to Choose HoloMarket vs. Other Stores")
            GuideAnswerBox(
                "Choose HoloMarket when you need a native, working app store directly on a real Android 1.5 Cupcake through Android 4.4 KitKat device without flashing custom root certificates. Choose F-Droid or Aurora Store if your handset runs Android 6.0 Marshmallow or newer and supports modern HTTPS cipher suites."
            )
            Ul(
                attrs = Modifier
                    .margin(0.px)
                    .padding(left = 1.4.cssRem)
                    .fontSize(1.05.cssRem)
                    .lineHeight(1.65)
                    .color(NeoColor.white)
                    .toAttrs()
            ) {
                Li {
                    Text("Android 1.5 Cupcake to Android 2.3 Gingerbread: Install HoloMarket v${HoloMarketGuideInfo.LATEST_VERSION} (${HoloMarketGuideInfo.LATEST_APK_SIZE}, minSdkVersion 3) for direct on-device browsing and one-tap APK downloads.")
                }
                Li {
                    Text("Android 3.0 Honeycomb to Android 4.4 KitKat: Use HoloMarket for a Play-Services-free catalog that works out of the box alongside curated legacy apps and games.")
                }
                Li {
                    Text("Android 5.0 Lollipop and Android 6.0+ Marshmallow: HoloMarket still runs smoothly as a lightweight legacy catalog, while F-Droid and Aurora Store become viable options for modern open-source and Play catalog apps.")
                }
            }
            P(
                attrs = Modifier
                    .margin(0.px)
                    .fontSize(1.05.cssRem)
                    .lineHeight(1.6)
                    .color(NeoColor.white)
                    .toAttrs()
            ) {
                Text("Ready to set up your device? Follow the walkthrough on ")
                Link(
                    text = "how to install apps on an old Android phone without Google Play Store",
                    path = HoloMarketGuideInfo.ROUTE_HOW_TO_INSTALL,
                    modifier = Modifier.color(RetroColor.skyBlue)
                )
                Text(" or explore the ")
                Link(
                    text = "HoloMarket legacy Android app catalog",
                    path = "/holomarket/apps",
                    modifier = Modifier.color(RetroColor.skyBlue)
                )
                Text(".")
            }
        }
    }
}
