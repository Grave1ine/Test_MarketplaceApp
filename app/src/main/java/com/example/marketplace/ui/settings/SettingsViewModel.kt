package com.example.marketplace.ui.settings

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class SettingsViewModel @Inject constructor(
    private val repository: SettingsRepository
): ViewModel() {

    val isDarkTheme = repository.isDarkTheme
        .stateIn(viewModelScope, SharingStarted.Lazily, false)

    val language = repository.language
        .stateIn(viewModelScope, SharingStarted.Lazily, "ru")

    fun toggleTheme() {
        viewModelScope.launch { repository.toggleTheme() }
    }

    fun toggleLanguage() {
        viewModelScope.launch { repository.toggleLanguage() }
    }
}