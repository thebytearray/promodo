package org.thebytearray.promodo.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val LightColorScheme = lightColorScheme(
    primary = NeutralLight.primary,
    onPrimary = NeutralLight.primaryForeground,
    secondary = NeutralLight.secondary,
    onSecondary = NeutralLight.secondaryForeground,
    tertiary = NeutralLight.accent,
    onTertiary = NeutralLight.accentForeground,
    background = NeutralLight.background,
    onBackground = NeutralLight.foreground,
    surface = NeutralLight.card,
    onSurface = NeutralLight.cardForeground,
    surfaceVariant = NeutralLight.muted,
    onSurfaceVariant = NeutralLight.mutedForeground,
    error = NeutralLight.destructive,
    onError = NeutralLight.destructiveForeground,
    outline = NeutralLight.border,
    outlineVariant = NeutralLight.input,
)

private val DarkColorScheme = darkColorScheme(
    primary = NeutralDark.primary,
    onPrimary = NeutralDark.primaryForeground,
    secondary = NeutralDark.secondary,
    onSecondary = NeutralDark.secondaryForeground,
    tertiary = NeutralDark.accent,
    onTertiary = NeutralDark.accentForeground,
    background = NeutralDark.background,
    onBackground = NeutralDark.foreground,
    surface = NeutralDark.card,
    onSurface = NeutralDark.cardForeground,
    surfaceVariant = NeutralDark.muted,
    onSurfaceVariant = NeutralDark.mutedForeground,
    error = NeutralDark.destructive,
    onError = NeutralDark.destructiveForeground,
    outline = NeutralDark.border,
    outlineVariant = NeutralDark.input,
)

@Composable
fun PromodoTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}