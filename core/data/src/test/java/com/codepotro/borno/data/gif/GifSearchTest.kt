package com.codepotro.borno.data.gif

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class GifSearchTest {

    @Test
    fun `buildSearchUrl encodes query and sets gif filter`() {
        val url = GifSearch.buildSearchUrl("cat dancing", 10)
        assertTrue(url.startsWith("https://commons.wikimedia.org/w/api.php?"))
        assertTrue(url.contains("gsrlimit=10"))
        assertTrue(url.contains("filetype%3Agif+cat+dancing") || url.contains("filetype%3Agif%20cat+dancing"))
        assertTrue(url.contains("gsrnamespace=6"))
    }

    @Test
    fun `buildSearchUrl clamps limit`() {
        assertTrue(GifSearch.buildSearchUrl("x", 0).contains("gsrlimit=1"))
        assertTrue(GifSearch.buildSearchUrl("x", 100).contains("gsrlimit=50"))
    }

    @Test
    fun `parseResponse maps gif pages`() {
        val body = """
            {"query":{"pages":{
              "111":{"title":"File:Cat dancing.gif","imageinfo":[{"url":"https://upload.wikimedia.org/cat.gif","thumburl":"https://upload.wikimedia.org/thumb/cat.png","mime":"image/gif"}]},
              "222":{"title":"File:Not a gif.png","imageinfo":[{"url":"https://upload.wikimedia.org/x.png","mime":"image/png"}]}
            }}}
        """.trimIndent()
        val items = GifSearch.parseResponse(body)
        assertEquals(1, items.size)
        assertEquals("Cat dancing", items[0].title)
        assertEquals("https://upload.wikimedia.org/cat.gif", items[0].url)
        assertEquals("https://upload.wikimedia.org/thumb/cat.png", items[0].thumbUrl)
    }

    @Test
    fun `parseResponse falls back to full url for thumb`() {
        val body = """
            {"query":{"pages":{"1":{"title":"File:A.gif","imageinfo":[{"url":"https://u/a.gif","mime":"image/gif"}]}}}}
        """.trimIndent()
        val items = GifSearch.parseResponse(body)
        assertEquals(1, items.size)
        assertEquals("https://u/a.gif", items[0].thumbUrl)
    }

    @Test
    fun `parseResponse handles empty and invalid bodies`() {
        assertTrue(GifSearch.parseResponse("").isEmpty())
        assertTrue(GifSearch.parseResponse("{}").isEmpty())
        assertTrue(GifSearch.parseResponse("{\"query\":{}}").isEmpty())
    }
}
