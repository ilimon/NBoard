package com.codepotro.borno.theme

import androidx.compose.ui.graphics.Color
import kotlinx.serialization.json.Json
import kotlinx.serialization.json.JsonObject
import kotlinx.serialization.json.JsonPrimitive
import kotlinx.serialization.json.jsonArray
import kotlinx.serialization.json.jsonObject
import kotlinx.serialization.json.jsonPrimitive
import org.junit.Assert.assertTrue
import org.junit.Test
import java.io.File

/**
 * Quality gate for every bundled theme (Borno v1 catalog, NBoard Exclusive v2
 * catalog and the Theme Studio presets). Mirrored locally by a Python script
 * during development; CI runs this test. Do not weaken these rules to pass -
 * fix the theme data instead.
 */
class BundledThemeQualityTest {

    private val json = Json { ignoreUnknownKeys = true; isLenient = true }

    private val failures = mutableListOf<String>()

    private fun check(condition: Boolean, message: String) {
        if (!condition) failures += message
    }

    private fun load(relative: String): JsonObject =
        json.parseToJsonElement(File(relative).readText()).jsonObject

    private fun color(hex: String, owner: String): Color {
        val c = ThemeColorUtils.parseHexColor(hex)
        check(c != Color.Unspecified) { "$owner: unparseable colour $hex" }
        return if (c == Color.Unspecified) Color.Black else c
    }

    private fun ratio(a: Color, b: Color): Float = ThemeColorUtils.contrastRatio(a, b)

    private fun composite(fg: Color, bg: Color): Color {
        val a = fg.alpha
        return Color(
            fg.red * a + bg.red * (1 - a),
            fg.green * a + bg.green * (1 - a),
            fg.blue * a + bg.blue * (1 - a),
            1f
        )
    }

    private fun isTransparent(c: Color): Boolean = c.alpha < 0.02f

    private fun worstOnStops(fg: Color, stops: List<Color>): Float =
        stops.minOf { ratio(fg, it) }

    @Test
    fun v1BornoThemesMeetQualityRules() {
        val root = load("src/main/assets/themes/borno_themes.json")
        val colors = root.getValue("themes").jsonArray[0].jsonObject.getValue("colors").jsonArray

        for (element in colors) {
            val c = element.jsonObject
            val id = c.getValue("id").jsonPrimitive.content
            val name = c.getValue("name").jsonPrimitive.content
            val owner = "v1 #$id $name"
            fun str(key: String): String = c.getValue(key).jsonPrimitive.content
            fun opt(key: String): String? = c[key]?.jsonPrimitive?.content

            val bg = color(str("backgroundColor"), owner)
            val bgStops = if (c["backgroundType"]?.jsonPrimitive?.content == "2" &&
                str("gradType") == "linear"
            ) listOf(color(str("gradStart"), owner), color(str("gradEnd"), owner)) else listOf(bg)

            fun worstOn(fgHex: String, bgHex: String): Float {
                val fg = color(fgHex, owner)
                val b = color(bgHex, owner)
                return bgStops.minOf { stop ->
                    ratio(fg, if (b.alpha < 0.999f) composite(b, stop) else b)
                }
            }

            check(worstOn(str("labelKeyColor"), str("keyColor")) >= 4.5f,
                "$owner: key label contrast ${"%.2f".format(worstOn(str("labelKeyColor"), str("keyColor")))} < 4.5")
            check(worstOn(str("labelFunctionalKeyColor"), str("functionalKeyColor")) >= 4.5f,
                "$owner: functional label contrast < 4.5")
            check(ratio(color(str("enterColorIcon"), owner), color(str("enterColor"), owner)) >= 4.5f,
                "$owner: enter label contrast < 4.5")

            val strip = color(str("stripColor"), owner)
            val stripBg = if (isTransparent(strip)) bg else strip
            val stripIco = opt("stripIcoColor")?.let { color(it, owner) }
            val stripFg = if (stripIco == null || isTransparent(stripIco)) color(str("labelKeyColor"), owner) else stripIco
            check(ratio(stripFg, stripBg) >= 4.5f, "$owner: suggestion text contrast < 4.5")
            check(worstOn(str("labelKeyColor"), str("popupColor")) >= 4.5f,
                "$owner: popup text contrast < 4.5")

            val aoh = opt("activeOptionHighlightColor")
            check(!aoh.isNullOrBlank(), "$owner: activeOptionHighlightColor missing")
            if (!aoh.isNullOrBlank()) {
                check(ratio(color(aoh, owner), bg) >= 3.0f, "$owner: active highlight contrast < 3.0")
            }
            check(str("pressedKeyColor").lowercase() != str("functionalKeyColor").lowercase(),
                "$owner: pressedKeyColor must differ from functionalKeyColor")
            check("kiebord" !in name.lowercase() && "borno" !in name.lowercase(),
                "$owner: user-facing name contains a legacy brand name")
        }
        assertTrue(failures.joinToString("\n"), failures.isEmpty())
    }

    @Test
    fun v2ExclusiveThemesMeetQualityRules() {
        val root = load("src/main/assets/themes/nboard_exclusive_themes.json")
        val themes = root.getValue("themes").jsonArray

        fun stopsOf(obj: JsonObject, owner: String): List<Color> {
            val gradient = obj["gradient"] as? JsonObject
            if (gradient != null && gradient["colors"] != null) {
                return gradient.getValue("colors").jsonArray.map { color(it.jsonPrimitive.content, owner) }
            }
            val solid = (obj["solidColor"] as? JsonPrimitive)?.content
                ?: obj.getValue("background").jsonPrimitive.content
            return listOf(color(solid, owner))
        }

        for (element in themes) {
            val t = element.jsonObject
            val id = t.getValue("id").jsonPrimitive.content
            val name = t.getValue("name").jsonPrimitive.content
            val owner = "v2 $id"
            fun str(key: String): String = t.getValue(key).jsonPrimitive.content

            val containerStops = stopsOf(t.getValue("background").jsonObject, owner)
            val container = color(t.getValue("background").jsonObject.getValue("solidColor").jsonPrimitive.content, owner)

            fun keyForeground(key: String): Float {
                val k = t.getValue(key).jsonObject
                val fg = color(k.getValue("foreground").jsonPrimitive.content, owner)
                return worstOnStops(fg, stopsOf(k, owner))
            }

            check(keyForeground("characterKey") >= 4.5f, "$owner: key label contrast < 4.5 (worst gradient stop)")
            check(keyForeground("functionalKey") >= 4.5f, "$owner: functional label contrast < 4.5")
            check(keyForeground("actionKey") >= 4.5f, "$owner: enter label contrast < 4.5")

            val sugg = t.getValue("suggestionBackground").jsonObject
            val suggSolid = sugg.getValue("solidColor").jsonPrimitive.content
            val suggBg = if (isTransparent(color(suggSolid, owner))) container else color(suggSolid, owner)
            check(ratio(color(str("suggestionForeground"), owner), suggBg) >= 4.5f,
                "$owner: suggestion text contrast < 4.5")
            check(ratio(color(str("flatKeyLabelColor"), owner), color(str("moreKeysBackground"), owner)) >= 4.5f,
                "$owner: popup text contrast < 4.5")

            val aoh = t["activeOptionHighlightColor"]?.jsonPrimitive?.content
            check(!aoh.isNullOrBlank(), "$owner: activeOptionHighlightColor missing")
            if (!aoh.isNullOrBlank()) {
                check(worstOnStops(color(aoh, owner), containerStops) >= 3.0f,
                    "$owner: active highlight contrast < 3.0 vs container")
            }
            check("kiebord" !in name.lowercase() && "borno" !in name.lowercase(),
                "$owner: user-facing name contains a legacy brand name")
            check(str("author") == "NBoard Plus", "$owner: author must be NBoard Plus")
        }
        assertTrue(failures.joinToString("\n"), failures.isEmpty())
    }

    @Test
    fun idsAndNamesAreUniqueAcrossCatalogs() {
        val v1 = load("src/main/assets/themes/borno_themes.json")
            .getValue("themes").jsonArray[0].jsonObject.getValue("colors").jsonArray
        val v2 = load("src/main/assets/themes/nboard_exclusive_themes.json")
            .getValue("themes").jsonArray

        val ids = mutableSetOf<String>()
        val names = mutableSetOf<String>()
        v1.forEach { e ->
            val o = e.jsonObject
            check(ids.add("borno_" + o.getValue("id").jsonPrimitive.content), "duplicate v1 id ${o.getValue("id")}")
            check(names.add(o.getValue("name").jsonPrimitive.content), "duplicate theme name ${o.getValue("name")}")
        }
        v2.forEach { e ->
            val o = e.jsonObject
            check(ids.add(o.getValue("id").jsonPrimitive.content), "duplicate v2 id ${o.getValue("id")}")
            check(names.add(o.getValue("name").jsonPrimitive.content), "duplicate theme name ${o.getValue("name")}")
        }
        assertTrue(failures.joinToString("\n"), failures.isEmpty())
    }

    @Test
    fun signaturePresetsAreFirstInThemeStudio() {
        val studio = File(
            "../../feature/themedesigner/src/main/java/com/codepotro/borno/feature/themedesigner/ThemeDesignerState.kt"
        )
        check(studio.exists()) { "ThemeDesignerState.kt not found at ${studio.path}" }
        if (!studio.exists()) return
        val source = studio.readText()
        val solidStart = source.indexOf("val SolidPresets")
        val gradientStart = source.indexOf("val GradientPresets")
        check(solidStart >= 0 && gradientStart > solidStart) { "SolidPresets/GradientPresets not found" }
        if (solidStart < 0 || gradientStart <= solidStart) return
        val solid = source.substring(solidStart, gradientStart)
        val firstIds = Regex("id\\s*=\\s*\"([^\"]+)\"").findAll(solid).take(2).map { it.groupValues[1] }.toList()
        check(firstIds == listOf("nboard_signature_ink", "nboard_signature_paper"),
            "Signature presets must be first in ThemeStudioPresets.SolidPresets, found: $firstIds")
        assertTrue(failures.joinToString("\n"), failures.isEmpty())
    }

    @Test
    fun signaturePresetColoursMatchBundledJson() {
        val paletteFile = File(
            "../../feature/themedesigner/src/main/java/com/codepotro/borno/feature/themedesigner/ThemeDesignerPalette.kt"
        )
        check(paletteFile.exists()) { "ThemeDesignerPalette.kt not found at ${paletteFile.path}" }
        if (!paletteFile.exists()) return
        val source = paletteFile.readText().lowercase()
        val root = load("src/main/assets/themes/nboard_exclusive_themes.json")

        for (id in listOf("nboard_signature_ink", "nboard_signature_paper")) {
            val theme = root.getValue("themes").jsonArray.first {
                it.jsonObject.getValue("id").jsonPrimitive.content == id
            }.jsonObject
            val hexValues = mutableListOf<String>()
            fun add(hex: String?) {
                if (!hex.isNullOrBlank() && hex.startsWith("#") && hex.length == 9 && !hex.startsWith("#00")) {
                    hexValues += hex.lowercase().removePrefix("#")
                }
            }
            add(theme.getValue("background").jsonObject.getValue("solidColor").jsonPrimitive.content)
            for (key in listOf("characterKey", "functionalKey", "actionKey")) {
                val k = theme.getValue(key).jsonObject
                add(k.getValue("background").jsonPrimitive.content)
                add(k.getValue("foreground").jsonPrimitive.content)
            }
            add(theme.getValue("accentColor").jsonPrimitive.content)
            add(theme.getValue("activeOptionHighlightColor").jsonPrimitive.content)
            add(theme.getValue("suggestionForeground").jsonPrimitive.content)
            add(theme.getValue("moreKeysBackground").jsonPrimitive.content)
            add(theme.getValue("flatKeyLabelColor").jsonPrimitive.content)
            for (hex in hexValues) {
                check(hex in source,
                    "$id: colour #$hex missing from ThemeDesignerPalette — presets and bundled JSON must not drift")
            }
        }
        assertTrue(failures.joinToString("\n"), failures.isEmpty())
    }

    @Test
    fun catalogMetadataIsCompleteAndConsistent() {
        val catalogFile = File("src/main/assets/themes/catalog.json")
        check(catalogFile.exists()) { "catalog.json missing" }
        if (!catalogFile.exists()) return
        val catalog = json.parseToJsonElement(catalogFile.readText()).jsonObject
            .getValue("themes").jsonArray

        val assetIds = mutableSetOf<String>()
        load("src/main/assets/themes/borno_themes.json")
            .getValue("themes").jsonArray[0].jsonObject.getValue("colors").jsonArray.forEach {
                assetIds += "borno_" + it.jsonObject.getValue("id").jsonPrimitive.content
            }
        load("src/main/assets/themes/nboard_exclusive_themes.json")
            .getValue("themes").jsonArray.forEach {
                assetIds += it.jsonObject.getValue("id").jsonPrimitive.content
            }
        val codeIds = setOf("default_dark", "default_light",
            DynamicKeyboardTheme.THEME_ADAPTIVE_ID, DynamicKeyboardTheme.THEME_ADAPTIVE_STROKED_ID)

        val seen = mutableSetOf<String>()
        val categories = mutableSetOf<String>()
        for (element in catalog) {
            val e = element.jsonObject
            val id = e.getValue("id").jsonPrimitive.content
            val description = e.getValue("description").jsonPrimitive.content
            val category = e.getValue("category").jsonPrimitive.content
            check(seen.add(id), "catalog: duplicate id $id")
            check(id in assetIds || id in codeIds, "catalog: unknown theme id $id")
            check(description.isNotBlank(), "catalog: $id has no description")
            check(
                listOf("Borno color theme", "Gradient theme with translucent keys",
                    "NBoard Exclusive theme", "Custom imported theme").none { description.contains(it) },
                "catalog: $id still uses a generated description"
            )
            check("kiebord" !in description.lowercase() && "borno" !in description.lowercase(),
                "catalog: $id description contains a legacy brand name")
            check(runCatching { ThemeCategory.valueOf(category) }.isSuccess,
                "catalog: $id has unknown category $category")
            categories += category
        }
        assetIds.forEach { check(it in seen, "catalog: asset theme $it missing from catalog") }
        // CUSTOM is user-imported only; every other category needs a bundled theme.
        ThemeCategory.entries.filter { it != ThemeCategory.CUSTOM }.forEach {
            check(it.name in categories, "catalog: category ${it.name} has no theme")
        }
        assertTrue(failures.joinToString("\n"), failures.isEmpty())
    }
}
