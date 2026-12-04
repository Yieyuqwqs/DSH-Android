package io.github.jackwener.dsh.core.designsystem

import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color

// Ported from Claude's design language (warm cream canvas, clay accent, editorial serif) onto the
// DSH alias palette. The token names are unchanged so every feature keeps reading `Dsh.colors`.
//   canvas #FAF9F5 · surface-soft #F5F0E8 · surface-card #EFE9DE · cream-strong #E8E0D2
//   ink #141413 · body #3D3D3A · muted #6C6A64 · muted-soft #8E8B82 · hairline #E6DFD8
//   clay #CC785C · clay-active #A9583E · teal #5DB8A6 · amber #E8A55A · success #5DB872 · error #C64545
// The DeepSeek whale stays the brand mark (see Brand.kt): only the palette changes.

/** The DSH alias palette. Feature code reads these through [Dsh.colors]; M3 roles are derived from them. */
@Immutable
data class DshColors(
    val isDark: Boolean,
    // labels
    val labelPrimary: Color,
    val labelSecondary: Color,
    val labelTertiary: Color,
    val labelCaption: Color,
    val labelDimmed: Color,
    val labelOnPrimary: Color,
    val labelShimmer: Color,
    val deepDiving: Color,
    val deepDivingShimmer: Color,
    val link: Color,
    val menuIcon: Color,
    // surfaces
    val bgBase: Color,
    val bgLayer1: Color,
    val bgLayer2: Color,
    val bgLayer3: Color,
    val bgModule: Color,
    val bgSkeleton: Color,
    val sidebar: Color,
    val sidebarActive: Color,
    val bubble: Color,
    val inputMajor: Color,
    val selector: Color,
    val codeBlock: Color,
    val codeBanner: Color,
    val inlineCode: Color,
    val menuFill: Color,
    val toastBg: Color,
    // borders
    val borderL1: Color,
    val borderL2: Color,
    val borderL3: Color,
    val borderL4: Color,
    // brand / buttons / interaction
    val brandPrimary: Color,
    val buttonPrimaryDimmed: Color,
    val info: Color,
    val floating: Color,
    val hover: Color,
    val pressed: Color,
    val hoverSolid: Color,
    val hoverDanger: Color,
    val switchThumbOff: Color,
    val business: Color,
    val businessTertiary: Color,
    // status
    val error: Color,
    val errorSecondary: Color,
    val success: Color,
    val successSecondary: Color,
    val successTertiary: Color,
    val warn: Color,
    val warnSecondary: Color,
    val warnLabel: Color,
    val warnTertiary: Color,
    val amber: Color,
    val idle: Color,
    val diffAdded: Color,
    val diffDeleted: Color,
    val scrim: Color,
    // trajectory kinds (dsh context-meter segment colors)
    val kindSystem: Color,
    val kindTools: Color,
    val kindMessages: Color,
)

val LightDsh = DshColors(
    isDark = false,
    labelPrimary = Color(0xFF141413), labelSecondary = Color(0xFF6C6A64), labelTertiary = Color(0xFF8E8B82), labelCaption = Color(0xFFA09D96),
    labelDimmed = Color(0xFFE8E0D2), labelOnPrimary = Color(0xFFFFFFFF), labelShimmer = Color(0x4D141413),
    deepDiving = Color(0xFFA9583E), deepDivingShimmer = Color(0xFF8A4530), link = Color(0xFFA9583E), menuIcon = Color(0xFF3D3D3A),
    bgBase = Color(0xFFFAF9F5), bgLayer1 = Color(0xFFFAF9F5), bgLayer2 = Color(0xFFFFFFFF), bgLayer3 = Color(0xFFFFFFFF),
    bgModule = Color(0xFFF5F0E8), bgSkeleton = Color(0x0F141413), sidebar = Color(0xFFF5F0E8), sidebarActive = Color(0xFFE8E0D2),
    bubble = Color(0xFFEFE9DE), inputMajor = Color(0xFFFFFFFF), selector = Color(0xFFF5F0E8),
    codeBlock = Color(0xFFF5F0E8), codeBanner = Color(0xFFEFE9DE), inlineCode = Color(0xFFEFE9DE), menuFill = Color(0xF0FAF9F5),
    toastBg = Color(0xFF252523),
    borderL1 = Color(0x0F141413), borderL2 = Color(0x1A141413), borderL3 = Color(0x26141413), borderL4 = Color(0x33141413),
    brandPrimary = Color(0xFFCC785C), buttonPrimaryDimmed = Color(0xFFE6DFD8), info = Color(0xFFCC785C), floating = Color(0xFFFFFFFF),
    hover = Color(0x0F141413), pressed = Color(0x1A141413), hoverSolid = Color(0xFFF5F0E8), hoverDanger = Color(0x14C64545),
    switchThumbOff = Color(0xFFFFFFFF), business = Color(0xFFCC785C), businessTertiary = Color(0xFFF5E3DC),
    error = Color(0xFFC64545), errorSecondary = Color(0xFFD96A6A), success = Color(0xFF5DB872), successSecondary = Color(0xFF7FCB90),
    successTertiary = Color(0xFFE7F4EA), warn = Color(0xFFD4A017), warnSecondary = Color(0xFFE8A55A), warnLabel = Color(0xFFB07E12),
    warnTertiary = Color(0xFFFBF3DF), amber = Color(0xFFD4A017), idle = Color(0xFFDAD5C8),
    diffAdded = Color(0x145DB872), diffDeleted = Color(0x14C64545), scrim = Color(0x40141413),
    kindSystem = Color(0xFFA09D96), kindTools = Color(0xFF5DB8A6), kindMessages = Color(0xFFE8A55A),
)

val DarkDsh = DshColors(
    isDark = true,
    labelPrimary = Color(0xFFFAF9F5), labelSecondary = Color(0xFFA09D96), labelTertiary = Color(0xFF8E8B82), labelCaption = Color(0xFF6C6A64),
    labelDimmed = Color(0xFF3D3D3A), labelOnPrimary = Color(0xFF141413), labelShimmer = Color(0x73FAF9F5),
    deepDiving = Color(0xFFE0A18B), deepDivingShimmer = Color(0xFFEFBBA8), link = Color(0xFFE0A18B), menuIcon = Color(0xFFEBE6DF),
    bgBase = Color(0xFF1F1E1B), bgLayer1 = Color(0xFF252320), bgLayer2 = Color(0xFF252320), bgLayer3 = Color(0xFF2B2926),
    bgModule = Color(0xFF2B2926), bgSkeleton = Color(0x14FAF9F5), sidebar = Color(0xFF181715), sidebarActive = Color(0xFF2B2926),
    bubble = Color(0xFF252320), inputMajor = Color(0xFF252320), selector = Color(0xFF2B2926),
    codeBlock = Color(0xFF181715), codeBanner = Color(0xFF252320), inlineCode = Color(0xFF252320), menuFill = Color(0xF0252320),
    toastBg = Color(0xFF3D3D3A),
    borderL1 = Color(0x0FFAF9F5), borderL2 = Color(0x1FFAF9F5), borderL3 = Color(0x29FAF9F5), borderL4 = Color(0x33FAF9F5),
    brandPrimary = Color(0xFFFAF9F5), buttonPrimaryDimmed = Color(0xFF3D3D3A), info = Color(0xFFCC785C), floating = Color(0xFF252320),
    hover = Color(0x14FAF9F5), pressed = Color(0x24FAF9F5), hoverSolid = Color(0xFF2B2926), hoverDanger = Color(0x26C64545),
    switchThumbOff = Color(0xFF8E8B82), business = Color(0xFFCC785C), businessTertiary = Color(0xFF4A3229),
    error = Color(0xFFD96A6A), errorSecondary = Color(0xFFE08080), success = Color(0xFF6FCB85), successSecondary = Color(0xFF83D296),
    successTertiary = Color(0xFF22342A), warn = Color(0xFFE8A55A), warnSecondary = Color(0xFFEFB878), warnLabel = Color(0xFFE8A55A),
    warnTertiary = Color(0xFF33291B), amber = Color(0xFFE8A55A), idle = Color(0xFF6C6A64),
    diffAdded = Color(0x1F6FCB85), diffDeleted = Color(0x1FD96A6A), scrim = Color(0x80000000),
    kindSystem = Color(0xFF8E8B82), kindTools = Color(0xFF5DB8A6), kindMessages = Color(0xFFE8A55A),
)

internal fun schemeOf(c: DshColors) = if (c.isDark) darkColorScheme(
    primary = c.brandPrimary, onPrimary = c.labelOnPrimary, primaryContainer = c.buttonPrimaryDimmed, onPrimaryContainer = c.labelPrimary,
    secondary = c.business, onSecondary = c.labelOnPrimary, secondaryContainer = c.businessTertiary, onSecondaryContainer = c.labelPrimary,
    tertiary = Color(0xFFCC785C), background = c.bgBase, onBackground = c.labelPrimary, surface = c.bgBase, onSurface = c.labelPrimary,
    onSurfaceVariant = c.labelSecondary, surfaceDim = c.sidebar, surfaceContainerLowest = c.bgBase, surfaceContainerLow = c.bgLayer1,
    surfaceContainer = c.bgLayer2, surfaceContainerHigh = c.bgLayer3, surfaceContainerHighest = c.bgModule, surfaceVariant = c.hoverSolid,
    inverseSurface = c.toastBg, inverseOnSurface = Color(0xFFFAF9F5), inversePrimary = Color(0xFFA9583E), outline = c.borderL4, outlineVariant = c.borderL2,
    error = c.error, onError = Color(0xFF141413), errorContainer = Color(0xFF4A2020), onErrorContainer = Color(0xFFF7DEDE), scrim = c.scrim,
    surfaceTint = Color.Transparent,
) else lightColorScheme(
    primary = c.brandPrimary, onPrimary = c.labelOnPrimary, primaryContainer = c.buttonPrimaryDimmed, onPrimaryContainer = c.labelPrimary,
    secondary = c.business, onSecondary = Color.White, secondaryContainer = c.businessTertiary, onSecondaryContainer = Color(0xFF5C2E1E),
    tertiary = Color(0xFFA9583E), background = c.bgBase, onBackground = c.labelPrimary, surface = c.bgBase, onSurface = c.labelPrimary,
    onSurfaceVariant = c.labelSecondary, surfaceDim = c.sidebar, surfaceContainerLowest = c.bgBase, surfaceContainerLow = c.bgLayer1,
    surfaceContainer = c.bgLayer2, surfaceContainerHigh = c.bgLayer3, surfaceContainerHighest = c.bgModule, surfaceVariant = c.hoverSolid,
    inverseSurface = c.toastBg, inverseOnSurface = Color(0xFFFAF9F5), inversePrimary = Color(0xFFE0A18B), outline = c.borderL4, outlineVariant = c.borderL2,
    error = c.error, onError = Color.White, errorContainer = Color(0xFFF7DEDE), onErrorContainer = Color(0xFF6E2222), scrim = c.scrim,
    surfaceTint = Color.Transparent,
)

val LocalDshColors = staticCompositionLocalOf { LightDsh }
