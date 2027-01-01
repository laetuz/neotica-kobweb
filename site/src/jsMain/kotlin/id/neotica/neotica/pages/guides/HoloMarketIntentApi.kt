package id.neotica.neotica.pages.guides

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
import org.jetbrains.compose.web.dom.P
import org.jetbrains.compose.web.dom.Text
import org.jetbrains.compose.web.dom.Ul

private const val PAGE_TITLE = "HoloMarket External Intent API"
private const val SEO_TITLE = "HoloMarket External Intent API (Open My Apps & App Detail) | HoloMarket Legacy Android App Store"
private const val SEO_DESCRIPTION = "Integrate with HoloMarket from another Android app using the holomarket://my-apps deep link or OPEN_MY_APPS intent action. No permissions, no login, one-way API."

private const val NOTE_CONTRACT = """
HoloMarket exposes a public intent API that lets other Android apps open My Apps and optionally jump directly to an app's detail page. A typical use case is an in-app "Check for update" button that opens the calling app's own page in HoloMarket.

This is the contract for consuming apps. Only the supported public API is described here; do not rely on HoloMarket's internal activity names or extras.
"""

private const val BACK_STACK_DIAGRAM = """
Caller app  ->  My Apps  ->  App Detail
"""

private const val JAVA_DEEP_LINK = """
import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.net.Uri;

String packageName = getPackageName();

Intent intent = new Intent(
        Intent.ACTION_VIEW,
        Uri.parse("holomarket://my-apps?package=" + Uri.encode(packageName))
);

// Optional on API 4+: target HoloMarket explicitly.
// intent.setPackage("id.neotica.holomarket");

try {
    startActivity(intent);
} catch (ActivityNotFoundException e) {
    // HoloMarket is not installed; show your own fallback.
}
"""

private const val JAVA_ACTION = """
import android.content.ActivityNotFoundException;
import android.content.Intent;

Intent intent = new Intent("id.neotica.holomarket.action.OPEN_MY_APPS");
intent.putExtra("package", getPackageName());

// Optional on API 4+: target HoloMarket explicitly.
// intent.setPackage("id.neotica.holomarket");

try {
    startActivity(intent);
} catch (ActivityNotFoundException e) {
    // HoloMarket is not installed; show your own fallback.
}
"""

private const val KOTLIN_DEEP_LINK = """
val targetPackage = packageName // inside an Activity; use context.packageName elsewhere
val uri = Uri.parse("holomarket://my-apps?package=" + Uri.encode(targetPackage))
val intent = Intent(Intent.ACTION_VIEW, uri).apply {
    // Optional on API 4+: setPackage("id.neotica.holomarket")
}

try {
    startActivity(intent)
} catch (e: ActivityNotFoundException) {
    // HoloMarket is not installed; show your own fallback.
}
"""

private const val KOTLIN_ACTION = """
val targetPackage = packageName // inside an Activity; use context.packageName elsewhere
val intent = Intent("id.neotica.holomarket.action.OPEN_MY_APPS").apply {
    putExtra("package", targetPackage)
    // Optional on API 4+: setPackage("id.neotica.holomarket")
}

try {
    startActivity(intent)
} catch (e: ActivityNotFoundException) {
    // HoloMarket is not installed; show your own fallback.
}
"""

private const val NEW_TASK_FLAG = """
intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
"""

private const val ADB_DEEP_LINK = """
adb shell am start -a android.intent.action.VIEW \
  -d "holomarket://my-apps?package=com.example.app"
"""

private const val ADB_ACTION = """
adb shell am start -a id.neotica.holomarket.action.OPEN_MY_APPS \
  --es package com.example.app
"""

private const val ADB_MY_APPS_ONLY = """
adb shell am start -a android.intent.action.VIEW \
  -d "holomarket://my-apps"
"""

private val INTENT_FAQ_JSON_LD = """
{
  "@context": "https://schema.org",
  "@type": "FAQPage",
  "mainEntity": [
    {
      "@type": "Question",
      "name": "How do I open My Apps in HoloMarket from another Android app?",
      "acceptedAnswer": {
        "@type": "Answer",
        "text": "Start an Intent with the holomarket://my-apps?package=<packageName> deep link (ACTION_VIEW) or the id.neotica.holomarket.action.OPEN_MY_APPS action with an optional package String extra. HoloMarket opens My Apps and, when package is supplied, that app's detail page on top. No permissions are required."
      }
    },
    {
      "@type": "Question",
      "name": "Does the HoloMarket external intent API require login or permissions?",
      "acceptedAnswer": {
        "@type": "Answer",
        "text": "No. My Apps and App Detail do not require a HoloMarket login, and caller apps never pass tokens or credentials. No permissions are required in the calling app. The API is one-way, so use startActivity() rather than startActivityForResult()."
      }
    },
    {
      "@type": "Question",
      "name": "What happens if HoloMarket is not installed when calling its intent?",
      "acceptedAnswer": {
        "@type": "Answer",
        "text": "The caller receives ActivityNotFoundException. Always wrap startActivity() in try/catch (ActivityNotFoundException) and show your own fallback when HoloMarket is not installed."
      }
    },
    {
      "@type": "Question",
      "name": "Which Android versions support the HoloMarket external intent API?",
      "acceptedAnswer": {
        "@type": "Answer",
        "text": "HoloMarket supports receiving these intents on Android 1.5 (API 3) and newer. The API was introduced in HoloMarket 1.6.0. Intent.setPackage(String) requires API 4, so omit it on API 3; Uri.encode(String) and FLAG_ACTIVITY_NEW_TASK are available from API 1."
      }
    }
  ]
}
""".trimIndent()

@InitRoute
fun initIntentApiGuide(ctx: InitRouteContext) {
    ctx.data.add(NeoLayoutData(SEO_TITLE))
}

@Page(routeOverride = "/guides/holomarket-external-intent-api")
@Layout(".components.layouts.NeoPageLayout")
@Composable
fun HoloMarketIntentApiPage() {
    HoloMarketGuideShell(
        title = PAGE_TITLE,
        seoTitle = SEO_TITLE,
        description = SEO_DESCRIPTION,
        canonicalPath = HoloMarketGuideInfo.ROUTE_INTENT_API,
        introSummary = "HoloMarket exposes a public intent API that lets other Android apps open My Apps and optionally jump directly to an app's detail page. A typical use case is an in-app \"Check for update\" button that opens the calling app's own page in HoloMarket. The API is one-way, requires no permissions or login, and was introduced in HoloMarket 1.6.0.",
        jsonLdId = "holomarket-intent-api-faq-jsonld",
        jsonLdContent = INTENT_FAQ_JSON_LD,
    ) {
        GuideSection {
            GuideH2("Availability")
            GuideBulletBox(
                listOf(
                    "Provider app: HoloMarket (id.neotica.holomarket)",
                    "Introduced in: HoloMarket 1.6.0",
                    "Caller requirement: no permissions are required in the calling app.",
                    "Result: one-way API. HoloMarket does not return a result; use startActivity(), not startActivityForResult().",
                )
            )
        }

        GuideSection {
            GuideH2("API surface")
            GuideTable(
                headers = listOf("Mechanism", "Value"),
                rows = listOf(
                    listOf("Deep link", "holomarket://my-apps?package=<packageName>"),
                    listOf("Action", "id.neotica.holomarket.action.OPEN_MY_APPS"),
                    listOf("Action extra", "package (String, optional)"),
                    listOf("Deep link query parameter", "package (optional, URL-encoded)"),
                ),
            )
            GuideParagraph(
                "The package value should be the calling app's package name, usually obtained from getPackageName()."
            )
        }

        GuideSection {
            GuideH2("Parameters")
            GuideTable(
                headers = listOf("Name", "Type", "Required", "Description"),
                rows = listOf(
                    listOf(
                        "package",
                        "String",
                        "No",
                        "Package name of the app to show. When provided, HoloMarket opens My Apps and then that app's detail page on top. When omitted, HoloMarket opens My Apps only.",
                    ),
                ),
            )
            GuideParagraph(
                "For deep links, URL-encode the package value with Uri.encode(packageName). HoloMarket decodes it automatically."
            )
        }

        GuideSection {
            GuideH2("Behavior contract")
            GuideTable(
                headers = listOf("package supplied", "Result"),
                rows = listOf(
                    listOf("Yes", "My Apps -> App Detail for that package"),
                    listOf("No", "My Apps"),
                    listOf("HoloMarket not installed", "Caller receives ActivityNotFoundException"),
                    listOf(
                        "Package not in HoloMarket catalog",
                        "App Detail shows its normal not-found/error state; My Apps remains underneath",
                    ),
                ),
            )
            GuideH3("Back stack")
            GuideParagraph("When a package is supplied:")
            GuideCodeBlock(BACK_STACK_DIAGRAM.trim())
            GuideParagraph(
                "Pressing Back from App Detail returns to My Apps; pressing Back again returns to the calling app."
            )
            GuideParagraph(
                "Omitting package opens My Apps only. This works with either the deep link (holomarket://my-apps) or the action with no extra."
            )
        }

        GuideSection {
            GuideH2("Authentication")
            GuideParagraph(
                "My Apps and App Detail do not require a HoloMarket login. Calling apps never pass tokens or credentials. Logging in is only needed for account-specific features such as ratings and settings."
            )
        }

        GuideSection {
            GuideH2("Calling from another app")
            GuideParagraph(
                "Choose either the deep link or the action. Both are supported; the deep link is convenient for links and adb, while the action is convenient for direct app-to-app integration."
            )

            GuideH3("Java: deep link")
            GuideCodeBlock(JAVA_DEEP_LINK.trim())

            GuideH3("Java: action")
            GuideCodeBlock(JAVA_ACTION.trim())

            GuideH3("Kotlin: deep link")
            GuideCodeBlock(KOTLIN_DEEP_LINK.trim())

            GuideH3("Kotlin: action")
            GuideCodeBlock(KOTLIN_ACTION.trim())
        }

        GuideSection {
            GuideH2("Launching from a non-Activity context")
            GuideParagraph(
                "If you start the intent from a Service, BroadcastReceiver, or other non-Activity context, add FLAG_ACTIVITY_NEW_TASK (available from API 1):"
            )
            GuideCodeBlock(NEW_TASK_FLAG.trim())
            GuideParagraph(
                "From an Activity, omit that flag so Back returns to the calling app."
            )
        }

        GuideSection {
            GuideH2("Old Android versions")
            GuideBulletBox(
                listOf(
                    "Intent.setPackage(String) was added in API 4. If the calling app must run on API 3 (Android 1.5), omit it; the custom scheme or action resolves implicitly.",
                    "Uri.encode(String) and FLAG_ACTIVITY_NEW_TASK are available from API 1.",
                    "HoloMarket supports receiving these intents on Android 1.5 (API 3) and newer.",
                )
            )
        }

        GuideSection {
            GuideH2("Error handling")
            GuideBulletBox(
                listOf(
                    "Always wrap startActivity() in try/catch (ActivityNotFoundException) and provide your own fallback when HoloMarket is not installed.",
                    "HoloMarket does not validate that the supplied package is your own app; it simply looks up that package in its catalog.",
                    "There is no callback or return value from the intent. Do not rely on HoloMarket returning data to the caller.",
                )
            )
        }

        GuideSection {
            GuideH2("Compatibility and versioning")
            GuideBulletBox(
                listOf(
                    "The documented deep link and action are the supported public API. Do not launch HoloMarket's internal activities by class name.",
                    "holomarket://my-apps and id.neotica.holomarket.action.OPEN_MY_APPS are stable entry points introduced in 1.6.0.",
                    "Future changes will be additive; existing parameters and behavior are intended to remain compatible.",
                    "The package parameter is optional; sending it with no value is treated as no package.",
                )
            )
        }

        GuideSection {
            GuideH2("Integration testing")
            GuideParagraph("Use these commands to verify the integration against an installed HoloMarket:")

            GuideH3("Deep link with a package")
            GuideCodeBlock(ADB_DEEP_LINK.trim())

            GuideH3("Action with a package")
            GuideCodeBlock(ADB_ACTION.trim())

            GuideH3("My Apps only")
            GuideCodeBlock(ADB_MY_APPS_ONLY.trim())

            GuideParagraph("Test at least these cases:")
            GuideBulletBox(
                listOf(
                    "With package: App Detail opens; Back -> My Apps; Back -> caller.",
                    "Without package: My Apps.",
                    "Works whether or not the user is logged in to HoloMarket.",
                    "HoloMarket not installed: your ActivityNotFoundException fallback runs.",
                )
            )

            P(
                attrs = Modifier
                    .margin(0.px)
                    .fontSize(1.05.cssRem)
                    .lineHeight(1.6)
                    .color(NeoColor.white)
                    .toAttrs()
            ) {
                Text("Automating releases too? Read our guide on ")
                Link(
                    text = "publishing to HoloMarket from your CI/CD",
                    path = HoloMarketGuideInfo.ROUTE_PUBLISH_CI,
                    modifier = Modifier.color(RetroColor.skyBlue)
                )
                Text(".")
            }
        }
    }
}

@Composable
private fun GuideBulletBox(items: List<String>) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .backgroundColor(NeoColor.backgroundPrimaryTransparent)
            .border(2.px, LineStyle.Solid, RetroColor.steelBlue.copy(alpha = 95))
            .borderRadius(4.px)
            .padding(1.1.cssRem)
    ) {
        Ul(
            attrs = Modifier
                .margin(0.px)
                .padding(left = 1.4.cssRem)
                .fontSize(1.04.cssRem)
                .lineHeight(1.6)
                .color(RetroColor.cream)
                .toAttrs()
        ) {
            items.forEach { item ->
                Li(attrs = Modifier.margin(bottom = 0.45.cssRem).toAttrs()) {
                    Text(item)
                }
            }
        }
    }
}
