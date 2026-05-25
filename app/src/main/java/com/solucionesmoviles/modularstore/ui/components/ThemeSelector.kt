package com.solucionesmoviles.modularstore.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.solucionesmoviles.modularstore.ui.theme.AppThemeMode
import com.solucionesmoviles.modularstore.ui.theme.BluePrimary
import com.solucionesmoviles.modularstore.ui.theme.GreenPrimary
import com.solucionesmoviles.modularstore.ui.theme.PurplePrimary
import com.solucionesmoviles.modularstore.ui.theme.OrangePrimary

@Composable
fun ThemeSelector(
    selectedTheme: AppThemeMode,
    onThemeSelected: (AppThemeMode) -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(vertical = 12.dp, horizontal = 16.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = "Estilo de Tema",
            style = MaterialTheme.typography.titleMedium,
            color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.8f)
        )

        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            val themes = listOf(
                AppThemeMode.BLUE to BluePrimary,
                AppThemeMode.GREEN to GreenPrimary,
                AppThemeMode.PURPLE to PurplePrimary,
                AppThemeMode.ORANGE to OrangePrimary
            )

            themes.forEach { (themeMode, color) ->
                val isSelected = selectedTheme == themeMode
                Box(
                    modifier = Modifier
                        .size(32.dp)
                        .clip(CircleShape)
                        .background(color)
                        .border(
                            width = if (isSelected) 3.dp else 1.dp,
                            color = if (isSelected) MaterialTheme.colorScheme.primary else Color.LightGray,
                            shape = CircleShape
                        )
                        .clickable { onThemeSelected(themeMode) }
                )
            }
        }
    }
}