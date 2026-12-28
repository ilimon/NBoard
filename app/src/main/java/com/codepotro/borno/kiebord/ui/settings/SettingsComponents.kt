package com.codepotro.borno.kiebord.ui.settings

import androidx.annotation.DrawableRes
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material.icons.outlined.Keyboard
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.RadioButton
import androidx.compose.material3.RadioButtonDefaults
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.remember
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.codepotro.borno.kiebord.R
import com.codepotro.borno.kiebord.ui.onboarding.MorphGreetingText

@Immutable
data class SettingsColors(
    val background: Color,
    val cardBackground: Color,
    val cardBorder: Color,
    val iconBackground: Color,
    val textPrimary: Color,
    val textSecondary: Color,
    val accent: Color,
    val sectionTitle: Color,
    val divider: Color,
    val inputBackground: Color,
    val inputBorder: Color,
    val dialogBackground: Color,
    val warningCardBg: Color,
    val warningCardBorder: Color,
    val warningCardText: Color,
    val warningCardSubtext: Color,
    val warningBtnBg: Color,
    val warningBtnText: Color,
    val warningSecondaryBtnBg: Color,
    val warningSecondaryBtnText: Color,
    val warningSecondaryBtnBorder: Color,
    val activeCardBg: Color,
    val activeCardBorder: Color,
    val activeCardText: Color,
    val activeCardSubtext: Color,
    val activeCardIcon: Color,
    val activeBtnBg: Color,
    val activeBtnText: Color,
    val activeBtnBorder: Color,
    val isDark: Boolean
)

val DarkSettingsColors = SettingsColors(
    background = Color(0xFF0F1A24),
    cardBackground = Color(0xFF1A2733),
    cardBorder = Color(0x1AFFFFFF),
    iconBackground = Color(0xFF22303E),
    textPrimary = Color(0xFFF6F1E7),
    textSecondary = Color(0xFFB5AC9E),
    accent = Color(0xFFF2603B),
    sectionTitle = Color(0xFFF2603B),
    divider = Color(0xFF22303E),
    inputBackground = Color(0xFF16222E),
    inputBorder = Color(0xFF2E3D4C),
    dialogBackground = Color(0xFF1A2733),
    warningCardBg = Color(0xFF2A1F14),
    warningCardBorder = Color(0x4DFBBF24),
    warningCardText = Color(0xFFFCD34D),
    warningCardSubtext = Color(0xFFFBBF24),
    warningBtnBg = Color(0xFFFBBF24),
    warningBtnText = Color(0xFF0F1A24),
    warningSecondaryBtnBg = Color(0x26FFFFFF),
    warningSecondaryBtnText = Color(0xFFF6F1E7),
    warningSecondaryBtnBorder = Color(0x33FFFFFF),
    activeCardBg = Color(0xFF0F2A22),
    activeCardBorder = Color(0x4D34D399),
    activeCardText = Color(0xFFA7F3D0),
    activeCardSubtext = Color(0xFF6EE7B7),
    activeCardIcon = Color(0xFF34D399),
    activeBtnBg = Color(0x2634D399),
    activeBtnText = Color(0xFF6EE7B7),
    activeBtnBorder = Color(0x4D34D399),
    isDark = true
)

val LightSettingsColors = SettingsColors(
    background = Color(0xFFF6F1E7),
    cardBackground = Color(0xFFFFFFFF),
    cardBorder = Color(0xFFE7DFD0),
    iconBackground = Color(0xFFEFE8DA),
    textPrimary = Color(0xFF0F1A24),
    textSecondary = Color(0xFF6E6255),
    accent = Color(0xFFC2410C),
    sectionTitle = Color(0xFFC2410C),
    divider = Color(0xFFE7DFD0),
    inputBackground = Color(0xFFFBF8F1),
    inputBorder = Color(0xFFD8CDB8),
    dialogBackground = Color(0xFFFFFFFF),
    warningCardBg = Color(0xFFFDF1E3),
    warningCardBorder = Color(0xFFF0D9B5),
    warningCardText = Color(0xFF7C3A06),
    warningCardSubtext = Color(0xFF9A5A12),
    warningBtnBg = Color(0xFFC2410C),
    warningBtnText = Color(0xFFFFFFFF),
    warningSecondaryBtnBg = Color(0xFFFFFFFF),
    warningSecondaryBtnText = Color(0xFF7C3A06),
    warningSecondaryBtnBorder = Color(0xFFF0D9B5),
    activeCardBg = Color(0xFFE9F5EF),
    activeCardBorder = Color(0xFFA9DCC3),
    activeCardText = Color(0xFF085C48),
    activeCardSubtext = Color(0xFF0E6B4F),
    activeCardIcon = Color(0xFF0E8A6E),
    activeBtnBg = Color(0xFFFFFFFF),
    activeBtnText = Color(0xFF085C48),
    activeBtnBorder = Color(0xFFA9DCC3),
    isDark = false
)

/** 4dp base spacing grid. */
object Spacing {
    val xs: Dp = 4.dp
    val sm: Dp = 8.dp
    val md: Dp = 12.dp
    val lg: Dp = 16.dp
    val xl: Dp = 20.dp
    val xxl: Dp = 24.dp
    val xxxl: Dp = 32.dp
}

/** Corner radius scale. */
object AppRadius {
    val sm: Dp = 8.dp
    val md: Dp = 12.dp
    val lg: Dp = 16.dp
    val xl: Dp = 20.dp
    val pill: Dp = 999.dp
}

val LocalSettingsColors = staticCompositionLocalOf { DarkSettingsColors }

@Composable
fun SettingsUnifiedTopBar(
    screen: SettingsScreen,
    onBack: () -> Unit
) {
    val colors = LocalSettingsColors.current
    val title = when (screen) {
        is SettingsScreen.Main -> "NBoard Plus"
        is SettingsScreen.AppearanceThemes -> "Appearance & Themes"
        is SettingsScreen.ThemeDesigner -> "Theme Studio"
        is SettingsScreen.KeyboardLayouts -> "Keyboard Layouts"
        is SettingsScreen.LanguageExtensions -> "Language Extensions"
        is SettingsScreen.Preferences -> "Preferences"
        is SettingsScreen.SmartGestures -> "Smart Gestures"
        is SettingsScreen.QuickActions -> "Quick Actions"
        is SettingsScreen.CorrectionsSuggestions -> "Corrections & Suggestions"
        is SettingsScreen.PersonalDictionary -> "Personal Dictionary"
        is SettingsScreen.Clipboard -> "Clipboard"
        is SettingsScreen.ClipboardManager -> "Manage Clips"
        is SettingsScreen.Translator -> "Translator"
        is SettingsScreen.Api -> "API"
        is SettingsScreen.VoiceTyping -> "Voice Typing"
        is SettingsScreen.BackupRestore -> "Backup & Restore"
        is SettingsScreen.About -> "About NBoard Plus"
        is SettingsScreen.Onboarding -> "Setup Wizard"
    }

    val subtitle: String? = when (screen) {
        is SettingsScreen.Main -> null
        is SettingsScreen.AppearanceThemes -> "Themes & key styling"
        is SettingsScreen.ThemeDesigner -> if (screen.editingThemeId != null) "Edit custom theme" else "Create & customize theme"
        is SettingsScreen.KeyboardLayouts -> "Active layouts & preview"
        is SettingsScreen.LanguageExtensions -> "Download & sideload languages, layouts & dictionaries"
        is SettingsScreen.Preferences -> "Haptics, key display & feedback"
        is SettingsScreen.SmartGestures -> "Delete gestures & spacebar trackpad"
        is SettingsScreen.QuickActions -> "Long-press action overrides"
        is SettingsScreen.CorrectionsSuggestions -> "Candidate strip, auto-fix & glide typing"
        is SettingsScreen.PersonalDictionary -> "Custom words & shortcut mappings"
        is SettingsScreen.Clipboard -> "Clipboard preferences & cleanup"
        is SettingsScreen.ClipboardManager -> "Search, filter & organize clips"
        is SettingsScreen.Translator -> "Engines, languages & offline packs"
        is SettingsScreen.Api -> "API keys for online translators"
        is SettingsScreen.VoiceTyping -> "Speech recognition & providers"
        is SettingsScreen.BackupRestore -> "Import, export & data migration"
        is SettingsScreen.About -> null
        is SettingsScreen.Onboarding -> "Welcome to Kiebord"
    }

    val isMain = screen == SettingsScreen.Main

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(start = 20.dp, end = 20.dp, top = 26.dp, bottom = 12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        AnimatedContent(
            targetState = isMain,
            transitionSpec = { fadeIn(tween(180)) togetherWith fadeOut(tween(180)) },
            label = "TopBarIconTransition"
        ) { mainState ->
            if (mainState) {
                Icon(
                    painter = painterResource(R.drawable.ic_nboard_mark),
                    contentDescription = "NBoard Plus",
                    tint = colors.textPrimary,
                    modifier = Modifier.size(28.dp)
                )
            } else {
                IconButton(
                    onClick = onBack,
                    modifier = Modifier.size(48.dp)
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                        contentDescription = "Back",
                        tint = colors.textPrimary,
                        modifier = Modifier.size(26.dp)
                    )
                }
            }
        }

        Spacer(modifier = Modifier.width(Spacing.lg))

        AnimatedContent(
            targetState = title to subtitle,
            transitionSpec = { fadeIn(tween(180)) togetherWith fadeOut(tween(180)) },
            label = "TopBarTitleTransition",
            modifier = Modifier.weight(1f)
        ) { (t, s) ->
            Column {
                if (isMain) {
                    MorphGreetingText(
                        words = listOf("NBoard Plus"),
                        textColor = colors.textPrimary,
                        fontSize = 28.sp,
                        height = 36.dp,
                        centerAligned = false,
                        holdDurationMs = 2600L
                    )
                } else {
                    Text(
                        text = t,
                        fontSize = 22.sp,
                        fontWeight = FontWeight.Bold,
                        color = colors.textPrimary,
                        lineHeight = 28.sp
                    )
                }
                if (!s.isNullOrBlank()) {
                    Text(
                        text = s,
                        fontSize = 13.sp,
                        color = colors.textSecondary,
                        lineHeight = 18.sp
                    )
                }
            }
        }
    }
}

@Composable
fun SettingsTopAppBar(
    title: String,
    subtitle: String? = null,
    onBack: () -> Unit
) {
    val colors = LocalSettingsColors.current
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(start = 20.dp, end = 20.dp, top = 26.dp, bottom = 12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        IconButton(
            onClick = onBack,
            modifier = Modifier.size(48.dp)
        ) {
            Icon(
                imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                contentDescription = "Back",
                tint = colors.textPrimary,
                modifier = Modifier.size(26.dp)
            )
        }

        Spacer(modifier = Modifier.width(Spacing.lg))

        Column {
            Text(
                text = title,
                fontSize = 22.sp,
                fontWeight = FontWeight.Bold,
                color = colors.textPrimary,
                lineHeight = 28.sp
            )
            if (subtitle != null) {
                Text(
                    text = subtitle,
                    fontSize = 13.sp,
                    color = colors.textSecondary,
                    lineHeight = 18.sp
                )
            }
        }
    }
}

@Composable
fun SettingsCategoryHeader(
    title: String,
    modifier: Modifier = Modifier
) {
    val colors = LocalSettingsColors.current
    Text(
        text = title,
        fontSize = 14.sp,
        fontWeight = FontWeight.SemiBold,
        color = colors.sectionTitle,
        modifier = modifier.padding(start = Spacing.lg, top = Spacing.xl, bottom = Spacing.sm)
    )
}

enum class GroupPosition {
    TOP,
    MIDDLE,
    BOTTOM,
    ALONE
}

fun getGroupItemShape(
    position: GroupPosition,
    outerRadius: Dp = AppRadius.xl,
    innerRadius: Dp = Spacing.xs
): RoundedCornerShape {
    return when (position) {
        GroupPosition.TOP -> RoundedCornerShape(
            topStart = outerRadius,
            topEnd = outerRadius,
            bottomStart = innerRadius,
            bottomEnd = innerRadius
        )
        GroupPosition.MIDDLE -> RoundedCornerShape(innerRadius)
        GroupPosition.BOTTOM -> RoundedCornerShape(
            topStart = innerRadius,
            topEnd = innerRadius,
            bottomStart = outerRadius,
            bottomEnd = outerRadius
        )
        GroupPosition.ALONE -> RoundedCornerShape(outerRadius)
    }
}

@Composable
fun SettingsGroup(
    modifier: Modifier = Modifier,
    spacing: Dp = Spacing.xs,
    content: @Composable ColumnScope.() -> Unit
) {
    Column(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(spacing),
        content = content
    )
}

@Composable
fun SettingsCard(
    modifier: Modifier = Modifier,
    content: @Composable ColumnScope.() -> Unit
) {
    val colors = LocalSettingsColors.current
    Card(
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(AppRadius.xl)),
        shape = RoundedCornerShape(AppRadius.xl),
        colors = CardDefaults.cardColors(containerColor = colors.cardBackground)
    ) {
        Column(
            modifier = Modifier.padding(vertical = Spacing.xs),
            content = content
        )
    }
}

@Composable
private fun SettingsItemIcon(
    icon: ImageVector? = null,
    @DrawableRes iconResId: Int? = null,
    iconTint: Color,
    size: Dp = 40.dp,
    iconSize: Dp = 22.dp
) {
    if (icon == null && iconResId == null) return

    val isAppIcon = iconResId == R.drawable.ic_launcher_foreground || iconResId == R.drawable.ic_about_brand || iconResId == R.drawable.ic_settings_brand

    if (isAppIcon) {
        Image(
            painter = painterResource(iconResId ?: return),
            contentDescription = null,
            modifier = Modifier.size(size)
        )
    } else {
        Box(
            modifier = Modifier.size(size),
            contentAlignment = Alignment.Center
        ) {
            if (iconResId != null) {
                Icon(
                    painter = painterResource(iconResId),
                    contentDescription = null,
                    tint = iconTint,
                    modifier = Modifier.size(iconSize)
                )
            } else if (icon != null) {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    tint = iconTint,
                    modifier = Modifier.size(iconSize)
                )
            }
        }
    }
}

@Composable
fun SettingsNavigationItem(
    title: String,
    subtitle: String? = null,
    icon: ImageVector? = null,
    @DrawableRes iconResId: Int? = null,
    iconTint: Color? = null,
    titleFontWeight: FontWeight = FontWeight.Bold,
    badge: String? = null,
    position: GroupPosition? = null,
    showDivider: Boolean = true,
    showChevron: Boolean = false,
    onClick: () -> Unit
) {
    val colors = LocalSettingsColors.current
    val effectiveTint = iconTint ?: colors.textSecondary

    if (position != null) {
        val shape = remember(position) { getGroupItemShape(position) }
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .clip(shape),
            shape = shape,
            colors = CardDefaults.cardColors(containerColor = colors.cardBackground)
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable(onClick = onClick)
                    .padding(horizontal = Spacing.lg, vertical = Spacing.lg),
                verticalAlignment = Alignment.CenterVertically
            ) {
                if (icon != null || iconResId != null) {
                    SettingsItemIcon(
                        icon = icon,
                        iconResId = iconResId,
                        iconTint = effectiveTint,
                        size = 40.dp,
                        iconSize = 24.dp
                    )
                    Spacer(modifier = Modifier.width(Spacing.lg))
                }

                Column(modifier = Modifier.weight(1f)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(
                            text = title,
                            fontSize = 15.sp,
                            fontWeight = titleFontWeight,
                            color = colors.textPrimary
                        )
                        if (badge != null) {
                            Spacer(modifier = Modifier.width(Spacing.sm))
                            Box(
                                modifier = Modifier
                                    .clip(RoundedCornerShape(AppRadius.sm))
                                    .background(colors.accent.copy(alpha = 0.15f))
                                    .padding(horizontal = Spacing.sm, vertical = Spacing.xs)
                            ) {
                                Text(
                                    text = badge,
                                    fontSize = 10.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = colors.accent
                                )
                            }
                        }
                    }
                    if (subtitle != null) {
                        Text(
                            text = subtitle,
                            fontSize = 13.sp,
                            lineHeight = 18.sp,
                            color = colors.textSecondary,
                            modifier = Modifier.padding(top = Spacing.xs)
                        )
                    }
                }

                if (showChevron) {
                    Spacer(modifier = Modifier.width(Spacing.sm))
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.KeyboardArrowRight,
                        contentDescription = null,
                        tint = colors.textSecondary.copy(alpha = 0.4f),
                        modifier = Modifier.size(20.dp)
                    )
                }
            }
        }
    } else {
        Column {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable(onClick = onClick)
                    .padding(horizontal = Spacing.lg, vertical = Spacing.lg),
                verticalAlignment = Alignment.CenterVertically
            ) {
                if (icon != null || iconResId != null) {
                    SettingsItemIcon(
                        icon = icon,
                        iconResId = iconResId,
                        iconTint = effectiveTint,
                        size = 40.dp,
                        iconSize = 24.dp
                    )
                    Spacer(modifier = Modifier.width(Spacing.lg))
                }

                Column(modifier = Modifier.weight(1f)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(
                            text = title,
                            fontSize = 15.sp,
                            fontWeight = titleFontWeight,
                            color = colors.textPrimary
                        )
                        if (badge != null) {
                            Spacer(modifier = Modifier.width(Spacing.sm))
                            Box(
                                modifier = Modifier
                                    .clip(RoundedCornerShape(AppRadius.sm))
                                    .background(colors.accent.copy(alpha = 0.15f))
                                    .padding(horizontal = Spacing.sm, vertical = Spacing.xs)
                            ) {
                                Text(
                                    text = badge,
                                    fontSize = 10.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = colors.accent
                                )
                            }
                        }
                    }
                    if (subtitle != null) {
                        Text(
                            text = subtitle,
                            fontSize = 13.sp,
                            lineHeight = 18.sp,
                            color = colors.textSecondary,
                            modifier = Modifier.padding(top = Spacing.xs)
                        )
                    }
                }

                if (showChevron) {
                    Spacer(modifier = Modifier.width(Spacing.sm))
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.KeyboardArrowRight,
                        contentDescription = null,
                        tint = colors.textSecondary.copy(alpha = 0.4f),
                        modifier = Modifier.size(20.dp)
                    )
                }
            }

            if (showDivider) {
                HorizontalDivider(
                    modifier = Modifier.padding(start = 72.dp, end = 16.dp),
                    thickness = 0.5.dp,
                    color = colors.divider
                )
            }
        }
    }
}

@Composable
fun SettingsItemCard(
    position: GroupPosition = GroupPosition.ALONE,
    modifier: Modifier = Modifier,
    content: @Composable () -> Unit
) {
    val colors = LocalSettingsColors.current
    val shape = remember(position) { getGroupItemShape(position) }
    Card(
        modifier = modifier
            .fillMaxWidth()
            .clip(shape),
        shape = shape,
        colors = CardDefaults.cardColors(containerColor = colors.cardBackground)
    ) {
        content()
    }
}

@Composable
fun SettingsToggleItem(
    title: String,
    subtitle: String? = null,
    icon: ImageVector? = null,
    @DrawableRes iconResId: Int? = null,
    iconTint: Color? = null,
    badge: String? = null,
    checked: Boolean,
    position: GroupPosition? = null,
    showDivider: Boolean = true,
    verticalPadding: Dp = Spacing.lg,
    onCheckedChange: (Boolean) -> Unit
) {
    val colors = LocalSettingsColors.current
    val effectiveTint = iconTint ?: colors.textSecondary

    if (position != null) {
        val shape = remember(position) { getGroupItemShape(position) }
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .clip(shape),
            shape = shape,
            colors = CardDefaults.cardColors(containerColor = colors.cardBackground)
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { onCheckedChange(!checked) }
                    .padding(horizontal = Spacing.lg, vertical = verticalPadding),
                verticalAlignment = Alignment.CenterVertically
            ) {
                if (icon != null || iconResId != null) {
                    SettingsItemIcon(
                        icon = icon,
                        iconResId = iconResId,
                        iconTint = effectiveTint,
                        size = 40.dp,
                        iconSize = 24.dp
                    )
                    Spacer(modifier = Modifier.width(Spacing.lg))
                }

                Column(modifier = Modifier.weight(1f)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(
                            text = title,
                            fontSize = 15.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = colors.textPrimary
                        )
                        if (badge != null) {
                            Spacer(modifier = Modifier.width(Spacing.sm))
                            Box(
                                modifier = Modifier
                                    .clip(RoundedCornerShape(AppRadius.sm))
                                    .background(colors.accent.copy(alpha = 0.15f))
                                    .padding(horizontal = Spacing.sm, vertical = Spacing.xs)
                            ) {
                                Text(
                                    text = badge,
                                    fontSize = 10.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = colors.accent
                                )
                            }
                        }
                    }
                    if (subtitle != null) {
                        Text(
                            text = subtitle,
                            fontSize = 13.sp,
                            lineHeight = 18.sp,
                            color = colors.textSecondary,
                            modifier = Modifier.padding(top = Spacing.xs)
                        )
                    }
                }

                Spacer(modifier = Modifier.width(Spacing.md))

                Switch(
                    checked = checked,
                    onCheckedChange = onCheckedChange,
                    colors = SwitchDefaults.colors(
                        checkedThumbColor = Color.White,
                        checkedTrackColor = colors.accent,
                        uncheckedThumbColor = colors.textSecondary,
                        uncheckedTrackColor = colors.iconBackground,
                        uncheckedBorderColor = colors.inputBorder
                    )
                )
            }
        }
    } else {
        Column {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { onCheckedChange(!checked) }
                    .padding(horizontal = 16.dp, vertical = 12.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                if (icon != null || iconResId != null) {
                    SettingsItemIcon(
                        icon = icon,
                        iconResId = iconResId,
                        iconTint = effectiveTint,
                        size = 36.dp,
                        iconSize = 20.dp
                    )
                    Spacer(modifier = Modifier.width(14.dp))
                }

                Column(modifier = Modifier.weight(1f)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(
                            text = title,
                            fontSize = 15.sp,
                            fontWeight = FontWeight.Medium,
                            color = colors.textPrimary
                        )
                        if (badge != null) {
                            Spacer(modifier = Modifier.width(Spacing.sm))
                            Box(
                                modifier = Modifier
                                    .clip(RoundedCornerShape(AppRadius.sm))
                                    .background(colors.accent.copy(alpha = 0.15f))
                                    .padding(horizontal = Spacing.sm, vertical = Spacing.xs)
                            ) {
                                Text(
                                    text = badge,
                                    fontSize = 10.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = colors.accent
                                )
                            }
                        }
                    }
                    if (subtitle != null) {
                        Text(
                            text = subtitle,
                            fontSize = 12.sp,
                            color = colors.textSecondary,
                            modifier = Modifier.padding(top = Spacing.xs)
                        )
                    }
                }

                Spacer(modifier = Modifier.width(Spacing.md))

                Switch(
                    checked = checked,
                    onCheckedChange = onCheckedChange,
                    colors = SwitchDefaults.colors(
                        checkedThumbColor = Color.White,
                        checkedTrackColor = colors.accent,
                        uncheckedThumbColor = colors.textSecondary,
                        uncheckedTrackColor = colors.iconBackground,
                        uncheckedBorderColor = colors.inputBorder
                    )
                )
            }

            if (showDivider) {
                HorizontalDivider(
                    modifier = Modifier.padding(horizontal = 16.dp),
                    thickness = 0.5.dp,
                    color = colors.divider
                )
            }
        }
    }
}

@Composable
fun SettingsSliderItem(
    title: String,
    subtitle: String? = null,
    icon: ImageVector? = null,
    @DrawableRes iconResId: Int? = null,
    iconTint: Color? = null,
    value: Float,
    valueRange: ClosedFloatingPointRange<Float>,
    steps: Int = 0,
    valueLabel: String,
    position: GroupPosition? = null,
    showDivider: Boolean = true,
    onValueChange: (Float) -> Unit
) {
    val colors = LocalSettingsColors.current
    val effectiveTint = iconTint ?: colors.textSecondary

    if (position != null) {
        val shape = remember(position) { getGroupItemShape(position) }
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .clip(shape),
            shape = shape,
            colors = CardDefaults.cardColors(containerColor = colors.cardBackground)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 18.dp, vertical = 16.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    if (icon != null || iconResId != null) {
                        SettingsItemIcon(
                            icon = icon,
                            iconResId = iconResId,
                            iconTint = effectiveTint,
                            size = 40.dp,
                            iconSize = 24.dp
                        )
                        Spacer(modifier = Modifier.width(Spacing.lg))
                    }

                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = title,
                            fontSize = 15.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = colors.textPrimary
                        )
                        if (subtitle != null) {
                            Text(
                                text = subtitle,
                                fontSize = 13.sp,
                                lineHeight = 18.sp,
                                color = colors.textSecondary,
                                modifier = Modifier.padding(top = Spacing.xs)
                            )
                        }
                    }

                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(8.dp))
                            .background(colors.iconBackground)
                            .padding(horizontal = 8.dp, vertical = 4.dp)
                    ) {
                        Text(
                            text = valueLabel,
                            fontSize = 12.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = colors.accent
                        )
                    }
                }

                Spacer(modifier = Modifier.height(6.dp))

                Slider(
                    value = value,
                    onValueChange = onValueChange,
                    valueRange = valueRange,
                    steps = steps,
                    colors = SliderDefaults.colors(
                        thumbColor = colors.accent,
                        activeTrackColor = colors.accent,
                        inactiveTrackColor = colors.iconBackground
                    )
                )
            }
        }
    } else {
        Column {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 12.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    if (icon != null || iconResId != null) {
                        SettingsItemIcon(
                            icon = icon,
                            iconResId = iconResId,
                            iconTint = effectiveTint,
                            size = 36.dp,
                            iconSize = 20.dp
                        )
                        Spacer(modifier = Modifier.width(14.dp))
                    }

                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = title,
                            fontSize = 15.sp,
                            fontWeight = FontWeight.Medium,
                            color = colors.textPrimary
                        )
                        if (subtitle != null) {
                            Text(
                                text = subtitle,
                                fontSize = 12.sp,
                                color = colors.textSecondary,
                                modifier = Modifier.padding(top = Spacing.xs)
                            )
                        }
                    }

                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(8.dp))
                            .background(colors.iconBackground)
                            .padding(horizontal = 8.dp, vertical = 4.dp)
                    ) {
                        Text(
                            text = valueLabel,
                            fontSize = 12.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = colors.accent
                        )
                    }
                }

                Spacer(modifier = Modifier.height(6.dp))

                Slider(
                    value = value,
                    onValueChange = onValueChange,
                    valueRange = valueRange,
                    steps = steps,
                    colors = SliderDefaults.colors(
                        thumbColor = colors.accent,
                        activeTrackColor = colors.accent,
                        inactiveTrackColor = colors.iconBackground
                    )
                )
            }

            if (showDivider) {
                HorizontalDivider(
                    modifier = Modifier.padding(horizontal = 16.dp),
                    thickness = 0.5.dp,
                    color = colors.divider
                )
            }
        }
    }
}

@Composable
fun SettingsRadioOption(
    title: String,
    subtitle: String? = null,
    selected: Boolean,
    position: GroupPosition? = null,
    showDivider: Boolean = true,
    onSelect: () -> Unit
) {
    val colors = LocalSettingsColors.current

    if (position != null) {
        val shape = remember(position) { getGroupItemShape(position) }
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .clip(shape),
            shape = shape,
            colors = CardDefaults.cardColors(containerColor = colors.cardBackground)
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable(onClick = onSelect)
                    .padding(horizontal = Spacing.lg, vertical = Spacing.lg),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = title,
                        fontSize = 15.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = colors.textPrimary
                    )
                    if (!subtitle.isNullOrBlank()) {
                        Text(
                            text = subtitle,
                            fontSize = 13.sp,
                            lineHeight = 18.sp,
                            color = colors.textSecondary,
                            modifier = Modifier.padding(top = Spacing.xs)
                        )
                    }
                }

                RadioButton(
                    selected = selected,
                    onClick = onSelect,
                    colors = RadioButtonDefaults.colors(
                        selectedColor = colors.accent,
                        unselectedColor = colors.textSecondary
                    )
                )
            }
        }
    } else {
        Column {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable(onClick = onSelect)
                    .padding(horizontal = 16.dp, vertical = 12.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = title,
                        fontSize = 15.sp,
                        fontWeight = FontWeight.Medium,
                        color = colors.textPrimary
                    )
                    if (!subtitle.isNullOrBlank()) {
                        Text(
                            text = subtitle,
                            fontSize = 12.sp,
                            color = colors.textSecondary,
                            modifier = Modifier.padding(top = Spacing.xs)
                        )
                    }
                }

                RadioButton(
                    selected = selected,
                    onClick = onSelect,
                    colors = RadioButtonDefaults.colors(
                        selectedColor = colors.accent,
                        unselectedColor = colors.textSecondary
                    )
                )
            }

            if (showDivider) {
                HorizontalDivider(
                    modifier = Modifier.padding(horizontal = 16.dp),
                    thickness = 0.5.dp,
                    color = colors.divider
                )
            }
        }
    }
}
