package com.example.marketplace.ui.product

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.core_network.ProductDto
import com.example.core_network.ProductsApi
import dagger.hilt.android.lifecycle.HiltViewModel
import jakarta.inject.Inject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch



@HiltViewModel
class ProductsViewModel @Inject constructor(
    private val api: ProductsApi
) : ViewModel() {

    private val _products = MutableStateFlow<List<ProductDto>>(emptyList())
    val products = _products.asStateFlow()

    init {
        viewModelScope.launch {
            try {
                _products.value = api.getProducts()
            } catch (_: Exception) {
                _products.value = emptyList()
            }
        }
    }
}