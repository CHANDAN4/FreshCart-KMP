package com.app.freshcart.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val LightColorScheme = lightColorScheme(
    primary = FreshGreen,
    onPrimary = TextOnPrimary,
    primaryContainer = FreshGreenContainer,
    onPrimaryContainer = FreshGreenDark,
    secondary = FreshOrange,
    onSecondary = NeutralWhite,
    secondaryContainer = FreshOrangeContainer,
    onSecondaryContainer = FreshOrange,
    tertiary = AdminBlue,
    onTertiary = NeutralWhite,
    tertiaryContainer = AdminBlueContainer,
    onTertiaryContainer = AdminBlue,
    background = NeutralBackground,
    onBackground = TextPrimary,
    surface = NeutralSurface,
    onSurface = TextPrimary,
    surfaceVariant = NeutralCard,
    onSurfaceVariant = TextSecondary,
    outline = NeutralBorder,
    outlineVariant = NeutralDivider,
    error = StatusError,
    onError = NeutralWhite,
    errorContainer = Color(0xFFFFDAD6),
    onErrorContainer = Color(0xFF410002),
    inverseSurface = TextPrimary,
    inverseOnSurface = NeutralSurface,
    inversePrimary = FreshGreenLight,
    surfaceTint = FreshGreen,
    scrim = Color(0xFF000000)
)

private val DarkColorScheme = darkColorScheme(
    primary = FreshGreenLight,
    onPrimary = FreshGreenDark,
    primaryContainer = FreshGreenDark,
    onPrimaryContainer = FreshGreenContainer,
    secondary = FreshOrangeLight,
    onSecondary = Color(0xFF4A1800),
    secondaryContainer = FreshOrange,
    onSecondaryContainer = FreshOrangeContainer,
    tertiary = AdminBlueLight,
    onTertiary = Color(0xFF003399),
    tertiaryContainer = AdminBlue,
    onTertiaryContainer = AdminBlueContainer,
    background = DarkBackground,
    onBackground = Color(0xFFE8F5E9),
    surface = DarkSurface,
    onSurface = Color(0xFFE8F5E9),
    surfaceVariant = DarkCard,
    onSurfaceVariant = Color(0xFFB8D4B8),
    outline = DarkBorder,
    outlineVariant = Color(0xFF2E4A2E),
    error = Color(0xFFFFB4AB),
    onError = Color(0xFF690005),
    errorContainer = Color(0xFF93000A),
    onErrorContainer = Color(0xFFFFDAD6),
    inverseSurface = Color(0xFFE8F5E9),
    inverseOnSurface = DarkBackground,
    inversePrimary = FreshGreen,
    surfaceTint = FreshGreenLight
)

@Composable
fun FreshCartTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme

    MaterialTheme(
        colorScheme = colorScheme,
        typography = FreshCartTypography,
        content = content
    )
}
