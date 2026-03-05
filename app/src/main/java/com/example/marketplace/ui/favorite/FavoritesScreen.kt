package com.example.marketplace.ui.favorite

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Modifier
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import com.example.marketplace.ui.product.ProductCard
import androidx.compose.runtime.getValue
import androidx.compose.foundation.lazy.items
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.marketplace.FavoritesRepository
import com.example.marketplace.ui.product.ProductsViewModel

@Composable
fun FavoritesScreen(
    viewModel: ProductsViewModel = hiltViewModel(),
    navController: NavController
) {

    val products by viewModel.products.collectAsState()
    val favoriteIds = FavoritesRepository.getFavorites()
    val favorites = products.filter { favoriteIds.contains(it.id) }

    LazyColumn(modifier = Modifier.fillMaxSize().padding(8.dp)) {
        items(favorites) { product ->
            ProductCard(
                product = product,
                navController = navController
            )
        }
    }
}