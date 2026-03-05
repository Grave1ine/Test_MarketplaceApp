package com.example.marketplace

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.marketplace.ui.theme.MarketplaceTheme
import androidx.compose.runtime.*
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.marketplace.ui.MainScreen
import com.example.marketplace.ui.splash.SplashScreen
import com.example.marketplace.ui.splash.SplashViewModel
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MarketplaceTheme {
                val splashViewModel: SplashViewModel = hiltViewModel()
                var showMainScreen by remember { mutableStateOf(false) }

                if (showMainScreen) {
                    MarketplaceApp()
                } else {
                    SplashScreen(viewModel = splashViewModel) {
                        showMainScreen = true
                    }
                }
            }
        }
    }
}