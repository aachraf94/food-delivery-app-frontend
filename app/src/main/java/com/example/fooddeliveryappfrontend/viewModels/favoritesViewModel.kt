package com.example.fooddeliveryappfrontend.viewModels

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.fooddeliveryappfrontend.data.local.PreferencesHelper
import com.example.fooddeliveryappfrontend.data.local.PreferencesManager
import com.example.fooddeliveryappfrontend.model.MenuItem
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

// FavoritesViewModel.kt
class FavoritesViewModel : ViewModel() {
    private lateinit var preferencesHelper: PreferencesHelper
    private val _favorites = MutableStateFlow<Map<String, List<MenuItem>>>(emptyMap())
    val favorites: StateFlow<Map<String, List<MenuItem>>> = _favorites.asStateFlow()

    fun init(context: Context) {
        preferencesHelper = PreferencesManager.getInstance(context)
        loadSavedFavorites()
    }

    private fun loadSavedFavorites() {
        viewModelScope.launch {
            val savedFavorites = preferencesHelper.getFavorites()
            _favorites.value = savedFavorites
        }
    }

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

        // Save to SharedPreferences
        viewModelScope.launch {
            preferencesHelper.saveFavorites(currentFavorites)
        }
    }

    fun isFavorite(menuItemId: String): Boolean {
        return _favorites.value.any { (_, items) ->
            items.any { it.id == menuItemId }
        }
    }
}
