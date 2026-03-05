package com.example.marketplace

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import com.example.marketplace.ui.MainScreen
import com.example.marketplace.ui.settings.SettingsViewModel
import androidx.compose.runtime.getValue

@Composable
fun MarketplaceApp(settingsViewModel: SettingsViewModel = hiltViewModel()) {
    val isDark by settingsViewModel.isDarkTheme.collectAsState()

    MaterialTheme(
        colorScheme = if (isDark) darkColorScheme() else lightColorScheme()
    ) {
        MainScreen()
    }
}