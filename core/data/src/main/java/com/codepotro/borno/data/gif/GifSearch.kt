package com.codepotro.borno.data.gif

import kotlinx.serialization.Serializable
import kotlinx.serialization.json.Json
import java.net.URLEncoder

/** A single GIF search result from a keyless provider. */
data class GifItem(val title: String, val url: String, val thumbUrl: String)

/**
 * Keyless GIF search via the Wikimedia Commons API. No API key, no account,
 * no telemetry: the only thing sent is the search query.
 */
object GifSearch {

    private const val ENDPOINT = "https://commons.wikimedia.org/w/api.php"

    /** Builds the Commons API search URL for GIF files matching [query]. Pure, testable. */
    fun buildSearchUrl(query: String, limit: Int = 20): String {
        val q = URLEncoder.encode("filetype:gif $query", "UTF-8")
        return "$ENDPOINT?action=query&format=json&generator=search" +
                "&gsrnamespace=6&gsrlimit=${limit.coerceIn(1, 50)}" +
                "&prop=imageinfo&iiprop=url%7Csize&iiurlwidth=240&gsrsearch=$q"
    }

    @Serializable
    private data class Response(val query: QueryBlock? = null)
    @Serializable
    private data class QueryBlock(val pages: Map<String, Page>? = null)
    @Serializable
    private data class Page(val title: String = "", val imageinfo: List<ImageInfo>? = null)
    @Serializable
    private data class ImageInfo(val url: String = "", val thumburl: String? = null, val mime: String? = null)

    private val json = Json { ignoreUnknownKeys = true; isLenient = true }

    /** Parses a Commons API response body into GIF items. Pure, testable. */
    fun parseResponse(body: String): List<GifItem> {
        if (body.isBlank()) return emptyList()
        val response = json.decodeFromString(Response.serializer(), body)
        val pages = response.query?.pages ?: return emptyList()
        return pages.values.mapNotNull { page ->
            val info = page.imageinfo?.firstOrNull { it.mime == "image/gif" } ?: return@mapNotNull null
            if (info.url.isBlank()) return@mapNotNull null
            GifItem(
                title = page.title.removePrefix("File:").substringBeforeLast('.'),
                url = info.url,
                thumbUrl = info.thumburl ?: info.url
            )
        }
    }
}
