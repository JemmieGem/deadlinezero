package com.example.deadlinezero.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable

private val DeadlineZeroColorScheme = darkColorScheme(
    primary = SoftGreen,
    secondary = LightGreen,
    tertiary = StreakOrange,
    background = DarkNavy,
    surface = SurfaceColor,
    onPrimary = WhiteText,
    onSecondary = WhiteText,
    onBackground = WhiteText,
    onSurface = WhiteText,
)

@Composable
fun DeadlineZeroTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = DeadlineZeroColorScheme,
        typography = Typography,
        content = content
    )
}