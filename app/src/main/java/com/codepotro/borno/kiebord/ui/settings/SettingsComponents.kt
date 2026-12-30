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
import androidx.compose.foundation.selection.toggleable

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
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.semantics.stateDescription
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.codepotro.borno.kiebord.R

@Immutable
data class SettingsColors(
    val background: Color,
    val cardBackground: Color,
    val cardBorder: Color,
    val iconBackground: Color,
    val textPrimary: Color,
    val textSecondary: Color,
    val accent: Color,
    val destructive: Color,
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
    destructive = Color(0xFFF87171),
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
    destructive = Color(0xFFA83A16),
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
        is SettingsScreen.Main -> stringResource(R.string.app_name)
        is SettingsScreen.AppearanceThemes -> stringResource(R.string.nav_appearance_themes)
        is SettingsScreen.ThemeDesigner -> stringResource(R.string.title_theme_studio)
        is SettingsScreen.KeyboardLayouts -> stringResource(R.string.nav_keyboard_layouts)
        is SettingsScreen.LanguageExtensions -> stringResource(R.string.nav_language_extensions)
        is SettingsScreen.Preferences -> stringResource(R.string.nav_preferences)
        is SettingsScreen.SmartGestures -> stringResource(R.string.nav_smart_gestures)
        is SettingsScreen.QuickActions -> stringResource(R.string.pref_quick_actions)
        is SettingsScreen.CorrectionsSuggestions -> stringResource(R.string.nav_corrections_suggestions)
        is SettingsScreen.PersonalDictionary -> stringResource(R.string.nav_personal_dictionary)
        is SettingsScreen.Clipboard -> stringResource(R.string.nav_clipboard)
        is SettingsScreen.ClipboardManager -> stringResource(R.string.title_manage_clips)
        is SettingsScreen.Translator -> stringResource(R.string.nav_translator)
        is SettingsScreen.Api -> stringResource(R.string.nav_api)
        is SettingsScreen.VoiceTyping -> stringResource(R.string.nav_voice_typing)
        is SettingsScreen.BackupRestore -> stringResource(R.string.nav_backup_restore)
        is SettingsScreen.About -> stringResource(R.string.nav_about)
        is SettingsScreen.Onboarding -> stringResource(R.string.setup_wizard)
    }

    val subtitle: String? = when (screen) {
        is SettingsScreen.Main -> stringResource(R.string.sub_main)
        is SettingsScreen.AppearanceThemes -> stringResource(R.string.sub_appearance)
        is SettingsScreen.ThemeDesigner -> if (screen.editingThemeId != null) stringResource(R.string.sub_studio_edit) else stringResource(R.string.sub_studio_create)
        is SettingsScreen.KeyboardLayouts -> stringResource(R.string.sub_layouts)
        is SettingsScreen.LanguageExtensions -> stringResource(R.string.sub_lang_ext)
        is SettingsScreen.Preferences -> stringResource(R.string.sub_preferences)
        is SettingsScreen.SmartGestures -> stringResource(R.string.sub_gestures)
        is SettingsScreen.QuickActions -> stringResource(R.string.sub_quick_actions)
        is SettingsScreen.CorrectionsSuggestions -> stringResource(R.string.sub_corrections)
        is SettingsScreen.PersonalDictionary -> stringResource(R.string.sub_personal_dict)
        is SettingsScreen.Clipboard -> stringResource(R.string.sub_clipboard)
        is SettingsScreen.ClipboardManager -> stringResource(R.string.sub_manage_clips)
        is SettingsScreen.Translator -> stringResource(R.string.sub_translator)
        is SettingsScreen.Api -> stringResource(R.string.sub_api)
        is SettingsScreen.VoiceTyping -> stringResource(R.string.sub_voice)
        is SettingsScreen.BackupRestore -> stringResource(R.string.sub_backup)
        is SettingsScreen.About -> null
        is SettingsScreen.Onboarding -> stringResource(R.string.sub_welcome)
    }

    val isMain = screen == SettingsScreen.Main

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(start = Spacing.xl, top = Spacing.xl, end = Spacing.xl, bottom = Spacing.md),
        verticalAlignment = Alignment.CenterVertically
    ) {
        AnimatedContent(
            targetState = isMain,
            transitionSpec = { fadeIn(tween(200)) togetherWith fadeOut(tween(200)) },
            label = "TopBarIconTransition"
        ) { mainState ->
            if (mainState) {
                Box(
                    modifier = Modifier
                        .size(48.dp)
                        .clip(RoundedCornerShape(AppRadius.lg))
                        .background(colors.iconBackground),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        painter = painterResource(R.drawable.ic_nboard_mark),
                        contentDescription = "NBoard Plus",
                        tint = colors.textPrimary,
                        modifier = Modifier.size(28.dp)
                    )
                }
            } else {
                val backLabel = stringResource(R.string.back)
                Box(
                    modifier = Modifier
                        .size(48.dp)
                        .clip(RoundedCornerShape(AppRadius.pill))
                        .clickable(
                            onClickLabel = backLabel,
                            role = Role.Button,
                            onClick = onBack
                        )
                        .semantics { contentDescription = backLabel }
                        .padding(4.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Box(
                        modifier = Modifier
                            .size(40.dp)
                            .clip(RoundedCornerShape(AppRadius.pill))
                            .background(colors.iconBackground),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = null,
                            tint = colors.textPrimary,
                            modifier = Modifier.size(22.dp)
                        )
                    }
                }
            }
        }

        Spacer(modifier = Modifier.width(Spacing.lg))

        AnimatedContent(
            targetState = title to subtitle,
            transitionSpec = { fadeIn(tween(200)) togetherWith fadeOut(tween(200)) },
            label = "TopBarTitleTransition",
            modifier = Modifier.weight(1f)
        ) { (t, s) ->
            Column {
                Text(
                    text = t,
                    fontSize = 22.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = colors.textPrimary,
                    lineHeight = 28.sp
                )
                if (!s.isNullOrBlank()) {
                    Text(
                        text = s,
                        fontSize = 13.sp,
                        color = colors.textSecondary,
                        lineHeight = 18.sp,
                        modifier = Modifier.padding(top = Spacing.xs)
                    )
                }
            }
        }
    }
}

@Composable
fun SettingsFooter() {
    val colors = LocalSettingsColors.current
    val context = LocalContext.current
    val version = remember {
        runCatching {
            context.packageManager.getPackageInfo(context.packageName, 0).versionName
        }.getOrNull().orEmpty()
    }
    Column(
        modifier = Modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Icon(
            painter = painterResource(R.drawable.ic_nboard_mark),
            contentDescription = null,
            tint = colors.textSecondary,
            modifier = Modifier.size(28.dp)
        )
        Spacer(modifier = Modifier.height(Spacing.sm))
        Text(
            text = stringResource(R.string.app_name),
            fontSize = 14.sp,
            fontWeight = FontWeight.SemiBold,
            color = colors.textPrimary
        )
        if (version.isNotBlank()) {
            Text(
                text = stringResource(R.string.footer_version, version),
                fontSize = 11.sp,
                color = colors.textSecondary,
                modifier = Modifier.padding(top = Spacing.xs)
            )
        }
        Text(
            text = stringResource(R.string.footer_credit),
            fontSize = 12.sp,
            color = colors.textSecondary,
            modifier = Modifier.padding(top = Spacing.sm)
        )
        Text(
            text = stringResource(R.string.footer_tagline),
            fontSize = 11.sp,
            color = colors.textSecondary.copy(alpha = 0.7f),
            modifier = Modifier.padding(top = Spacing.xs)
        )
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
private fun SettingsItemContent(
    title: String,
    subtitle: String?,
    icon: ImageVector?,
    @DrawableRes iconResId: Int?,
    iconTint: Color,
    badge: String?,
    titleFontWeight: FontWeight,
    verticalPadding: Dp,
    enabled: Boolean,
    trailing: @Composable () -> Unit
) {
    val colors = LocalSettingsColors.current
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = Spacing.lg, vertical = verticalPadding),
        verticalAlignment = Alignment.CenterVertically
    ) {
        if (icon != null || iconResId != null) {
            SettingsItemIcon(
                icon = icon,
                iconResId = iconResId,
                iconTint = iconTint,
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
                    color = if (enabled) colors.textPrimary else colors.textSecondary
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
        trailing()
    }
}

private fun dividerStart(hasIcon: Boolean): Dp =
    Spacing.lg + if (hasIcon) 40.dp + Spacing.lg else 0.dp

@Composable
fun SettingsNavigationItem(
    title: String,
    subtitle: String? = null,
    icon: ImageVector? = null,
    @DrawableRes iconResId: Int? = null,
    iconTint: Color? = null,
    titleFontWeight: FontWeight = FontWeight.SemiBold,
    badge: String? = null,
    position: GroupPosition? = null,
    showDivider: Boolean = true,
    showChevron: Boolean = false,
    enabled: Boolean = true,
    onClick: () -> Unit
) {
    val colors = LocalSettingsColors.current
    val effectiveTint = iconTint ?: colors.textSecondary
    val hasIcon = icon != null || iconResId != null
    val shape = position?.let { getGroupItemShape(it) }

    val row: @Composable () -> Unit = {
        SettingsItemContent(
            title = title,
            subtitle = subtitle,
            icon = icon,
            iconResId = iconResId,
            iconTint = effectiveTint,
            badge = badge,
            titleFontWeight = titleFontWeight,
            verticalPadding = Spacing.lg,
            enabled = enabled,
            trailing = {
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
        )
    }

    val clickableRow: @Composable () -> Unit = {
        val openLabel = stringResource(R.string.open_item, title)
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .then(
                    if (enabled) Modifier.clickable(
                        onClickLabel = openLabel,
                        role = Role.Button,
                        onClick = onClick
                    ) else Modifier
                )
                .then(if (!enabled) Modifier.alpha(0.5f) else Modifier)
        ) { row() }
    }

    if (shape != null) {
        Card(
            modifier = Modifier.fillMaxWidth().clip(shape),
            shape = shape,
            colors = CardDefaults.cardColors(containerColor = colors.cardBackground)
        ) { clickableRow() }
    } else {
        Column {
            clickableRow()
            if (showDivider) {
                HorizontalDivider(
                    modifier = Modifier.padding(start = dividerStart(hasIcon), end = Spacing.lg),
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
    enabled: Boolean = true,
    onCheckedChange: (Boolean) -> Unit
) {
    val colors = LocalSettingsColors.current
    val effectiveTint = iconTint ?: colors.textSecondary
    val hasIcon = icon != null || iconResId != null
    val shape = position?.let { getGroupItemShape(it) }

    val row: @Composable () -> Unit = {
        SettingsItemContent(
            title = title,
            subtitle = subtitle,
            icon = icon,
            iconResId = iconResId,
            iconTint = effectiveTint,
            badge = badge,
            titleFontWeight = FontWeight.SemiBold,
            verticalPadding = verticalPadding,
            enabled = enabled,
            trailing = {
                Spacer(modifier = Modifier.width(Spacing.md))
                Switch(
                    checked = checked,
                    onCheckedChange = null,
                    enabled = enabled,
                    colors = SwitchDefaults.colors(
                        checkedThumbColor = Color.White,
                        checkedTrackColor = colors.accent,
                        uncheckedThumbColor = colors.textSecondary,
                        uncheckedTrackColor = colors.iconBackground,
                        uncheckedBorderColor = colors.inputBorder
                    )
                )
            }
        )
    }

    val clickableRow: @Composable () -> Unit = {
        val stateLabel =
            if (checked) stringResource(R.string.state_on) else stringResource(R.string.state_off)
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .toggleable(
                    value = checked,
                    enabled = enabled,
                    role = Role.Switch,
                    onValueChange = onCheckedChange
                )
                .semantics { stateDescription = stateLabel }
                .then(if (!enabled) Modifier.alpha(0.5f) else Modifier)
        ) { row() }
    }

    if (shape != null) {
        Card(
            modifier = Modifier.fillMaxWidth().clip(shape),
            shape = shape,
            colors = CardDefaults.cardColors(containerColor = colors.cardBackground)
        ) { clickableRow() }
    } else {
        Column {
            clickableRow()
            if (showDivider) {
                HorizontalDivider(
                    modifier = Modifier.padding(start = dividerStart(hasIcon), end = Spacing.lg),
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
