package id.neotica.neotica.pages.holomarket.guides

import androidx.compose.runtime.Composable
import com.varabyte.kobweb.compose.foundation.layout.Box
import com.varabyte.kobweb.compose.foundation.layout.Column
import com.varabyte.kobweb.compose.ui.Modifier
import com.varabyte.kobweb.compose.ui.modifiers.*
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
import org.jetbrains.compose.web.dom.Text
import org.jetbrains.compose.web.dom.Ul

private const val PAGE_TITLE = "Why Google Play Store, F-Droid & Aurora Store Fail on Old Android (And How to Fix It)"
private const val SEO_TITLE = "Why Play Store, F-Droid & Aurora Store Fail on Old Android | HoloMarket Legacy Android App Store"
private const val SEO_DESCRIPTION = "Learn why Google Play Store, F-Droid, and Aurora Store fail on Android 1.5\u20134.4 due to expired root CA certificates, TLS 1.0/1.1 deprecation, and minSdk floors, and how HoloMarket fixes it."

@InitRoute
fun initWhyStoresFailGuide(ctx: InitRouteContext) {
    ctx.data.add(NeoLayoutData(SEO_TITLE))
}

@Page(routeOverride = "/holomarket/guides/why-play-store-and-fdroid-fail-on-old-android")
@Layout(".components.layouts.NeoPageLayout")
@Composable
fun WhyPlayStoreAndFdroidFailPage() {
    HoloMarketGuideShell(
        title = PAGE_TITLE,
        seoTitle = SEO_TITLE,
        description = SEO_DESCRIPTION,
        canonicalPath = HoloMarketGuideInfo.ROUTE_WHY_STORES_FAIL,
        introSummary = "Google Play Store, F-Droid, and Aurora Store fail on old Android phones (Android 1.5 Cupcake through Android 4.4 KitKat) because of four technical cutoffs: expired root CA certificates, server-side TLS 1.0/1.1 deprecation, Google Play Services API shutdowns, and rising minSdkVersion requirements. HoloMarket legacy Android app store fixes this problem by compiling for minSdkVersion 3 (Android 1.5+), eliminating Google Play Services dependencies, and using a legacy-compatible HTTP/JSON protocol in a ${HoloMarketGuideInfo.LATEST_APK_SIZE} APK.",
    ) {
        GuideSection {
            GuideH2("1. Expired Root CA Certificates (DST Root CA X3)")
            GuideAnswerBox(
                "Vintage Android devices ship with static system certificate stores that never receive modern root CA updates, causing HTTPS app stores to fail certificate verification. HoloMarket avoids this failure mode because HoloMarket does not depend on modern Let's Encrypt ISRG Root X1 certificates on legacy handsets."
            )
            GuideParagraph(
                "Android devices below Android 7.1.1 Nougat do not include the ISRG Root X1 certificate used by Let's Encrypt. After the older DST Root CA X3 cross-signature expired, HTTPS requests from older Android browsers and third-party store clients started throwing CertPathValidatorException and SSLHandshakeException errors across a large portion of the modern web."
            )
        }

        GuideSection {
            GuideH2("2. TLS 1.0 and TLS 1.1 Deprecation Across Modern Servers")
            GuideAnswerBox(
                "Modern web servers and CDNs disable TLS 1.0 and TLS 1.1 in favor of TLS 1.2 and TLS 1.3, which Android 1.5 through 4.0 cannot negotiate natively and Android 4.1\u20134.4 do not enable by default. HoloMarket keeps old phones online by communicating over a legacy-compatible HTTP/JSON transport designed specifically for pre-TLS-1.2 Android stacks."
            )
            GuideParagraph(
                "Even if a developer manually ships an older F-Droid or Aurora Store client build, the upstream repositories and reverse-proxy CDNs reject handshakes that only advertise legacy cipher suites. Without rooting the phone or routing traffic through an external HTTPS-stripping proxy, standard stores cannot fetch repository indexes or APK packages."
            )
        }

        GuideSection {
            GuideH2("3. Google Play Services API Cutoffs")
            GuideAnswerBox(
                "Google ended official Google Play Services updates and sign-in support for Android 2.3 Gingerbread, Android 4.0 Ice Cream Sandwich, Android 4.1\u20134.3 Jelly Bean, and Android 4.4 KitKat, leaving stock Play Store clients stuck on authentication errors. HoloMarket operates completely independently of Google Play Services and requires no Google account to browse or download APKs."
            )
            GuideParagraph(
                "On vintage Android phones, opening the stock Android Market or Google Play Store typically results in \"Couldn't establish a reliable connection to the server\" or \"Error retrieving information from server.\" Because authentication, license checks, and catalog sync are tied to proprietary Google services that no longer support older API levels, factory-resetting the handset does not restore Play Store access."
            )
        }

        GuideSection {
            GuideH2("4. Rising minSdkVersion Floors in Modern Store Clients")
            GuideAnswerBox(
                "Modern builds of F-Droid, Aurora Store, APKPure, Aptoide, and Uptodown target modern AndroidX libraries that enforce minSdkVersion 21 (Android 5.0) or higher, causing \"Parse Error\" on older devices. HoloMarket explicitly targets minSdkVersion 3 so the same lightweight ${HoloMarketGuideInfo.LATEST_APK_SIZE} APK installs cleanly on Android 1.5 Cupcake through modern Android."
            )
            GuideParagraph(
                "Modern Jetpack libraries, Kotlin coroutines, and OkHttp 4+ drop compatibility with Dalvik VMs on Android 1.5\u20134.4. When Android's PackageInstaller encounters an APK whose minSdkVersion exceeds the phone's API level, installation aborts immediately with \"There was a problem parsing the package.\""
            )
        }

        GuideSection {
            GuideH2("How HoloMarket Fixes Legacy Android App Downloads")
            GuideAnswerBox(
                "HoloMarket is an open-source legacy Android app store engineered specifically around the hardware, memory, and networking constraints of Android 1.5 through 4.4+ devices. HoloMarket v${HoloMarketGuideInfo.LATEST_VERSION} weighs ${HoloMarketGuideInfo.LATEST_APK_SIZE}, compiles for minSdkVersion 3 (API 3), requires zero Google Play Services, and fetches curated APKs over a legacy-compatible HTTP/JSON API."
            )

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .backgroundColor(NeoColor.backgroundPrimaryTransparent)
                    .border(2.px, LineStyle.Solid, RetroColor.steelBlue.copy(alpha = 95))
                    .borderRadius(4.px)
                    .padding(1.1.cssRem)
            ) {
                Column(modifier = Modifier.fillMaxWidth().gap(0.6.cssRem)) {
                    GuideH3("HoloMarket Technical Specifications (v${HoloMarketGuideInfo.LATEST_VERSION})")
                    Ul(
                        attrs = Modifier
                            .margin(0.px)
                            .padding(left = 1.4.cssRem)
                            .fontSize(1.03.cssRem)
                            .lineHeight(1.6)
                            .color(RetroColor.cream)
                            .toAttrs()
                    ) {
                        Li { Text("Minimum Android Version: Android 1.5 Cupcake (minSdkVersion 3 / API 3)") }
                        Li { Text("APK Size: ${HoloMarketGuideInfo.LATEST_APK_SIZE} (664,568 bytes for HoloMarket-v${HoloMarketGuideInfo.LATEST_VERSION}.apk)") }
                        Li { Text("Google Play Services: Not required (zero proprietary Google dependencies)") }
                        Li { Text("Network Transport: Legacy-compatible HTTP/JSON protocol (no TLS 1.2/1.3 or ISRG Root X1 required)") }
                        Li { Text("License & Transparency: Open-source client published on GitHub under neotica/HoloMarket") }
                    }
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
                Text("See how HoloMarket stacks up in our ")
                Link(
                    text = "best app stores for old Android phones comparison",
                    path = HoloMarketGuideInfo.ROUTE_BEST_STORES,
                    modifier = Modifier.color(RetroColor.skyBlue)
                )
                Text(", or follow our ")
                Link(
                    text = "step-by-step guide to install apps without Google Play Store",
                    path = HoloMarketGuideInfo.ROUTE_HOW_TO_INSTALL,
                    modifier = Modifier.color(RetroColor.skyBlue)
                )
                Text(".")
            }
        }
    }
}
