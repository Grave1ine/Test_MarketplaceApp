package com.example.marketplace

import androidx.compose.runtime.mutableStateListOf

object FavoritesRepository {

    private val favorites = mutableStateListOf<String>()

    fun toggleFavorite(id: String) {
        if (favorites.contains(id)) {
            favorites.remove(id)
        } else {
            favorites.add(id)
        }
    }

    fun isFavorite(id: String): Boolean {
        return favorites.contains(id)
    }

    fun getFavorites(): List<String> {
        return favorites
    }
}