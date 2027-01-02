package id.neotica.neotica.pages.minidroid

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import com.varabyte.kobweb.compose.css.Cursor
import com.varabyte.kobweb.compose.css.FontWeight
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
import kotlinx.browser.window
import org.jetbrains.compose.web.css.DisplayStyle
import org.jetbrains.compose.web.css.FlexWrap
import org.jetbrains.compose.web.css.LineStyle
import org.jetbrains.compose.web.css.cssRem
import org.jetbrains.compose.web.css.percent
import org.jetbrains.compose.web.css.px
import org.jetbrains.compose.web.dom.Span
import org.jetbrains.compose.web.dom.Text

private data class AndroidEra(
    val version: String,
    val codename: String,
    val experience: String,
    val display: String,
)

private val AndroidEras = listOf(
    AndroidEra("Android M3", "Sooner", "Pre-release 2007 Android with a D-Pad and QVGA display", "320\u00D7240"),
    AndroidEra("Android 1.0", "Base", "The first public Android release", "320\u00D7480"),
    AndroidEra("Android 1.5", "Cupcake", "Where Android's on-screen keyboard and widgets began", "320\u00D7480"),
    AndroidEra("Android 1.6", "Donut", "Classic 2009 Android with Quick Search Box & WVGA era roots", "320\u00D7480"),
    AndroidEra("Android 2.1", "Eclair", "Live wallpapers, revamped launcher, and early HTML5 browser", "320\u00D7480"),
    AndroidEra("Android 2.2", "Froyo", "Faster Dalvik JIT and classic 2010 Android apps", "320\u00D7480"),
    AndroidEra("Android 2.3", "Gingerbread", "The iconic black-and-green peak of early Android", "320\u00D7480"),
    AndroidEra("Android 3.2", "Honeycomb", "Android's rare, futuristic tablet-only Holo UI", "1024\u00D7600"),
    AndroidEra("Android 4.0", "Ice Cream Sandwich", "Unified Holo design and ARMv7 app support", "480\u00D7800"),
    AndroidEra("Android Wear 4.4W", "MiniWear", "Round smartwatch Android with software-rendered UI", "320\u00D7320"),
    AndroidEra("Wear OS 7.1", "MiniWear 7.1", "Android Wear 2.0 / Nougat smartwatch build", "320\u00D7320"),
    AndroidEra("NeoticaOS 1.6", "Neotica Donut", "Custom AOSP firmware with Neotica UI, apps & OTA updates", "320\u00D7480"),
    AndroidEra("NeoticaOS 2.2", "Neotica Froyo", "Custom AOSP Froyo with Neotica apps & OTA updates", "320\u00D7480"),
    AndroidEra("Android 4.1.2", "Jelly Bean", "macOS only \u00B7 desktop target with on-demand SDK ROM download", "480\u00D7800"),
    AndroidEra("Android 4.2.2", "Jelly Bean", "macOS only \u00B7 desktop target with on-demand SDK ROM download", "480\u00D7800"),
    AndroidEra("Android 4.4.2", "KitKat", "macOS only \u00B7 desktop target with on-demand SDK ROM download", "480\u00D7800"),
)

val MiniDroidCardStyle = CssStyle.base {
    Modifier
        .backgroundColor(NeoColor.backgroundPrimaryTransparent)
        .border(2.px, LineStyle.Solid, RetroColor.steelBlue.copy(alpha = 90))
        .borderRadius(4.px)
        .padding(1.2.cssRem)
        .gap(0.6.cssRem)
        .boxShadow(2.px, 2.px, color = Color.rgb(0, 0, 0).copy(alpha = 115))
}

@InitRoute
fun initMiniDroidPage(ctx: InitRouteContext) {
    ctx.data.add(NeoLayoutData("MiniDroid \u2014 Classic Android & NeoticaOS on Android and macOS", "/minidroid"))
}

@Page(routeOverride = "/minidroid")
@Layout(".components.layouts.NeoPageLayout")
@Composable
fun MiniDroidPage() {
    LaunchedEffect(Unit) {
        val head = window.document.head ?: return@LaunchedEffect

        val pageTitle = "MiniDroid \u2014 Classic Android & NeoticaOS on Android and macOS"
        val pageDescription =
            "Run classic 32-bit Android from Android M3 Sooner through Ice Cream Sandwich, Android Wear, and custom NeoticaOS on modern Android phones and Apple Silicon Macs \u2014 no root required."

        head.querySelector("meta[name='description']")?.setAttribute("content", pageDescription)

        val existing = head.querySelectorAll("meta[property^='og:']")
        for (i in 0 until existing.length) {
            existing.item(i)?.let { head.removeChild(it) }
        }

        fun injectMeta(property: String, content: String) {
            head.appendChild(window.document.createElement("meta").apply {
                setAttribute("property", property)
                setAttribute("content", content)
            })
        }
        injectMeta("og:title", pageTitle)
        injectMeta("og:description", pageDescription)
        injectMeta("og:type", "website")
        injectMeta("og:url", "https://neotica.id/minidroid")
        injectMeta("og:image", "https://neotica.id${NeoResources.MINIDROID_SS_1}")

        head.querySelector("link[rel='canonical']")?.let { head.removeChild(it) }
        head.appendChild(window.document.createElement("link").apply {
            setAttribute("rel", "canonical")
            setAttribute("href", "https://neotica.id/minidroid")
        })
    }

    Column(
        modifier = Modifier
            .retroStarfield()
            .fillMaxSize()
            .padding(leftRight = 1.5.cssRem, topBottom = 1.2.cssRem)
            .overflow(Overflow.Auto)
            .gap(1.5.cssRem)
            .fontFamily("VT323", "monospace"),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        HeroSection()

        RainbowDivider()

        ScreenshotSection()

        RainbowDivider()

        WhyMiniDroidSection()

        RainbowDivider()

        ChooseYourEraSection()

        RainbowDivider()

        HighlightsSection()

        RainbowDivider()

        RequirementsSection()

        RainbowDivider()

        GettingStartedSection()

        RainbowDivider()

        FaqSection()
    }
}

@Composable
private fun HeroSection() {
    Column(
        modifier = Modifier.fillMaxWidth().maxWidth(760.px).gap(0.9.cssRem),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        SpanText(
            text = "\u2726  MiniDroid  \u2726",
            modifier = Modifier
                .fontSize(3.cssRem)
                .fontWeight(FontWeight.Bold)
                .color(RetroColor.babyBlue)
                .textAlign(TextAlign.Center)
                .textShadow(3.px, 3.px, color = RetroColor.navy.copy(alpha = 200))
        )

        SpanText(
            text = "Classic 32-bit Android and NeoticaOS, on Android phones and Apple Silicon Macs.",
            modifier = Modifier
                .fontSize(1.25.cssRem)
                .fontWeight(FontWeight.Bold)
                .color(RetroColor.cyan)
                .textAlign(TextAlign.Center)
        )

        NeoText(
            text = "MiniDroid brings the golden era of Android \u2014 from Android M3 Sooner and Android 1.0 through Honeycomb, Ice Cream Sandwich, Android Wear, Wear OS 7.1, and custom NeoticaOS Donut & Froyo \u2014 back to life on modern 64-bit Android phones (Android 9+) and Apple Silicon Macs (macOS 14+). Install an APK or launch the desktop app and boot a real classic Android OS in seconds.",
            modifier = Modifier
                .fontSize(1.05.cssRem)
                .textAlign(TextAlign.Center)
                .lineHeight(1.6)
                .maxWidth(680.px)
        )

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .margin(top = 0.4.cssRem)
                .gap(1.cssRem)
                .flexWrap(FlexWrap.Wrap),
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Link(
                path = NeoResources.MINIDROID_RELEASES_URL,
                modifier = Modifier
                    .retroBevel(RetroColor.babyBlue)
                    .padding(leftRight = 1.6.cssRem, topBottom = 0.6.cssRem)
                    .cursor(Cursor.Pointer)
                    .textDecorationLine(TextDecorationLine.None)
            ) {
                SpanText(
                    text = "\u2B07  Download Latest Release",
                    modifier = Modifier
                        .fontSize(1.25.cssRem)
                        .fontWeight(FontWeight.Bold)
                        .color(NeoColor.backgroundPrimary)
                        .textDecorationLine(TextDecorationLine.None)
                )
            }

            Link(
                path = NeoResources.MINIDROID_REPO_URL,
                modifier = Modifier
                    .retroBevel(RetroColor.steelBlue)
                    .padding(leftRight = 1.6.cssRem, topBottom = 0.6.cssRem)
                    .cursor(Cursor.Pointer)
                    .textDecorationLine(TextDecorationLine.None)
            ) {
                SpanText(
                    text = "View Source on GitHub",
                    modifier = Modifier
                        .fontSize(1.25.cssRem)
                        .fontWeight(FontWeight.Bold)
                        .color(NeoColor.backgroundPrimary)
                        .textDecorationLine(TextDecorationLine.None)
                )
            }
        }
    }
}

@Composable
private fun ScreenshotSection() {
    Column(
        modifier = Modifier.fillMaxWidth().maxWidth(760.px).gap(0.8.cssRem),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        SectionHeading("Screenshot", accent = RetroColor.steelBlue)

        SpanText(
            text = "MiniDroid 1.6 (Donut) running at 320\u00D7480 with HoloMarket pre-installed",
            modifier = Modifier
                .fontSize(0.95.cssRem)
                .color(RetroColor.skyBlue)
                .textAlign(TextAlign.Center)
        )

        Box(
            modifier = Modifier
                .width(260.px)
                .maxWidth(100.percent)
                .backgroundColor(NeoColor.backgroundPrimaryTransparent)
                .border(2.px, LineStyle.Solid, RetroColor.steelBlue.copy(alpha = 120))
                .borderRadius(8.px)
                .overflow(Overflow.Hidden)
                .boxShadow(3.px, 3.px, color = Color.rgb(0, 0, 0).copy(alpha = 140))
        ) {
            Image(
                NeoResources.MINIDROID_SS_1,
                "MiniDroid running Android 1.6 Donut",
                Modifier.fillMaxWidth().display(DisplayStyle.Block)
            )
        }
    }
}

@Composable
private fun WhyMiniDroidSection() {
    Column(
        modifier = Modifier.fillMaxWidth().maxWidth(760.px).gap(1.cssRem),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        SectionHeading("Why MiniDroid?", accent = RetroColor.skyBlue)

        NeoText(
            text = "Newer flagship Android phones have dropped hardware support for 32-bit ARM apps, leaving over a decade of early Android history and classic .apk software unplayable \u2014 even in standard container apps.",
            modifier = Modifier.fontSize(1.0.cssRem).lineHeight(1.7).textAlign(TextAlign.Center)
        )

        NeoText(
            text = "MiniDroid embeds a custom QEMU 11 Goldfish ARM emulator directly inside a standalone Android app and a native SwiftUI macOS app. That means it runs genuine 32-bit classic Android systems, apps, and custom NeoticaOS firmware on modern arm64-v8a Android 9+ phones and Apple Silicon Macs, with no root and no manual Linux setup.",
            modifier = Modifier.fontSize(1.0.cssRem).lineHeight(1.7).textAlign(TextAlign.Center)
        )
    }
}

@Composable
private fun ChooseYourEraSection() {
    Column(
        modifier = Modifier.fillMaxWidth().maxWidth(760.px).gap(1.cssRem),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        SectionHeading("Choose Your Era", accent = RetroColor.babyBlue)

        NeoText(
            text = "Every Android version ships as its own standalone app with a unique package ID and a matching dessert badge on its launcher icon, so you can install and switch between multiple eras side-by-side. Thirteen flavors run on Android 9+ phones; the macOS desktop app runs all thirteen plus three desktop-only Jelly Bean and KitKat targets (marked below):",
            modifier = Modifier.fontSize(1.0.cssRem).lineHeight(1.6).textAlign(TextAlign.Center)
        )

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .backgroundColor(NeoColor.backgroundPrimaryTransparent)
                .border(2.px, LineStyle.Solid, RetroColor.steelBlue.copy(alpha = 90))
                .borderRadius(4.px)
                .padding(1.cssRem)
                .overflow(Overflow.Auto)
                .boxShadow(2.px, 2.px, color = Color.rgb(0, 0, 0).copy(alpha = 115))
        ) {
            Column(
                modifier = Modifier.fillMaxWidth().minWidth(560.px).gap(0.35.cssRem)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .backgroundColor(RetroColor.navy.copy(alpha = 120))
                        .padding(leftRight = 0.6.cssRem, topBottom = 0.35.cssRem)
                        .gap(0.8.cssRem),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    SpanText(
                        text = "Version",
                        modifier = Modifier.width(110.px).fontSize(0.95.cssRem).fontWeight(FontWeight.Bold).color(RetroColor.cyan)
                    )
                    SpanText(
                        text = "Codename",
                        modifier = Modifier.width(135.px).fontSize(0.95.cssRem).fontWeight(FontWeight.Bold).color(RetroColor.cyan)
                    )
                    SpanText(
                        text = "Experience",
                        modifier = Modifier.weight(1).fontSize(0.95.cssRem).fontWeight(FontWeight.Bold).color(RetroColor.cyan)
                    )
                    SpanText(
                        text = "Display",
                        modifier = Modifier.width(80.px).fontSize(0.95.cssRem).fontWeight(FontWeight.Bold).color(RetroColor.cyan).textAlign(TextAlign.End)
                    )
                }

                AndroidEras.forEachIndexed { index, era ->
                    val stripe = if (index % 2 == 0) RetroColor.steelBlue.copy(alpha = 22) else RetroColor.navy.copy(alpha = 22)
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .backgroundColor(stripe)
                            .padding(leftRight = 0.6.cssRem, topBottom = 0.35.cssRem)
                            .gap(0.8.cssRem),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        SpanText(
                            text = era.version,
                            modifier = Modifier.width(110.px).fontSize(0.95.cssRem).fontWeight(FontWeight.Bold).color(RetroColor.babyBlue)
                        )
                        SpanText(
                            text = era.codename,
                            modifier = Modifier.width(135.px).fontSize(0.95.cssRem).color(RetroColor.cream)
                        )
                        NeoText(
                            text = era.experience,
                            modifier = Modifier.weight(1).fontSize(0.9.cssRem).lineHeight(1.4)
                        )
                        SpanText(
                            text = era.display,
                            modifier = Modifier.width(80.px).fontSize(0.9.cssRem).color(RetroColor.skyBlue).textAlign(TextAlign.End)
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun HighlightsSection() {
    Column(
        modifier = Modifier.fillMaxWidth().maxWidth(760.px).gap(1.cssRem),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        SectionHeading("Highlights", accent = RetroColor.skyBlue)

        Column(modifier = Modifier.fillMaxWidth().gap(0.9.cssRem)) {
            Column(modifier = MiniDroidCardStyle.toModifier().fillMaxWidth()) {
                Span(
                    attrs = Modifier
                        .fontSize(1.15.cssRem)
                        .fontWeight(FontWeight.Bold)
                        .color(RetroColor.babyBlue)
                        .toAttrs()
                ) {
                    Text("Pre-installed ")
                    Link(
                        text = "HoloMarket",
                        path = "https://github.com/neotica/HoloMarket",
                        modifier = Modifier
                            .fontSize(1.15.cssRem)
                            .fontWeight(FontWeight.Bold)
                            .color(RetroColor.cyan)
                    )
                }
                NeoText(
                    text = "Comes built into the ROM and pinned right on the Home screen next to Browser, so you can browse and install retro Android apps right away.",
                    modifier = Modifier.fontSize(0.95.cssRem).lineHeight(1.6)
                )
            }

            HighlightCard(
                title = "NeoticaOS OTA Firmware Updates",
                description = "NeoticaOS 1.6 and 2.2 automatically check the neotica-systems/NeoticaOS GitHub Releases for newer firmware, verify SHA-256 checksums, update the kernel and system images while preserving /data and /sdcard, and reboot \u2014 no MiniDroid rebuild needed."
            )

            HighlightCard(
                title = "Native macOS Desktop App",
                description = "The Apple Silicon macOS app includes a unified Hub, multi-window emulator, on-demand ROM downloads, Retina canvas, interactive HTC Dream Black/White skins, physical keyboard and trackball scrolling, AVAudioEngine sound, drag-and-drop APK install, and live Logcat."
            )

            HighlightCard(
                title = "Automatic ADB for Android Studio (macOS)",
                description = "While a flavor is running, MiniDroid registers 127.0.0.1:<adbPort> with the host ADB server automatically \u2014 Android Studio and adb devices see it as a network device with no manual adb connect. Toggle auto-connect, reconnect, or copy the adb connect command from the toolbar ADB menu."
            )

            HighlightCard(
                title = "MiniDroid Hub Launcher",
                description = "A lightweight companion launcher that lists all 13 mobile flavors, shows installed versions and update status against the latest release, highlights running VMs in real time, and launches any installed flavor in one tap."
            )

            HighlightCard(
                title = "Live Internet, Audio & Sensors",
                description = "Connects straight through your phone's Wi-Fi or mobile data, plays full stereo sound, and mirrors your phone's accelerometer and screen rotation (with an in-app Rotation Lock toggle)."
            )

            HighlightCard(
                title = "One-Tap APK Installer & File Sharing",
                description = "Pick any shared folder on your phone to install .apk files into the classic OS, move files back and forth, or browse your shared folder from the classic Browser."
            )

            HighlightCard(
                title = "Expandable Storage",
                description = "Ships with 512 MB of internal storage and a resizable virtual SD card (256 MB, 512 MB, 1 GB, or 2 GB)."
            )

            HighlightCard(
                title = "Built for Touchscreens",
                description = "Dedicated Back, Home, Menu, and Recent hardware buttons right below the screen, an emulated D-Pad, Fullscreen mode (exit anytime with your phone's Back button or swipe gesture), one-tap PNG Screenshots saved to Pictures/MiniDroid/, MP4 Screen Recording with guest audio saved to Movies/MiniDroid/, and a built-in Logcat viewer for retro app tinkering."
            )
        }
    }
}

@Composable
private fun HighlightCard(title: String, description: String) {
    Column(modifier = MiniDroidCardStyle.toModifier().fillMaxWidth()) {
        SpanText(
            text = title,
            modifier = Modifier
                .fontSize(1.15.cssRem)
                .fontWeight(FontWeight.Bold)
                .color(RetroColor.babyBlue)
        )
        NeoText(
            text = description,
            modifier = Modifier.fontSize(0.95.cssRem).lineHeight(1.6)
        )
    }
}

@Composable
private fun RequirementsSection() {
    Column(
        modifier = Modifier.fillMaxWidth().maxWidth(760.px).gap(1.cssRem),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        SectionHeading("Requirements", accent = RetroColor.royalBlue)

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
                RequirementRow("Android Host", "Android 9 (Pie) or newer, arm64-v8a", 0)
                RequirementRow("macOS Desktop", "Apple Silicon (arm64), macOS 14 or newer", 1)
                RequirementRow("Root", "Not required", 2)
                RequirementRow("Storage", "~1\u20132 GB free per installed flavor", 3)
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
            .padding(leftRight = 0.6.cssRem, topBottom = 0.25.cssRem),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        SpanText(
            text = label,
            modifier = Modifier
                .fontSize(0.95.cssRem)
                .fontWeight(FontWeight.Bold)
                .color(RetroColor.skyBlue)
                .weight(1)
        )
        NeoText(
            text = value,
            modifier = Modifier.fontSize(0.95.cssRem).textAlign(TextAlign.End)
        )
    }
}

@Composable
private fun GettingStartedSection() {
    Column(
        modifier = Modifier.fillMaxWidth().maxWidth(760.px).gap(1.cssRem),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        SectionHeading("Getting Started", accent = RetroColor.skyBlue)

        Column(modifier = MiniDroidCardStyle.toModifier().fillMaxWidth().gap(0.6.cssRem)) {
            Span(
                attrs = Modifier
                    .fontSize(0.95.cssRem)
                    .color(NeoColor.white)
                    .lineHeight(1.6)
                    .toAttrs()
            ) {
                Text("1. Open the ")
                Link(
                    text = "MiniDroid Releases",
                    path = NeoResources.MINIDROID_RELEASES_URL,
                    modifier = Modifier
                        .fontSize(0.95.cssRem)
                        .fontWeight(FontWeight.Bold)
                        .color(RetroColor.skyBlue)
                )
                Text(" page and download MiniDroid-Hub-v*.apk (recommended) or an individual flavor APK for Android \u2014 or the MiniDroid-v*-macos-arm64.dmg for Apple Silicon Macs. Verify downloads against SHA256SUMS.txt.")
            }
            NeoText(
                text = "2. Install the APK and launch it, or drag MiniDroid.app to /Applications and run xattr -cr /Applications/MiniDroid.app once on first launch.",
                modifier = Modifier.fontSize(0.95.cssRem).lineHeight(1.6)
            )
            NeoText(
                text = "3. Wait a few seconds on first launch while the virtual disk images are prepared \u2014 then tap Menu to unlock and explore! NeoticaOS flavors can install future firmware updates from inside the app.",
                modifier = Modifier.fontSize(0.95.cssRem).lineHeight(1.6)
            )
        }
    }
}

@Composable
private fun FaqSection() {
    Column(
        modifier = Modifier.fillMaxWidth().maxWidth(760.px).gap(1.cssRem).padding(bottom = 1.5.cssRem),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        SectionHeading("Frequently Asked Questions", accent = RetroColor.babyBlue)

        Column(modifier = Modifier.fillMaxWidth().gap(0.9.cssRem)) {
            FaqCard(
                question = "Can I install multiple Android versions at the same time?",
                answer = "Yes. Each flavor uses its own package ID (id.neotica.minidroid.<codename>) and isolated internal ports, so you can install Sooner, Android 1.0, Cupcake, Donut, Froyo, Gingerbread, Honeycomb, ICS, MiniWear, MiniWear 7.1, and NeoticaOS side-by-side. The macOS app also adds desktop-only Jelly Bean and KitKat."
            )

            FaqCard(
                question = "Do I need root or a PC?",
                answer = "No. Android flavors run completely on-device inside the MiniDroid app, and the macOS app runs natively on Apple Silicon without a separate PC or Linux VM."
            )

            FaqCard(
                question = "Can I use Android Studio or adb with MiniDroid?",
                answer = "On macOS, yes. While a flavor is running, MiniDroid automatically registers 127.0.0.1:<adbPort> with the host ADB server, so Android Studio and adb devices see it as a network device with no manual adb connect. The toolbar ADB menu shows live status and lets you toggle auto-connect, reconnect, or copy the adb connect command."
            )

            FaqCard(
                question = "How do NeoticaOS firmware updates work?",
                answer = "NeoticaOS 1.6 and 2.2 check neotica-systems/NeoticaOS GitHub Releases for newer firmware, verify SHA-256 checksums, and update kernel-qemu, ramdisk.img, and system.img while preserving /data and /sdcard. You can also import a local NeoticaOS .tar.gz archive in the macOS Hub."
            )

            FaqCard(
                question = "Will 3D OpenGL ES 2.0 games work?",
                answer = "MiniDroid uses software rendering, so 2D apps, retro utilities, browsers, and classic OpenGL ES 1.x apps work best. Heavy 3D games requiring hardware OpenGL ES 2.0 acceleration are currently not supported."
            )

            Column(modifier = MiniDroidCardStyle.toModifier().fillMaxWidth()) {
                SpanText(
                    text = "Is MiniDroid open source?",
                    modifier = Modifier
                        .fontSize(1.1.cssRem)
                        .fontWeight(FontWeight.Bold)
                        .color(RetroColor.babyBlue)
                )
                Span(
                    attrs = Modifier
                        .fontSize(0.95.cssRem)
                        .color(NeoColor.white)
                        .lineHeight(1.6)
                        .toAttrs()
                ) {
                    Text("Yes! The full source code, Goldfish QEMU patches, and automated build workflows are available on ")
                    Link(
                        text = "GitHub",
                        path = NeoResources.MINIDROID_REPO_URL,
                        modifier = Modifier
                            .fontSize(0.95.cssRem)
                            .fontWeight(FontWeight.Bold)
                            .color(RetroColor.skyBlue)
                    )
                    Text(".")
                }
            }
        }
    }
}

@Composable
private fun FaqCard(question: String, answer: String) {
    Column(modifier = MiniDroidCardStyle.toModifier().fillMaxWidth()) {
        SpanText(
            text = question,
            modifier = Modifier
                .fontSize(1.1.cssRem)
                .fontWeight(FontWeight.Bold)
                .color(RetroColor.babyBlue)
        )
        NeoText(
            text = answer,
            modifier = Modifier.fontSize(0.95.cssRem).lineHeight(1.6)
        )
    }
}

@Composable
private fun SectionHeading(text: String, accent: Color = RetroColor.skyBlue) {
    SpanText(
        text = "\u2726  $text  \u2726",
        modifier = Modifier
            .fontSize(1.6.cssRem)
            .fontWeight(FontWeight.Bold)
            .color(accent)
            .textAlign(TextAlign.Center)
            .fillMaxWidth()
            .textShadow(2.px, 2.px, color = Color.rgb(0, 0, 0).copy(alpha = 153))
    )
}
