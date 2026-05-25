package com.solucionesmoviles.modularstore

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import com.solucionesmoviles.modularstore.navigation.AppNavigation
import com.solucionesmoviles.modularstore.ui.theme.AppThemeMode
import com.solucionesmoviles.modularstore.ui.theme.ModularStoreTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            // Estado para manejar el tema actual
            var currentTheme by remember { mutableStateOf(AppThemeMode.BLUE) }

            ModularStoreTheme(themeMode = currentTheme) {
                AppNavigation(
                    currentTheme = currentTheme,
                    onThemeChange = { themeString ->
                        currentTheme = when (themeString) {
                            "GREEN" -> AppThemeMode.GREEN
                            "PURPLE" -> AppThemeMode.PURPLE
                            "ORANGE" -> AppThemeMode.ORANGE
                            else -> AppThemeMode.BLUE
                        }
                    }
                )
            }
        }
    }
}