package com.ss.friendmap.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable

private val FriendMapDarkColorScheme = darkColorScheme(
    primary = AccentBlue,
    onPrimary = TextPrimary,
    primaryContainer = NavySurfaceCard,
    onPrimaryContainer = AccentBlueBright,
    secondary = AccentPurple,
    onSecondary = TextPrimary,
    secondaryContainer = NavySurfaceElevated,
    onSecondaryContainer = AccentPurpleBright,
    tertiary = AccentCyan,
    onTertiary = NavyDeep,
    background = NavyDeep,
    onBackground = TextPrimary,
    surface = NavySurface,
    onSurface = TextPrimary,
    surfaceVariant = NavySurfaceElevated,
    onSurfaceVariant = TextSecondary,
    outline = NavyBorder,
    outlineVariant = NavySurfaceCard,
    error = StatusRose,
    onError = TextPrimary
)

@Composable
fun FriendMapTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = FriendMapDarkColorScheme,
        typography = FriendMapTypography,
        shapes = FriendMapShapes,
        content = content
    )
}
