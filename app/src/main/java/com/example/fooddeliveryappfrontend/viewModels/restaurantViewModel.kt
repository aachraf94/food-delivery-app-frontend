package com.example.fooddeliveryappfrontend.viewModels

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.fooddeliveryappfrontend.data.api.RestaurantsApi
import com.example.fooddeliveryappfrontend.data.api.ServiceProvider
import com.example.fooddeliveryappfrontend.data.local.PreferencesHelper
import com.example.fooddeliveryappfrontend.model.Cuisine
import com.example.fooddeliveryappfrontend.model.Restaurant
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class RestaurantViewModel() : ViewModel() {

    private val restaurantsApi = ServiceProvider.restaurantsApi
   private var preferencesHelper: PreferencesHelper? = null

    private val _restaurants = MutableStateFlow<List<Restaurant>>(emptyList())
    val restaurants: StateFlow<List<Restaurant>> = _restaurants.asStateFlow()

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()

    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error.asStateFlow()

    // Add search state
    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery.asStateFlow()

    private val _selectedCuisine = MutableStateFlow<Cuisine?>(null)
    val selectedCuisine: StateFlow<Cuisine?> = _selectedCuisine.asStateFlow()

    // Add this init function
    fun init(context: Context) {
        if (preferencesHelper == null) {
            preferencesHelper = PreferencesHelper(context)
        }
    }


    fun updateSearchQuery(query: String) {
        _searchQuery.value = query
        searchRestaurants()
    }

    fun updateSelectedCuisine(cuisine: Cuisine?) {
        _selectedCuisine.value = cuisine
        searchRestaurants()
    }

    private fun searchRestaurants() {
        viewModelScope.launch {
            _isLoading.value = true
            _error.value = null

            try {
                val token = preferencesHelper?.getToken()
                if (token == null) {
                    _error.value = "Not authenticated"
                    return@launch
                }

                val response = restaurantsApi.searchRestaurants(
                    token = "Bearer $token",
                    query = _searchQuery.value.takeIf { it.isNotBlank() },
                    cuisine = _selectedCuisine.value?.name
                )

                if (response.isSuccessful) {
                    response.body()?.let { restaurantResponse ->
                        if (restaurantResponse.success) {
                            _restaurants.value = restaurantResponse.data
                        } else {
                            _error.value = restaurantResponse.message
                        }
                    }
                } else {
                    _error.value = "Failed to fetch restaurants"
                }
            } catch (e: Exception) {
                _error.value = e.message ?: "Unknown error occurred"
            } finally {
                _isLoading.value = false
            }
        }
    }


    fun fetchRestaurants() {
        viewModelScope.launch {
            _isLoading.value = true
            _error.value = null

            try {
                val token = preferencesHelper?.getToken()
                if (token == null) {
                    _error.value = "Not authenticated"
                    return@launch
                }

                val response = restaurantsApi.getRestaurants("Bearer $token")

                if (response.isSuccessful) {
                    response.body()?.let { restaurantResponse ->
                        if (restaurantResponse.success) {
                            _restaurants.value = restaurantResponse.data
                        } else {
                            _error.value = restaurantResponse.message
                        }
                    }
                } else {
                    _error.value = "Failed to fetch restaurants"
                }
            } catch (e: Exception) {
                _error.value = e.message ?: "Unknown error occurred"
            } finally {
                _isLoading.value = false
            }
        }
    }


    private val _selectedRestaurant = MutableStateFlow<Restaurant?>(null)
    val selectedRestaurant: StateFlow<Restaurant?> = _selectedRestaurant.asStateFlow()

    // Simplified selectRestaurant function
    fun selectRestaurant(restaurantId: Int) {
        viewModelScope.launch {
            _selectedRestaurant.value = _restaurants.value.find { it.id == restaurantId }
            if (_selectedRestaurant.value == null) {
                _error.value = "Restaurant not found"
            }
        }
    }

}