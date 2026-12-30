package com.codepotro.borno.feature.themedesigner

import androidx.compose.ui.graphics.Color

/**
 * Shared colour literals for the Theme Studio UI chrome (color picker swatches,
 * hue wheel, picker surfaces). Brand colours live in core/theme BrandColors.
 * User-selectable preset theme palettes in ThemeDesignerState are theme data
 * (like .bornotheme files) and intentionally keep their own palettes.
 */
object ThemeDesignerPalette {
    val curatedSwatches = listOf(
        Color(0xFF000000), Color(0xFF121316), Color(0xFF1B1B1F), Color(0xFF212328),
        Color(0xFF2C2C30), Color(0xFF38383F), Color(0xFF424242), Color(0xFF6B7280),
        Color(0xFFFFFFFF), Color(0xFFF4F6F9), Color(0xFFEBEEF2), Color(0xFFDCE0E6),
        Color(0xFFE3E2E6), Color(0xFF9EABC0), Color(0xFF1C1C1E), Color(0xFF04294E),
        Color(0xFF4999FD), Color(0xFF2563EB), Color(0xFF0284C7), Color(0xFF06B6D4),
        Color(0xFF6366F1), Color(0xFF8B5CF6), Color(0xFFEC4899), Color(0xFFF43F5E),
        Color(0xFFEF4444), Color(0xFFFF5722), Color(0xFFF59E0B), Color(0xFF10B981),
        Color(0xFF14B8A6), Color(0xFFA8C7FA), Color(0xFF38BDF8), Color(0xFFFDFE03)
    )

    val hueWheel = listOf(
        Color(0xFFFF0000),
        Color(0xFFFFFF00),
        Color(0xFF00FF00),
        Color(0xFF00FFFF),
        Color(0xFF0000FF),
        Color(0xFFFF00FF),
        Color(0xFFFF0000)
    )

    val pickerSurfaceDark = Color(0xFF2C2C32)
    val pickerSurfaceLight = Color(0xFFE0E2EC)

    // Signature preset colours — must stay in sync with the signature
    // themes in nboard_exclusive_themes.json (enforced by the quality test).
    val signatureInkBackground = Color(0xFF0B131B)
    val signatureInkKey = Color(0xFF1A2836)
    val signatureInkKeyForeground = Color(0xFFF4EFE5)
    val signatureInkFunctional = Color(0xFF141F2E)
    val signatureInkFunctionalForeground = Color(0xFFB9C4D1)
    val signatureInkPressed = Color(0xFF24344A)
    val signatureInkAccent = Color(0xFFF2603B)
    val signatureInkOnAccent = Color(0xFF0F1A24)
    val signaturePaperBackground = Color(0xFFF6F1E7)
    val signaturePaperKey = Color(0xFFFFFCF7)
    val signaturePaperKeyForeground = Color(0xFF0F1A24)
    val signaturePaperFunctional = Color(0xFFEFE8DA)
    val signaturePaperFunctionalForeground = Color(0xFF5E554A)
    val signaturePaperPressed = Color(0xFFF0E9DB)
    val signaturePaperAccent = Color(0xFF0A6B55)
    val signaturePaperOnAccent = Color(0xFFFFFFFF)
}
