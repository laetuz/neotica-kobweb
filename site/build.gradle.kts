import com.varabyte.kobweb.gradle.application.util.configAsKobwebApplication
import com.varabyte.kobwebx.gradle.markdown.MarkdownEntry
import kotlinx.html.link
import kotlinx.html.meta

plugins {
    alias(libs.plugins.kotlin.multiplatform)
    alias(libs.plugins.compose.compiler)
    alias(libs.plugins.kobweb.application)
    alias(libs.plugins.kobwebx.markdown)
    kotlin("plugin.serialization") version "1.9.0" // match your kotlin version
}

group = "id.neotica.neotica"
version = "1.0-SNAPSHOT"

kobweb {
    app {
        index {
            description.set("Neotica is a mobile development research platform specializing in Android, Kotlin, and legacy device ecosystems.")
            head.add {
                link(rel = "preconnect", href = "https://fonts.googleapis.com")
                link(rel = "preconnect", href = "https://fonts.gstatic.com") { attributes["crossorigin"] = "" }
                link(
                    href = "https://fonts.googleapis.com/css2?family=IBM+Plex+Mono:ital,wght@0,100;0,200;0,300;0,400;0,500;0,600;0,700;1,100;1,200;1,300;1,400;1,500;1,600;1,700&display=swap",
                    rel = "stylesheet"
                )
                link(
                    href = "https://fonts.googleapis.com/css2?family=VT323&display=swap",
                    rel = "stylesheet"
                )
                link(
                    href = "https://fonts.googleapis.com/css2?family=Inter:wght@400;500;600;700&display=swap",
                    rel = "stylesheet"
                )
                meta(name = "twitter:card", content = "summary_large_image")
            }
        }
    }

    markdown {
        process.set { markdownEntries ->
            val forumPosts = markdownEntries
                .filter { it.route.startsWith("/forum/") }
                .sortedWith(
                    compareByDescending<MarkdownEntry> {
                        it.frontMatter["sticky"]?.singleOrNull()?.equals("true", ignoreCase = true) == true
                    }.thenByDescending {
                        it.frontMatter["date"]?.singleOrNull().orEmpty()
                    }.thenBy { it.route }
                )

            fun String.ktEscape(): String =
                replace("\\", "\\\\")
                    .replace("\"", "\\\"")
                    .replace("\$", "\\\$")
                    .replace("\r", "")
                    .replace("\n", "\\n")

            fun String.jsonEscape(): String =
                replace("\\", "\\\\")
                    .replace("\"", "\\\"")
                    .replace("\r", "")
                    .replace("\n", "\\n")

            generateKotlin("id/neotica/neotica/pages/forum/GeneratedForumIndex.kt", buildString {
                appendLine("package id.neotica.neotica.pages.forum")
                appendLine()
                appendLine("val GENERATED_FORUM_POSTS: List<ForumPostMeta> = listOf(")
                forumPosts.forEach { entry ->
                    val fm = entry.frontMatter
                    val title = fm["title"]?.singleOrNull() ?: entry.route.substringAfterLast("/")
                    val summary = fm["summary"]?.singleOrNull().orEmpty()
                    val topic = fm["topic"]?.singleOrNull() ?: "Ecosystem"
                    val tags = fm["tags"].orEmpty()
                        .flatMap { it.split(",") }
                        .map { it.trim() }
                        .filter { it.isNotEmpty() }
                    val prefix = fm["prefix"]?.singleOrNull() ?: "Discussion"
                    val author = fm["author"]?.singleOrNull() ?: "Martin"
                    val role = fm["role"]?.singleOrNull() ?: "Neotica Maintainer"
                    val date = fm["date"]?.singleOrNull() ?: "2026-12-29"
                    val sticky = fm["sticky"]?.singleOrNull()?.equals("true", ignoreCase = true) == true
                    val tagsLiteral = tags.joinToString(", ") { "\"${it.ktEscape()}\"" }

                    appendLine("    ForumPostMeta(")
                    appendLine("        route = \"${entry.route.ktEscape()}\",")
                    appendLine("        title = \"${title.ktEscape()}\",")
                    appendLine("        summary = \"${summary.ktEscape()}\",")
                    appendLine("        topic = \"${topic.ktEscape()}\",")
                    appendLine("        tags = listOf($tagsLiteral),")
                    appendLine("        prefix = \"${prefix.ktEscape()}\",")
                    appendLine("        author = \"${author.ktEscape()}\",")
                    appendLine("        role = \"${role.ktEscape()}\",")
                    appendLine("        date = \"${date.ktEscape()}\",")
                    appendLine("        sticky = $sticky,")
                    appendLine("    ),")
                }
                appendLine(")")
            })

            generatePublicResource("forum-posts.json", buildString {
                appendLine("[")
                forumPosts.forEachIndexed { idx, entry ->
                    val fm = entry.frontMatter
                    val date = fm["date"]?.singleOrNull() ?: "2026-12-29"
                    val title = fm["title"]?.singleOrNull().orEmpty()
                    val topic = fm["topic"]?.singleOrNull() ?: "Ecosystem"
                    val comma = if (idx < forumPosts.lastIndex) "," else ""
                    appendLine("  {\"route\":\"${entry.route.jsonEscape()}\",\"date\":\"${date.jsonEscape()}\",\"title\":\"${title.jsonEscape()}\",\"topic\":\"${topic.jsonEscape()}\"}$comma")
                }
                appendLine("]")
            })
        }
    }
}

kotlin {
    // This example is frontend only. However, for a fullstack app, you can uncomment the includeServer parameter
    // and the `jvmMain` source set below.
    configAsKobwebApplication("neotica" /*, includeServer = true*/)

    sourceSets {
//        commonMain.dependencies {
//          // Add shared dependencies between JS and JVM here if building a fullstack app
//        }

        jsMain.dependencies {
            implementation(libs.compose.runtime)
            implementation(libs.compose.html.core)
            implementation(libs.kobweb.core)
            implementation(libs.kobweb.silk)
            // This default template uses built-in SVG icons, but what's available is limited.
            // Uncomment the following if you want access to a large set of font-awesome icons:
            // implementation(libs.silk.icons.fa)
            implementation(libs.kobwebx.markdown)
            implementation("org.jetbrains.kotlinx:kotlinx-serialization-json:1.6.0")
        }

        // Uncomment the following if you pass `includeServer = true` into the `configAsKobwebApplication` call.
//        jvmMain.dependencies {
//            compileOnly(libs.kobweb.api) // Provided by Kobweb backend at runtime
//        }
    }
}
