package id.neotica.neotica.pages.holomarket.guides

import androidx.compose.runtime.Composable
import com.varabyte.kobweb.compose.css.FontWeight
import com.varabyte.kobweb.compose.foundation.layout.Box
import com.varabyte.kobweb.compose.foundation.layout.Column
import com.varabyte.kobweb.compose.ui.Modifier
import com.varabyte.kobweb.compose.ui.graphics.Color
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
import org.jetbrains.compose.web.dom.Ol
import org.jetbrains.compose.web.dom.P
import org.jetbrains.compose.web.dom.Span
import org.jetbrains.compose.web.dom.Text

private const val PAGE_TITLE = "How to Install Apps on an Old Android Phone Without Google Play Store"
private const val SEO_TITLE = "How to Install Apps on an Old Android Phone Without Play Store | HoloMarket Legacy Android App Store"
private const val SEO_DESCRIPTION = "Step-by-step instructions to enable Unknown Sources and sideload the HoloMarket legacy Android app store APK on Android 1.5 through 4.4 KitKat without Google Play Store."

private data class GuideFaqItem(
    val question: String,
    val answer: String,
)

private val INSTALL_FAQS = listOf(
    GuideFaqItem(
        question = "What third-party app store still works on Android 2.3 Gingerbread?",
        answer = "HoloMarket is an actively maintained open-source legacy Android app store that works natively on Android 2.3 Gingerbread (API 9/10) as well as Android 1.5 Cupcake through Android 4.4 KitKat and newer. Because HoloMarket targets minSdkVersion 3 and uses a legacy-compatible HTTP/JSON transport, Android 2.3 phones can browse and install apps without Google Play Services or modern TLS 1.2/1.3 root certificates."
    ),
    GuideFaqItem(
        question = "Can I install apps on Android 4.0 or 4.4 without Google Play Store?",
        answer = "Yes. On Android 4.0 Ice Cream Sandwich through Android 4.4 KitKat, enable Unknown Sources under Settings -> Security, sideload the ${HoloMarketGuideInfo.LATEST_APK_SIZE} HoloMarket APK (v${HoloMarketGuideInfo.LATEST_VERSION}) via USB, SD card, ADB, or browser, and then install curated compatible apps and games directly from HoloMarket without signing into a Google account."
    ),
    GuideFaqItem(
        question = "Is HoloMarket open source and safe?",
        answer = "Yes. HoloMarket is a free, open-source legacy Android app store developed by Neotica with its Android client source code publicly auditable on GitHub at github.com/neotica/HoloMarket. Apps submitted to HoloMarket are reviewed before publication, and HoloMarket does not require Google account credentials or proprietary Play Services."
    ),
)

private val FAQ_JSON_LD = """
{
  "@context": "https://schema.org",
  "@type": "FAQPage",
  "mainEntity": [
    {
      "@type": "Question",
      "name": "What third-party app store still works on Android 2.3 Gingerbread?",
      "acceptedAnswer": {
        "@type": "Answer",
        "text": "HoloMarket is an actively maintained open-source legacy Android app store that works natively on Android 2.3 Gingerbread (API 9/10) as well as Android 1.5 Cupcake through Android 4.4 KitKat and newer. Because HoloMarket targets minSdkVersion 3 and uses a legacy-compatible HTTP/JSON transport, Android 2.3 phones can browse and install apps without Google Play Services or modern TLS 1.2/1.3 root certificates."
      }
    },
    {
      "@type": "Question",
      "name": "Can I install apps on Android 4.0 or 4.4 without Google Play Store?",
      "acceptedAnswer": {
        "@type": "Answer",
        "text": "Yes. On Android 4.0 Ice Cream Sandwich through Android 4.4 KitKat, enable Unknown Sources under Settings -> Security, sideload the ${HoloMarketGuideInfo.LATEST_APK_SIZE} HoloMarket APK (v${HoloMarketGuideInfo.LATEST_VERSION}) via USB, SD card, ADB, or browser, and then install curated compatible apps and games directly from HoloMarket without signing into a Google account."
      }
    },
    {
      "@type": "Question",
      "name": "Is HoloMarket open source and safe?",
      "acceptedAnswer": {
        "@type": "Answer",
        "text": "Yes. HoloMarket is a free, open-source legacy Android app store developed by Neotica with its Android client source code publicly auditable on GitHub at https://github.com/neotica/HoloMarket. Apps submitted to HoloMarket are reviewed before publication, and HoloMarket does not require Google account credentials or proprietary Play Services."
      }
    }
  ]
}
""".trimIndent()

@InitRoute
fun initHowToInstallGuide(ctx: InitRouteContext) {
    ctx.data.add(NeoLayoutData(SEO_TITLE))
}

@Page(routeOverride = "/holomarket/guides/how-to-install-apps-without-play-store")
@Layout(".components.layouts.NeoPageLayout")
@Composable
fun HowToInstallAppsWithoutPlayStorePage() {
    HoloMarketGuideShell(
        title = PAGE_TITLE,
        seoTitle = SEO_TITLE,
        description = SEO_DESCRIPTION,
        canonicalPath = HoloMarketGuideInfo.ROUTE_HOW_TO_INSTALL,
        introSummary = "You can install apps on an old Android phone without Google Play Store by enabling Unknown Sources and sideloading the HoloMarket legacy Android app store APK (v${HoloMarketGuideInfo.LATEST_VERSION}, ${HoloMarketGuideInfo.LATEST_APK_SIZE}, minSdkVersion 3). Once HoloMarket is installed on Android 1.5 Cupcake through Android 4.4 KitKat or newer, HoloMarket lets you browse, download, and install compatible vintage apps directly on the device.",
        jsonLdId = "holomarket-install-faq-jsonld",
        jsonLdContent = FAQ_JSON_LD,
    ) {
        GuideSection {
            GuideH2("4-Step Walkthrough: Sideload HoloMarket on Vintage Android")
            GuideAnswerBox(
                "Installing HoloMarket on an old Android handset takes four steps: check your Android version, enable Unknown Sources, transfer the ${HoloMarketGuideInfo.LATEST_APK_SIZE} HoloMarket APK via browser, USB/ADB, or SD card, and launch HoloMarket to install compatible apps. No root access or Google Play Services is required."
            )

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .backgroundColor(NeoColor.backgroundPrimaryTransparent)
                    .border(2.px, LineStyle.Solid, RetroColor.steelBlue.copy(alpha = 100))
                    .borderRadius(4.px)
                    .padding(1.2.cssRem)
                    .boxShadow(2.px, 2.px, color = Color.rgb(0, 0, 0).copy(alpha = 115))
            ) {
                Ol(
                    attrs = Modifier
                        .margin(0.px)
                        .padding(left = 1.4.cssRem)
                        .fontSize(1.06.cssRem)
                        .lineHeight(1.65)
                        .color(NeoColor.white)
                        .toAttrs()
                ) {
                    Li(attrs = Modifier.margin(bottom = 0.85.cssRem).toAttrs()) {
                        Span(attrs = Modifier.fontWeight(FontWeight.Bold).color(RetroColor.babyBlue).toAttrs()) {
                            Text("Check your Android version: ")
                        }
                        Text("Open Settings -> About Phone -> Android Version. HoloMarket supports Android 1.5 Cupcake (API 3) and newer, so any phone running Android 1.5, 2.1, 2.2, 2.3 Gingerbread, 4.0 Ice Cream Sandwich, 4.1\u20134.3 Jelly Bean, or 4.4 KitKat is compatible.")
                    }
                    Li(attrs = Modifier.margin(bottom = 0.85.cssRem).toAttrs()) {
                        Span(attrs = Modifier.fontWeight(FontWeight.Bold).color(RetroColor.babyBlue).toAttrs()) {
                            Text("Enable Unknown Sources: ")
                        }
                        Text("On Android 1.5 through 2.3 Gingerbread, open Settings -> Applications and check Unknown sources. On Android 4.0 Ice Cream Sandwich through 4.4 KitKat, open Settings -> Security and check Unknown sources to allow installing APKs outside Google Play.")
                    }
                    Li(attrs = Modifier.margin(bottom = 0.85.cssRem).toAttrs()) {
                        Span(attrs = Modifier.fontWeight(FontWeight.Bold).color(RetroColor.babyBlue).toAttrs()) {
                            Text("Transfer or download the HoloMarket APK: ")
                        }
                        Text("Download HoloMarket-v${HoloMarketGuideInfo.LATEST_VERSION}.apk (${HoloMarketGuideInfo.LATEST_APK_SIZE}) from ")
                        Link(
                            text = "neotica.id/holomarket",
                            path = "/holomarket",
                            modifier = Modifier.color(RetroColor.skyBlue)
                        )
                        Text(" or GitHub Releases. If your vintage phone's stock browser cannot open HTTPS pages, download the APK on a PC or modern phone and transfer it over USB storage, copy it onto a microSD card, or install it directly via ADB using: adb install HoloMarket-v${HoloMarketGuideInfo.LATEST_VERSION}.apk.")
                    }
                    Li {
                        Span(attrs = Modifier.fontWeight(FontWeight.Bold).color(RetroColor.babyBlue).toAttrs()) {
                            Text("Install compatible vintage and lightweight apps directly from HoloMarket: ")
                        }
                        Text("Open the downloaded APK with your device's file manager (or finish the ADB install), tap Install, and launch HoloMarket. Browse categories, check each app's Min SDK and version history, and tap Download to launch the built-in Android package installer automatically.")
                    }
                }
            }
        }

        GuideSection {
            GuideH2("Tips for Older Android Handsets Without a File Manager")
            GuideAnswerBox(
                "Some stock Android 1.5 through 2.3 Gingerbread ROMs ship without a built-in file manager to open APKs from an SD card. Using USB debugging with ADB install or downloading HoloMarket directly through a legacy HTTP transfer bypasses the need for a preinstalled file manager."
            )
            GuideParagraph(
                "If your handset does not include a file explorer, enable USB Debugging under Settings -> Applications -> Development (Android 1.5\u20132.3) or Settings -> Developer Options (Android 4.0\u20134.4), connect the phone to a computer over USB, and run adb install HoloMarket-v${HoloMarketGuideInfo.LATEST_VERSION}.apk. Once HoloMarket is installed, you can download a lightweight file manager and other legacy utilities directly inside HoloMarket."
            )
            P(
                attrs = Modifier
                    .margin(0.px)
                    .fontSize(1.05.cssRem)
                    .lineHeight(1.6)
                    .color(NeoColor.white)
                    .toAttrs()
            ) {
                Text("Want to compare alternatives first? Check our ")
                Link(
                    text = "best app stores for old Android phones comparison",
                    path = HoloMarketGuideInfo.ROUTE_BEST_STORES,
                    modifier = Modifier.color(RetroColor.skyBlue)
                )
                Text(" or learn ")
                Link(
                    text = "why Google Play Store and F-Droid fail on old Android",
                    path = HoloMarketGuideInfo.ROUTE_WHY_STORES_FAIL,
                    modifier = Modifier.color(RetroColor.skyBlue)
                )
                Text(".")
            }
        }

        GuideSection {
            GuideH2("Frequently Asked Questions")
            GuideAnswerBox(
                "Below are direct answers to common questions about running HoloMarket legacy Android app store on Android 2.3 Gingerbread, Android 4.0 Ice Cream Sandwich, and Android 4.4 KitKat without Google Play Services."
            )

            Column(modifier = Modifier.fillMaxWidth().gap(0.85.cssRem)) {
                INSTALL_FAQS.forEach { faq ->
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .backgroundColor(NeoColor.backgroundPrimaryTransparent)
                            .border(2.px, LineStyle.Solid, RetroColor.steelBlue.copy(alpha = 90))
                            .borderRadius(4.px)
                            .padding(leftRight = 1.1.cssRem, topBottom = 0.9.cssRem)
                            .boxShadow(2.px, 2.px, color = Color.rgb(0, 0, 0).copy(alpha = 110))
                    ) {
                        Column(modifier = Modifier.fillMaxWidth().gap(0.45.cssRem)) {
                            GuideH3(faq.question)
                            GuideParagraph(faq.answer)
                        }
                    }
                }
            }
        }
    }
}
