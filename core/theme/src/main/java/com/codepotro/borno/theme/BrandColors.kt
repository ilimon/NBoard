package com.codepotro.borno.theme

import androidx.compose.ui.graphics.Color

/**
 * Brand palette for the app settings UI, the keyboard and the theme studio.
 * Raw brand colours delegate to the generated DesignTokens (design/tokens.json);
 * interactive surfaces use the light/dark schemes below.
 */
object BrandColors {
    val ink = DesignTokens.Brand.ink
    val paper = DesignTokens.Brand.paper
    val coral = DesignTokens.Brand.coral
    val emerald = DesignTokens.Brand.emerald

    object Dark {
        val background = Color(0xFF0F1A24)
        val cardBackground = Color(0xFF1A2733)
        val cardBorder = Color(0x1AFFFFFF)
        val iconBackground = Color(0xFF22303E)
        val textPrimary = Color(0xFFF6F1E7)
        val textSecondary = Color(0xFFB5AC9E)
        val accent = Color(0xFFF2603B)
        val onAccent = Color(0xFF0F141C)
        val destructive = Color(0xFFF87171)
        val sectionTitle = Color(0xFFF2603B)
        val divider = Color(0xFF22303E)
        val inputBackground = Color(0xFF16222E)
        val inputBorder = Color(0xFF2E3D4C)
        val dialogBackground = Color(0xFF1A2733)
        val warningCardBg = Color(0xFF2A1F14)
        val warningCardBorder = Color(0x4DFBBF24)
        val warningCardText = Color(0xFFFCD34D)
        val warningCardSubtext = Color(0xFFFBBF24)
        val warningBtnBg = Color(0xFFFBBF24)
        val warningBtnText = Color(0xFF0F1A24)
        val warningSecondaryBtnBg = Color(0x26FFFFFF)
        val warningSecondaryBtnText = Color(0xFFF6F1E7)
        val warningSecondaryBtnBorder = Color(0x33FFFFFF)
        val activeCardBg = Color(0xFF0F2A22)
        val activeCardBorder = Color(0x4D34D399)
        val activeCardText = Color(0xFFA7F3D0)
        val activeCardSubtext = Color(0xFF6EE7B7)
        val activeCardIcon = Color(0xFF34D399)
        val activeBtnBg = Color(0x2634D399)
        val activeBtnText = Color(0xFF6EE7B7)
        val activeBtnBorder = Color(0x4D34D399)
    }

    object Light {
        val background = Color(0xFFF6F1E7)
        val cardBackground = Color(0xFFFFFFFF)
        val cardBorder = Color(0xFFE7DFD0)
        val iconBackground = Color(0xFFEFE8DA)
        val textPrimary = Color(0xFF0F1A24)
        val textSecondary = Color(0xFF6E6255)
        val accent = Color(0xFFC2410C)
        val onAccent = Color(0xFFFFFFFF)
        val destructive = Color(0xFFA83A16)
        val sectionTitle = Color(0xFFC2410C)
        val divider = Color(0xFFE7DFD0)
        val inputBackground = Color(0xFFFBF8F1)
        val inputBorder = Color(0xFFD8CDB8)
        val dialogBackground = Color(0xFFFFFFFF)
        val warningCardBg = Color(0xFFFDF1E3)
        val warningCardBorder = Color(0xFFF0D9B5)
        val warningCardText = Color(0xFF7C3A06)
        val warningCardSubtext = Color(0xFF9A5A12)
        val warningBtnBg = Color(0xFFC2410C)
        val warningBtnText = Color(0xFFFFFFFF)
        val warningSecondaryBtnBg = Color(0xFFFFFFFF)
        val warningSecondaryBtnText = Color(0xFF7C3A06)
        val warningSecondaryBtnBorder = Color(0xFFF0D9B5)
        val activeCardBg = Color(0xFFE9F5EF)
        val activeCardBorder = Color(0xFFA9DCC3)
        val activeCardText = Color(0xFF085C48)
        val activeCardSubtext = Color(0xFF0E6B4F)
        val activeCardIcon = Color(0xFF0E8A6E)
        val activeBtnBg = Color(0xFFFFFFFF)
        val activeBtnText = Color(0xFF085C48)
        val activeBtnBorder = Color(0xFFA9DCC3)
    }
}
