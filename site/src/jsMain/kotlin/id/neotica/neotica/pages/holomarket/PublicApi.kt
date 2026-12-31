package id.neotica.neotica.pages.holomarket

import id.neotica.neotica.utils.Constants
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.Json
import kotlinx.serialization.json.JsonElement

val publicApiJson = Json {
    ignoreUnknownKeys = true
    coerceInputValues = true
    isLenient = true
}

@Serializable
data class PublicFeedItem(
    @SerialName("package_name") val packageName: String = "",
    val title: String = "",
    val description: String = "",
    val category: String = "",
    val categories: List<String> = emptyList(),
    val developer: String = "",
    @SerialName("icon_url") val iconUrl: String? = null,
    @SerialName("download_url") val downloadUrl: String = "",
)

@Serializable
data class PublicFeedResponse(
    val data: List<PublicFeedItem> = emptyList(),
    val page: Int = 1,
    val limit: Int = 12,
    @SerialName("total_items") val totalItems: Long = 0,
    @SerialName("total_pages") val totalPages: Int = 1,
)

@Serializable
data class HoloMarketLatest(
    val title: String = "",
    @SerialName("icon_url") val iconUrl: String? = null,
    @SerialName("version_name") val versionName: String = "",
    @SerialName("version_code") val versionCode: Int = 0,
    @SerialName("file_url") val fileUrl: String = "",
    @SerialName("changelog") val changelog: String = "",
    @SerialName("min_sdk") val minSdk: Int = 0,
    @SerialName("max_sdk") val maxSdk: Int = 0,
    @SerialName("created_at") val createdAt: JsonElement? = null,
)

@Serializable
data class PublicAppVersion(
    @SerialName("version_name") val versionName: String = "",
    @SerialName("version_code") val versionCode: Int = 0,
    @SerialName("download_url") val downloadUrl: String = "",
    val changelog: String = "",
    @SerialName("min_sdk") val minSdk: Int? = null,
    @SerialName("max_sdk") val maxSdk: Int? = null,
    @SerialName("created_at") val createdAt: JsonElement? = null,
)

@Serializable
data class PublicAppDetail(
    @SerialName("package_name") val packageName: String = "",
    val title: String = "",
    val description: String = "",
    val category: String = "",
    val categories: List<String> = emptyList(),
    val developer: String = "",
    @SerialName("icon_url") val iconUrl: String? = null,
    @SerialName("created_at") val createdAt: JsonElement? = null,
    val screenshots: List<String> = emptyList(),
    @SerialName("download_url") val downloadUrl: String = "",
    @SerialName("version_name") val versionName: String = "",
    @SerialName("version_code") val versionCode: Int = 0,
    val changelog: String = "",
    @SerialName("min_sdk") val minSdk: Int? = null,
    @SerialName("max_sdk") val maxSdk: Int? = null,
    @SerialName("average_rating") val averageRating: Double? = null,
    @SerialName("total_reviews") val totalReviews: Int = 0,
    val versions: List<PublicAppVersion> = emptyList(),
)

/**
 * Resolve a public API URL (media such as icons/screenshots, or APK download links). Relative
 * paths are prefixed with the public API host, and `http://` is upgraded to `https://` without
 * altering query parameters (e.g. `?token=...`) so browsers do not block mixed content or serve
 * downloads over plain HTTP on an HTTPS page.
 */
fun resolvePublicUrl(url: String?): String? {
    if (url.isNullOrBlank()) return null
    return when {
        url.startsWith("https://") -> url
        url.startsWith("http://") -> "https://" + url.removePrefix("http://")
        url.startsWith("/") -> Constants.PUBLIC_API_URL + url
        else -> url
    }
}