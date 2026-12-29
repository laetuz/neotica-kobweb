package id.neotica.neotica.pages.forum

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
import com.varabyte.kobweb.silk.components.navigation.Link
import com.varabyte.kobweb.silk.components.navigation.UncoloredLinkVariant
import com.varabyte.kobweb.silk.components.navigation.UndecoratedLinkVariant
import com.varabyte.kobweb.silk.components.text.SpanText
import com.varabyte.kobweb.silk.style.CssStyle
import com.varabyte.kobweb.silk.style.breakpoint.Breakpoint
import com.varabyte.kobweb.silk.style.toAttrs
import com.varabyte.kobweb.silk.style.toModifier
import id.neotica.neotica.pages.guides.HoloMarketGuideInfo
import id.neotica.neotica.pages.guides.injectHoloMarketSeoHead
import id.neotica.neotica.utils.Constants
import id.neotica.neotica.utils.trackAiPageView
import org.jetbrains.compose.web.attributes.placeholder
import org.jetbrains.compose.web.css.DisplayStyle
import org.jetbrains.compose.web.css.FlexWrap
import org.jetbrains.compose.web.css.LineStyle
import org.jetbrains.compose.web.css.backgroundColor
import org.jetbrains.compose.web.css.border
import org.jetbrains.compose.web.css.borderRadius
import org.jetbrains.compose.web.css.color
import org.jetbrains.compose.web.css.fontSize
import org.jetbrains.compose.web.css.padding
import org.jetbrains.compose.web.css.px
import org.jetbrains.compose.web.css.vh
import org.jetbrains.compose.web.css.width
import org.jetbrains.compose.web.dom.Aside
import org.jetbrains.compose.web.dom.Div
import org.jetbrains.compose.web.dom.H1
import org.jetbrains.compose.web.dom.H2
import org.jetbrains.compose.web.dom.Main
import org.jetbrains.compose.web.dom.P
import org.jetbrains.compose.web.dom.Section
import org.jetbrains.compose.web.dom.Text
import org.jetbrains.compose.web.dom.TextInput

private const val FORUM_SEO_TITLE = "Neotica Forum \u2014 Legacy Android Devlogs, Opinions & Ecosystem Notes"
private const val FORUM_SEO_DESC = "Read devlogs, engineering opinions, and legacy Android discussions across HoloMarket, Neoverse, MiniDroid, and the Neotica ecosystem."

val ForumMainGridStyle = CssStyle {
    base {
        Modifier
            .fillMaxWidth()
            .display(DisplayStyle.Grid)
            .gap(16.px)
            .styleModifier {
                property("grid-template-columns", "1fr")
                property("align-items", "start")
            }
    }
    Breakpoint.MD {
        Modifier.styleModifier {
            property("grid-template-columns", "1fr 265px")
        }
    }
}

val ForumRowGridStyle = CssStyle {
    base {
        Modifier
            .fillMaxWidth()
            .display(DisplayStyle.Grid)
            .gap(10.px)
            .padding(top = 11.px, right = 12.px, bottom = 11.px, left = 12.px)
            .styleModifier {
                property("grid-template-columns", "30px 1fr")
                property("align-items", "center")
            }
    }
    Breakpoint.MD {
        Modifier.styleModifier {
            property("grid-template-columns", "34px 1fr 125px 115px")
        }
    }
}

val ForumDesktopMetaCellStyle = CssStyle {
    base {
        Modifier.display(DisplayStyle.None)
    }
    Breakpoint.MD {
        Modifier.display(DisplayStyle.Block)
    }
}

val ForumMobileMetaStyle = CssStyle {
    base {
        Modifier.display(DisplayStyle.Block)
    }
    Breakpoint.MD {
        Modifier.display(DisplayStyle.None)
    }
}

@Page(routeOverride = "/forum")
@Composable
fun NeoticaForumIndexPage() {
    var selectedTopic by remember { mutableStateOf("All") }
    var searchQuery by remember { mutableStateOf("") }

    LaunchedEffect(Unit) {
        injectHoloMarketSeoHead(
            title = FORUM_SEO_TITLE,
            description = FORUM_SEO_DESC,
            canonicalUrl = "https://neotica.id/forum",
            ogType = "website",
            siteName = "Neotica Forum",
        )
        trackAiPageView("/forum")
    }

    val allPosts = GENERATED_FORUM_POSTS
    val trimmedQuery = searchQuery.trim().lowercase()
    val filteredPosts = allPosts.filter { post ->
        val matchesTopic = selectedTopic == "All" ||
            post.topic.equals(selectedTopic, ignoreCase = true) ||
            post.tags.any { it.equals(selectedTopic, ignoreCase = true) }
        val matchesSearch = trimmedQuery.isEmpty() ||
            post.title.lowercase().contains(trimmedQuery) ||
            post.summary.lowercase().contains(trimmedQuery) ||
            post.topic.lowercase().contains(trimmedQuery) ||
            post.tags.any { it.lowercase().contains(trimmedQuery) }
        matchesTopic && matchesSearch
    }

    val stickyPosts = filteredPosts.filter { it.sticky }
    val regularPosts = filteredPosts.filterNot { it.sticky }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .minHeight(100.vh)
            .backgroundColor(ForumTheme.pageBg)
            .color(ForumTheme.textBody)
            .fontFamily("Inter", "Segoe UI", "Tahoma", "Verdana", "Arial", "sans-serif")
            .styleModifier {
                property("background-image", "linear-gradient(180deg, #1E2347 0%, #14172E 280px)")
            },
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        ForumTopBar()

        Main(
            attrs = Modifier
                .fillMaxWidth()
                .maxWidth(1040.px)
                .weight(1f)
                .padding(top = 18.px, right = 20.px, bottom = 36.px, left = 20.px)
                .toAttrs()
        ) {
            Column(modifier = Modifier.fillMaxWidth().gap(14.px)) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .border(1.px, LineStyle.Solid, ForumTheme.border)
                        .borderRadius(4.px)
                        .padding(top = 8.px, right = 12.px, bottom = 8.px, left = 12.px)
                        .gap(10.px)
                        .flexWrap(FlexWrap.Wrap)
                        .styleModifier {
                            property("background", "linear-gradient(180deg, #252B56 0%, #1B2042 100%)")
                        },
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(modifier = Modifier.gap(6.px), verticalAlignment = Alignment.CenterVertically) {
                        H1(
                            attrs = Modifier
                                .margin(0.px)
                                .fontSize(13.px)
                                .fontWeight(FontWeight.Bold)
                                .color(ForumTheme.textPrimary)
                                .toAttrs()
                        ) {
                            Text("Neotica Forum")
                        }
                        SpanText("\u00BB", Modifier.fontSize(12.px).color(ForumTheme.textMuted))
                        SpanText(
                            text = if (selectedTopic == "All") "Ecosystem Devlogs, Opinions & Notes" else selectedTopic,
                            modifier = Modifier.fontSize(12.px).color(ForumTheme.textSecondary)
                        )
                    }

                    Row(modifier = Modifier.gap(6.px), verticalAlignment = Alignment.CenterVertically) {
                        TextInput(
                            value = searchQuery,
                            attrs = {
                                placeholder("Filter threads...")
                                onInput { searchQuery = it.value }
                                style {
                                    backgroundColor(Color.rgb(0x12, 0x15, 0x2A))
                                    border(1.px, LineStyle.Solid, Color.rgb(0x3E, 0x48, 0x85))
                                    color(ForumTheme.textPrimary)
                                    padding(5.px, 9.px)
                                    borderRadius(3.px)
                                    fontSize(12.px)
                                    width(190.px)
                                }
                            }
                        )
                        if (searchQuery.isNotBlank()) {
                            Box(
                                modifier = Modifier
                                    .borderRadius(3.px)
                                    .padding(top = 5.px, right = 9.px, bottom = 5.px, left = 9.px)
                                    .cursor(Cursor.Pointer)
                                    .onClick { searchQuery = "" }
                                    .styleModifier {
                                        property("background", "linear-gradient(180deg, #6E7EEB 0%, #4B5BC9 100%)")
                                        property("border", "1px solid #8996F5")
                                    }
                            ) {
                                SpanText("Clear", Modifier.fontSize(11.px).fontWeight(FontWeight.Bold).color(ForumTheme.textPrimary))
                            }
                        }
                    }
                }

                Row(
                    modifier = Modifier.fillMaxWidth().gap(8.px).flexWrap(FlexWrap.Wrap),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    TopicFilterTab(
                        label = "All Topics",
                        count = allPosts.size,
                        active = selectedTopic == "All",
                        onClick = { selectedTopic = "All" }
                    )
                    forumTopicsWithExtras(allPosts).forEach { topic ->
                        val count = allPosts.count { post ->
                            post.topic.equals(topic, ignoreCase = true) ||
                                post.tags.any { it.equals(topic, ignoreCase = true) }
                        }
                        TopicFilterTab(
                            label = topic,
                            count = count,
                            active = selectedTopic.equals(topic, ignoreCase = true),
                            onClick = { selectedTopic = topic }
                        )
                    }
                }

                Div(ForumMainGridStyle.toAttrs()) {
                    Column(modifier = Modifier.fillMaxWidth().gap(16.px)) {
                        if (stickyPosts.isNotEmpty()) {
                            ForumBoardCard(
                                heading = "Pinned Announcements & Introductions",
                                subtitle = "${stickyPosts.size} sticky thread(s)",
                                posts = stickyPosts
                            )
                        }

                        ForumBoardCard(
                            heading = if (selectedTopic == "All") "Opinionated Posts, Devlogs & Ecosystem Threads" else "$selectedTopic Threads",
                            subtitle = "${regularPosts.size} thread(s)",
                            posts = regularPosts,
                            emptyMessage = "No threads match your current topic or search filter."
                        )
                    }

                    Aside(attrs = Modifier.fillMaxWidth().toAttrs()) {
                        Column(modifier = Modifier.fillMaxWidth().gap(14.px)) {
                            SidebarCard("Official Neotica Guides") {
                                P(
                                    attrs = Modifier
                                        .margin(top = 0.px, right = 0.px, bottom = 10.px, left = 0.px)
                                        .fontSize(12.px)
                                        .lineHeight(1.5)
                                        .color(ForumTheme.textSecondary)
                                        .toAttrs()
                                ) {
                                    Text("Looking for neutral technical docs, compatibility tables, and install steps?")
                                }
                                Column(modifier = Modifier.fillMaxWidth().gap(7.px)) {
                                    HoloMarketGuideInfo.allGuides.forEach { guide ->
                                        Link(
                                            text = "\u203A ${guide.title}",
                                            path = guide.path,
                                            variant = UndecoratedLinkVariant.then(UncoloredLinkVariant),
                                            modifier = Modifier
                                                .fontSize(12.px)
                                                .lineHeight(1.4)
                                                .fontWeight(FontWeight.SemiBold)
                                                .color(ForumTheme.link)
                                        )
                                    }
                                    Link(
                                        text = "View all Official Guides \u00BB",
                                        path = HoloMarketGuideInfo.ROUTE_GUIDES_INDEX,
                                        variant = UndecoratedLinkVariant.then(UncoloredLinkVariant),
                                        modifier = Modifier
                                            .margin(top = 4.px)
                                            .fontSize(12.px)
                                            .fontWeight(FontWeight.Bold)
                                            .color(ForumTheme.textPrimary)
                                    )
                                }
                            }

                            SidebarCard("Ecosystem Topics") {
                                Column(modifier = Modifier.fillMaxWidth().gap(8.px)) {
                                    EcosystemSidebarItem("HoloMarket", "Legacy Android app store (API 3+)") {
                                        selectedTopic = "HoloMarket"
                                    }
                                    EcosystemSidebarItem("Neoverse", "Cross-era Android messaging") {
                                        selectedTopic = "Neoverse"
                                    }
                                    EcosystemSidebarItem("MiniDroid", "Compact custom Android ROM") {
                                        selectedTopic = "MiniDroid"
                                    }
                                    EcosystemSidebarItem("Legacy Android", "Reviving vintage handsets") {
                                        selectedTopic = "Legacy Android"
                                    }
                                }
                            }

                            SidebarCard("Live Community Discussion") {
                                P(
                                    attrs = Modifier
                                        .margin(top = 0.px, right = 0.px, bottom = 10.px, left = 0.px)
                                        .fontSize(12.px)
                                        .lineHeight(1.5)
                                        .color(ForumTheme.textSecondary)
                                        .toAttrs()
                                ) {
                                    Text("Want to debate a post, test an old device, or suggest a new thread? Join builders and testers on the official Neotica Discord.")
                                }
                                Link(
                                    path = Constants.DISCORD_INVITE_URL,
                                    text = "Join Neotica Discord \u00BB",
                                    variant = UndecoratedLinkVariant.then(UncoloredLinkVariant),
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .display(DisplayStyle.Block)
                                        .textAlign(TextAlign.Center)
                                        .padding(top = 7.px, right = 10.px, bottom = 7.px, left = 10.px)
                                        .borderRadius(3.px)
                                        .fontSize(12.px)
                                        .fontWeight(FontWeight.Bold)
                                        .color(ForumTheme.textPrimary)
                                        .styleModifier {
                                            property("background", "linear-gradient(180deg, #6E7EEB 0%, #4B5BC9 100%)")
                                            property("border", "1px solid #8996F5")
                                        }
                                )
                            }
                        }
                    }
                }
            }
        }

        ForumFooter()
    }
}

@Composable
private fun TopicFilterTab(
    label: String,
    count: Int,
    active: Boolean,
    onClick: () -> Unit,
) {
    Row(
        modifier = Modifier
            .borderRadius(3.px)
            .padding(top = 6.px, right = 11.px, bottom = 6.px, left = 11.px)
            .gap(6.px)
            .cursor(Cursor.Pointer)
            .onClick { onClick() }
            .styleModifier {
                if (active) {
                    property("background", "linear-gradient(180deg, #6777E8 0%, #4A5AC7 100%)")
                    property("border", "1px solid #8E9BF8")
                } else {
                    property("background", "linear-gradient(180deg, #272D59 0%, #1C2144 100%)")
                    property("border", "1px solid #3C4682")
                }
            },
        verticalAlignment = Alignment.CenterVertically
    ) {
        SpanText(
            text = label,
            modifier = Modifier
                .fontSize(12.px)
                .fontWeight(FontWeight.SemiBold)
                .color(if (active) ForumTheme.textPrimary else Color.rgb(0xC5, 0xCE, 0xF0))
        )
        Box(
            modifier = Modifier
                .backgroundColor(Color.rgba(0, 0, 0, 72))
                .borderRadius(10.px)
                .padding(top = 1.px, right = 6.px, bottom = 1.px, left = 6.px)
        ) {
            SpanText(
                text = count.toString(),
                modifier = Modifier.fontSize(11.px).color(ForumTheme.textBody)
            )
        }
    }
}

@Composable
private fun ForumBoardCard(
    heading: String,
    subtitle: String,
    posts: List<ForumPostMeta>,
    emptyMessage: String = "No threads yet.",
) {
    Section(
        attrs = Modifier
            .fillMaxWidth()
            .border(1.px, LineStyle.Solid, ForumTheme.border)
            .borderRadius(4.px)
            .backgroundColor(ForumTheme.surface)
            .overflow(Overflow.Hidden)
            .styleModifier { property("box-shadow", "0 2px 8px rgba(0, 0, 0, 0.35)") }
            .toAttrs()
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 8.px, right = 13.px, bottom = 8.px, left = 13.px)
                .gap(8.px)
                .flexWrap(FlexWrap.Wrap)
                .styleModifier {
                    property("background", "linear-gradient(180deg, #5D6EE0 0%, #3E4DB3 100%)")
                    property("border-bottom", "1px solid #2A3375")
                },
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            H2(
                attrs = Modifier
                    .margin(0.px)
                    .fontSize(13.px)
                    .fontWeight(FontWeight.Bold)
                    .color(ForumTheme.textPrimary)
                    .toAttrs()
            ) {
                Text(heading)
            }
            SpanText(
                text = subtitle,
                modifier = Modifier.fontSize(11.px).color(Color.rgb(0xDC, 0xE3, 0xFF))
            )
        }

        Div(
            ForumRowGridStyle.toModifier()
                .backgroundColor(Color.rgb(0x23, 0x28, 0x50))
                .padding(top = 6.px, right = 12.px, bottom = 6.px, left = 12.px)
                .styleModifier { property("border-bottom", "1px solid #333C70") }
                .toAttrs()
        ) {
            Box {}
            SpanText("THREAD / TOPIC", Modifier.fontSize(11.px).fontWeight(FontWeight.Bold).color(Color.rgb(0x9D, 0xA9, 0xDA)))
            Div(ForumDesktopMetaCellStyle.toAttrs()) {
                SpanText("TOPIC", Modifier.fontSize(11.px).fontWeight(FontWeight.Bold).color(Color.rgb(0x9D, 0xA9, 0xDA)))
            }
            Div(ForumDesktopMetaCellStyle.toAttrs()) {
                SpanText("POSTED", Modifier.fontSize(11.px).fontWeight(FontWeight.Bold).color(Color.rgb(0x9D, 0xA9, 0xDA)))
            }
        }

        if (posts.isEmpty()) {
            Box(modifier = Modifier.fillMaxWidth().padding(18.px)) {
                SpanText(emptyMessage, Modifier.fontSize(13.px).color(ForumTheme.textSecondary))
            }
        } else {
            posts.forEachIndexed { idx, post ->
                val bg = if (idx % 2 == 0) Color.rgb(0x1A, 0x1F, 0x3E) else ForumTheme.surfaceAlt
                Div(
                    ForumRowGridStyle.toModifier()
                        .backgroundColor(bg)
                        .styleModifier {
                            if (idx < posts.lastIndex) {
                                property("border-bottom", "1px solid #2B3260")
                            }
                        }
                        .toAttrs()
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        ForumTopicIcon(topic = post.topic, sizePx = 26)
                    }

                    Column(modifier = Modifier.fillMaxWidth().minWidth(0.px).gap(4.px)) {
                        Row(
                            modifier = Modifier.fillMaxWidth().gap(6.px).flexWrap(FlexWrap.Wrap),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            if (post.sticky) ForumBadge("Sticky", sticky = true)
                            ForumBadge(post.prefix)
                            Link(
                                text = post.title,
                                path = post.route,
                                variant = UndecoratedLinkVariant.then(UncoloredLinkVariant),
                                modifier = Modifier
                                    .fontSize(14.px)
                                    .fontWeight(FontWeight.Bold)
                                    .color(ForumTheme.textPrimary)
                            )
                        }
                        if (post.summary.isNotBlank()) {
                            SpanText(
                                text = post.summary,
                                modifier = Modifier
                                    .fontSize(12.px)
                                    .lineHeight(1.45)
                                    .color(ForumTheme.textSecondary)
                            )
                        }
                        Div(ForumMobileMetaStyle.toAttrs()) {
                            SpanText(
                                text = "${post.topic} \u00B7 ${formatForumDate(post.date)} \u00B7 by ${post.author}",
                                modifier = Modifier.fontSize(11.px).color(ForumTheme.textMuted)
                            )
                        }
                    }

                    Div(ForumDesktopMetaCellStyle.toAttrs()) {
                        Column(modifier = Modifier.gap(2.px)) {
                            SpanText(post.topic, Modifier.fontSize(12.px).fontWeight(FontWeight.Bold).color(Color.rgb(0xC2, 0xCC, 0xF0)))
                            val firstTag = post.tags.firstOrNull().orEmpty()
                            if (firstTag.isNotBlank()) {
                                SpanText(firstTag, Modifier.fontSize(11.px).color(ForumTheme.textMuted))
                            }
                        }
                    }

                    Div(ForumDesktopMetaCellStyle.toAttrs()) {
                        Column(modifier = Modifier.gap(2.px)) {
                            SpanText(formatForumDate(post.date), Modifier.fontSize(12.px).color(Color.rgb(0xC2, 0xCC, 0xF0)))
                            SpanText("by ${post.author}", Modifier.fontSize(11.px).color(ForumTheme.textMuted))
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun SidebarCard(title: String, content: @Composable () -> Unit) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .border(1.px, LineStyle.Solid, ForumTheme.border)
            .borderRadius(4.px)
            .backgroundColor(ForumTheme.surface)
            .overflow(Overflow.Hidden)
    ) {
        Column(modifier = Modifier.fillMaxWidth()) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 7.px, right = 11.px, bottom = 7.px, left = 11.px)
                    .styleModifier {
                        property("background", "linear-gradient(180deg, #2D3466 0%, #232850 100%)")
                        property("border-bottom", "1px solid #3A437A")
                    }
            ) {
                SpanText(
                    text = title.uppercase(),
                    modifier = Modifier
                        .fontSize(11.px)
                        .fontWeight(FontWeight.Bold)
                        .color(Color.rgb(0xDC, 0xE3, 0xFF))
                        .styleModifier { property("letter-spacing", "0.04em") }
                )
            }
            Column(modifier = Modifier.fillMaxWidth().padding(top = 10.px, right = 12.px, bottom = 12.px, left = 12.px)) {
                content()
            }
        }
    }
}

@Composable
private fun EcosystemSidebarItem(topic: String, desc: String, onClick: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(top = 4.px, bottom = 6.px)
            .gap(8.px)
            .cursor(Cursor.Pointer)
            .onClick { onClick() }
            .styleModifier { property("border-bottom", "1px solid #282F5C") },
        verticalAlignment = Alignment.CenterVertically
    ) {
        ForumTopicIcon(topic = topic, sizePx = 22)
        Column(modifier = Modifier.gap(1.px)) {
            SpanText(topic, Modifier.fontSize(12.px).fontWeight(FontWeight.Bold).color(ForumTheme.textPrimary))
            SpanText(desc, Modifier.fontSize(11.px).color(ForumTheme.textMuted))
        }
    }
}
