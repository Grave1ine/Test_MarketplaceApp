package com.example.marketplace.ui.splash

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.core_network.ProductsApi
import dagger.hilt.android.lifecycle.HiltViewModel
import jakarta.inject.Inject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

@HiltViewModel
class SplashViewModel @Inject constructor(
    private val api: ProductsApi
) : ViewModel() {

    private val _loadingFinished = MutableStateFlow(false)
    val loadingFinished = _loadingFinished.asStateFlow()

    init {
        viewModelScope.launch {
            try {
                api.getProducts() // просто проверяем загрузку
                _loadingFinished.value = true
            } catch (e: Exception) {
                _loadingFinished.value = true
            }
        }
    }
}