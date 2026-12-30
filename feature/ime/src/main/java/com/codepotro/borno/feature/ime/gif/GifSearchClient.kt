package com.codepotro.borno.feature.ime.gif

import com.codepotro.borno.data.gif.GifItem
import com.codepotro.borno.data.gif.GifSearch
import java.net.HttpURLConnection
import java.net.URL

/**
 * Keyless GIF search over the Wikimedia Commons API. No API key or account
 * is needed; only the search query leaves the device, and only when the
 * user explicitly runs a GIF search (the feature is opt-in, off by default).
 */
class GifSearchClient {

    fun search(query: String, limit: Int = 20): List<GifItem> {
        if (query.isBlank()) return emptyList()
        val body = get(GifSearch.buildSearchUrl(query, limit)) ?: return emptyList()
        return GifSearch.parseResponse(body)
    }

    private fun get(url: String, timeoutMs: Int = 10_000): String? {
        val conn = try {
            (URL(url).openConnection() as HttpURLConnection).apply {
                requestMethod = "GET"
                connectTimeout = timeoutMs
                readTimeout = timeoutMs
                setRequestProperty("Accept", "application/json")
                setRequestProperty("User-Agent", "NBoardPlus/1.0 (GIF search; opt-in)")
            }
        } catch (_: Exception) {
            return null
        }
        return try {
            if (conn.responseCode in 200..299) {
                conn.inputStream?.bufferedReader(Charsets.UTF_8)?.use { it.readText() }
            } else null
        } catch (_: Exception) {
            null
        } finally {
            conn.disconnect()
        }
    }
}
