package com.example.marketplace.ui

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.List
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.marketplace.SelectedProduct
import com.example.marketplace.ui.favorite.FavoritesScreen
import com.example.marketplace.ui.product.ProductsScreen
import com.example.marketplace.ui.productDetailsScreen.ProductDetailsScreen
import com.example.marketplace.ui.settings.SettingsScreen


@Composable
fun MainScreen() {
    val navController = rememberNavController()

    Scaffold(
        bottomBar = {
            NavigationBar {
                NavigationBarItem(
                    icon = { Icon(Icons.Default.List, contentDescription = "Все товары") },
                    selected = false,
                    onClick = { navController.navigate("allProducts") }
                )
                NavigationBarItem(
                    icon = { Icon(Icons.Default.Favorite, contentDescription = "Избранное") },
                    selected = false,
                    onClick = { navController.navigate("favorites") }
                )
                NavigationBarItem(
                    icon = { Icon(Icons.Default.Settings, contentDescription = "Настройки") },
                    selected = false,
                    onClick = { navController.navigate("settings") }
                )
            }
        }
    ) { padding ->
        NavHost(
            navController,
            startDestination = "allProducts",
            modifier = Modifier.padding(padding)
        ) {

            composable("allProducts") {
                ProductsScreen(navController)
            }

            composable("favorites") {
                FavoritesScreen(navController = navController)
            }

            composable("settings") {
                SettingsScreen()
            }

            composable("details") {
                ProductDetailsScreen(
                    product = SelectedProduct.product!!,
                    onBack = { navController.popBackStack() }
                )
            }
        }
    }
}