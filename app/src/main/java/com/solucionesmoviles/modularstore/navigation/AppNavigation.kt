package com.solucionesmoviles.modularstore.navigation

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.solucionesmoviles.modularstore.ui.screens.DetailScreen
import com.solucionesmoviles.modularstore.ui.screens.HomeScreen
import com.solucionesmoviles.modularstore.ui.screens.FavoritesScreen
import com.solucionesmoviles.modularstore.ui.screens.CartScreen
import com.solucionesmoviles.modularstore.ui.theme.AppThemeMode
import com.solucionesmoviles.modularstore.viewmodel.StoreViewModel

@Composable
fun AppNavigation(
    currentTheme: AppThemeMode,
    onThemeChange: (String) -> Unit
) {
    // Inicializa el NavController que gestiona el historial de pantallas
    val navController = rememberNavController()
    
    // Compartir el ViewModel en toda la estructura de navegación
    val storeViewModel: StoreViewModel = viewModel()

    // Definimos el contenedor de navegación y la pantalla de inicio ("home")
    NavHost(
        navController = navController,
        startDestination = "home"
    ) {
        // Ruta para la pantalla principal
        composable("home") {
            HomeScreen(
                navController = navController,
                viewModel = storeViewModel,
                currentTheme = currentTheme,
                onThemeChange = onThemeChange
            )
        }
        composable("favorites") {
            FavoritesScreen(
                navController = navController,
                viewModel = storeViewModel
            )
        }
        composable("cart") {
            CartScreen(
                navController = navController,
                viewModel = storeViewModel
            )
        }
        // Ruta para la pantalla de detalles, recibiendo el ID del producto
        composable("detail/{productId}") { backStackEntry ->
            val productId = backStackEntry.arguments?.getString("productId")?.toIntOrNull() ?: 0

            DetailScreen(
                productId = productId,
                viewModel = storeViewModel,
                navController = navController
            )
        }
    }
}