package id.neotica.neotica.utils

import kotlinx.browser.window
import kotlin.js.json

private const val KEY_AI_SOURCE = "neo_ai_source"
private const val KEY_UTM_SOURCE = "neo_ai_utm_source"
private const val KEY_UTM_MEDIUM = "neo_ai_utm_medium"
private const val KEY_UTM_CAMPAIGN = "neo_ai_utm_campaign"
private const val KEY_REFERRER = "neo_ai_referrer"
private const val KEY_LANDING_PATH = "neo_ai_landing_path"
private const val KEY_PV_PREFIX = "neo_ai_pv_"

private data class AiAttribution(
    val aiSource: String,
    val utmSource: String,
    val utmMedium: String,
    val utmCampaign: String,
    val referrer: String,
    val landingPath: String,
)

private val AI_HOST_RULES = listOf(
    "chatgpt.com" to "chatgpt",
    "chat.openai.com" to "chatgpt",
    "perplexity.ai" to "perplexity",
    "claude.ai" to "claude",
    "gemini.google.com" to "gemini",
    "copilot.microsoft.com" to "copilot",
    "you.com" to "you",
    "phind.com" to "phind",
)

private fun extractHost(url: String): String {
    val trimmed = url.trim().lowercase()
    if (trimmed.isEmpty()) return ""
    val afterScheme = trimmed.substringAfter("://", trimmed)
    return afterScheme.substringBefore("/").substringBefore("?").substringBefore("#").substringBefore(":")
}

private fun classifyAiSource(utmSource: String, referrer: String): String? {
    val normalizedUtm = utmSource.trim().lowercase()
    if (normalizedUtm.isNotEmpty()) {
        when {
            normalizedUtm.contains("chatgpt") || normalizedUtm.contains("openai") -> return "chatgpt"
            normalizedUtm.contains("perplexity") -> return "perplexity"
            normalizedUtm.contains("claude") || normalizedUtm.contains("anthropic") -> return "claude"
            normalizedUtm.contains("gemini") -> return "gemini"
            normalizedUtm.contains("copilot") -> return "copilot"
        }
    }

    val host = extractHost(referrer)
    if (host.isNotEmpty()) {
        for ((domain, label) in AI_HOST_RULES) {
            if (host == domain || host.endsWith(".$domain")) {
                return label
            }
        }
    }

    return null
}

private fun readOrCaptureAttribution(currentPath: String): AiAttribution? {
    return try {
        val search = window.location.search
        val utmSource = queryParam(search, "utm_source")?.trim().orEmpty()
        val utmMedium = queryParam(search, "utm_medium")?.trim().orEmpty()
        val utmCampaign = queryParam(search, "utm_campaign")?.trim().orEmpty()
        val referrer = window.document.referrer.trim()
        val detectedSource = classifyAiSource(utmSource, referrer)

        val storage = window.sessionStorage
        if (detectedSource != null) {
            val attribution = AiAttribution(
                aiSource = detectedSource,
                utmSource = utmSource,
                utmMedium = utmMedium,
                utmCampaign = utmCampaign,
                referrer = referrer,
                landingPath = currentPath,
            )
            storage.setItem(KEY_AI_SOURCE, attribution.aiSource)
            storage.setItem(KEY_UTM_SOURCE, attribution.utmSource)
            storage.setItem(KEY_UTM_MEDIUM, attribution.utmMedium)
            storage.setItem(KEY_UTM_CAMPAIGN, attribution.utmCampaign)
            storage.setItem(KEY_REFERRER, attribution.referrer)
            storage.setItem(KEY_LANDING_PATH, attribution.landingPath)
            attribution
        } else {
            val savedSource = storage.getItem(KEY_AI_SOURCE)?.trim().orEmpty()
            if (savedSource.isEmpty()) {
                null
            } else {
                AiAttribution(
                    aiSource = savedSource,
                    utmSource = storage.getItem(KEY_UTM_SOURCE).orEmpty(),
                    utmMedium = storage.getItem(KEY_UTM_MEDIUM).orEmpty(),
                    utmCampaign = storage.getItem(KEY_UTM_CAMPAIGN).orEmpty(),
                    referrer = storage.getItem(KEY_REFERRER).orEmpty(),
                    landingPath = storage.getItem(KEY_LANDING_PATH).orEmpty(),
                )
            }
        }
    } catch (_: Throwable) {
        null
    }
}

private fun sendAiBeacon(
    event: String,
    attribution: AiAttribution,
    currentPath: String,
    target: String = "",
) {
    try {
        val payload = JSON.stringify(
            json(
                "event" to event,
                "ai_source" to attribution.aiSource,
                "utm_source" to attribution.utmSource,
                "utm_medium" to attribution.utmMedium,
                "utm_campaign" to attribution.utmCampaign,
                "referrer" to attribution.referrer,
                "landing_path" to attribution.landingPath,
                "current_path" to currentPath,
                "target" to target,
            )
        )
        val nav = window.navigator.asDynamic()
        if (nav.sendBeacon != null) {
            nav.sendBeacon("/api/ai-event", payload)
        }
    } catch (_: Throwable) {
        // Non-blocking analytics should never disrupt navigation or downloads
    }
}

/**
 * Captures AI assistant referral parameters (`utm_source=chatgpt.com`, or referrers from
 * `chatgpt.com`, `perplexity.ai`, `claude.ai`, `gemini.google.com`, etc.) into sessionStorage
 * and fires a one-per-path pageview beacon to `/api/ai-event`.
 */
fun trackAiPageView(currentPath: String) {
    val attribution = readOrCaptureAttribution(currentPath) ?: return
    try {
        val key = "$KEY_PV_PREFIX$currentPath"
        if (window.sessionStorage.getItem(key) == "1") return
        window.sessionStorage.setItem(key, "1")
        sendAiBeacon(event = "pageview", attribution = attribution, currentPath = currentPath)
    } catch (_: Throwable) {
        // Ignore storage errors in restricted environments
    }
}

/**
 * Logs an APK download click when the active session originated from an AI assistant referral.
 */
fun trackAiDownload(target: String, currentPath: String) {
    val attribution = readOrCaptureAttribution(currentPath) ?: return
    sendAiBeacon(
        event = "apk_download",
        attribution = attribution,
        currentPath = currentPath,
        target = target,
    )
}
