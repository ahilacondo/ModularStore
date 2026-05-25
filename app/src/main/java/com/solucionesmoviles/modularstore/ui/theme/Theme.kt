package com.solucionesmoviles.modularstore.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

enum class AppThemeMode {
    BLUE, GREEN, PURPLE, ORANGE
}

@Composable
fun ModularStoreTheme(
    themeMode: AppThemeMode,
    content: @Composable () -> Unit
) {
    val colorScheme = when (themeMode) {
        AppThemeMode.BLUE -> lightColorScheme(primary = BluePrimary)
        AppThemeMode.GREEN -> lightColorScheme(primary = GreenPrimary)
        AppThemeMode.PURPLE -> lightColorScheme(primary = PurplePrimary)
        AppThemeMode.ORANGE -> lightColorScheme(
            primary = OrangePrimary,
            background = OrangeBackground,
            surface = OrangeBackground
        )
    }
    val typography = if (themeMode == AppThemeMode.ORANGE) SunsetTypography else Typography

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}