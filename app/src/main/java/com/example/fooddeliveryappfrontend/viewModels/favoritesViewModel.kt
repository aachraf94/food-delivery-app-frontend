package com.example.fooddeliveryappfrontend.viewModels

import androidx.lifecycle.ViewModel
import com.example.fooddeliveryappfrontend.model.MenuItem
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

// FavoritesViewModel.kt
class FavoritesViewModel : ViewModel() {
    private val _favorites = MutableStateFlow<Map<String, List<MenuItem>>>(emptyMap())
    val favorites: StateFlow<Map<String, List<MenuItem>>> = _favorites.asStateFlow()

    fun toggleFavorite(restaurantName: String, menuItem: MenuItem) {
        val currentFavorites = _favorites.value.toMutableMap()
        val restaurantFavorites = currentFavorites[restaurantName]?.toMutableList() ?: mutableListOf()

        if (restaurantFavorites.any { it.id == menuItem.id }) {
            // Remove from favorites
            restaurantFavorites.removeAll { it.id == menuItem.id }
            if (restaurantFavorites.isEmpty()) {
                currentFavorites.remove(restaurantName)
            } else {
                currentFavorites[restaurantName] = restaurantFavorites
            }
        } else {
            // Add to favorites
            restaurantFavorites.add(menuItem.copy(isFavorite = true))
            currentFavorites[restaurantName] = restaurantFavorites
        }

        _favorites.value = currentFavorites
    }

    fun isFavorite(menuItemId: String): Boolean {
        return _favorites.value.any { (_, items) ->
            items.any { it.id == menuItemId }
        }
    }
}
