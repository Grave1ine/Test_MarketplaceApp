package com.example.marketplace.ui.favorite

import androidx.lifecycle.ViewModel
import com.example.core_network.ProductDto
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import javax.inject.Inject

@HiltViewModel
class FavoritesViewModel @Inject constructor() : ViewModel() {
    private val _favorites = MutableStateFlow<List<ProductDto>>(emptyList())
    val favorites = _favorites.asStateFlow()

    fun addFavorite(product: ProductDto) {
        _favorites.value = _favorites.value + product
    }

    fun removeFavorite(product: ProductDto) {
        _favorites.value = _favorites.value - product
    }
}