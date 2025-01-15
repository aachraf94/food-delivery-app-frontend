package com.example.fooddeliveryappfrontend.viewModels

import android.content.Context
import android.util.Log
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
                Log.d("RestaurantViewModel", "Searching with query: ${_searchQuery.value}, cuisine: ${_selectedCuisine.value?.name}")

                val response = restaurantsApi.searchRestaurants(
                    token = "Bearer $token",
                    query = _searchQuery.value.takeIf { it.isNotBlank() },
                    cuisine = _selectedCuisine.value?.name
                )

                if (!response.isSuccessful) {
                    Log.e("RestaurantViewModel", "Search failed with code: ${response.code()}")
                    Log.e("RestaurantViewModel", "Error body: ${response.errorBody()?.string()}")
                }

                if (response.isSuccessful) {
                    response.body()?.let { restaurantResponse ->
                        if (restaurantResponse.success) {
                            _restaurants.value = restaurantResponse.data
                            Log.d("RestaurantViewModel", "Search successful, found ${restaurantResponse.data.size} restaurants")
                        } else {
                            _error.value = restaurantResponse.message
                            Log.d("RestaurantViewModel", "Search successful, found ${restaurantResponse.data.size} restaurants")
                        }
                    }
                } else {
                    _error.value = "Failed to fetch restaurants"
                }
            } catch (e: Exception) {
                Log.e("RestaurantViewModel", "Search error", e)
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
                Log.d("RestaurantViewModel", "Fetching restaurants...")
                val response = restaurantsApi.getRestaurants("Bearer $token")

                if (!response.isSuccessful) {
                    Log.e("RestaurantViewModel", "Fetch failed with code: ${response.code()}")
                    Log.e("RestaurantViewModel", "Error body: ${response.errorBody()?.string()}")
                }

                if (response.isSuccessful) {
                    response.body()?.let { restaurantResponse ->
                        if (restaurantResponse.success) {
                            _restaurants.value = restaurantResponse.data
                            Log.d("RestaurantViewModel", "Fetch successful, found ${restaurantResponse.data.size} restaurants")
                        } else {
                            Log.e("RestaurantViewModel", "Fetch response not successful: ${restaurantResponse.message}")
                            _error.value = restaurantResponse.message
                        }
                    }
                } else {
                    _error.value = "Failed to fetch restaurants"
                }
            } catch (e: Exception) {
                Log.e("RestaurantViewModel", "Fetch error", e)
                _error.value = e.message ?: "Unknown error occurred"
            } finally {
                _isLoading.value = false
            }
        }
    }


    private val _selectedRestaurant = MutableStateFlow<Restaurant?>(null)
    val selectedRestaurant: StateFlow<Restaurant?> = _selectedRestaurant.asStateFlow()


    fun selectRestaurant(restaurantId: Int) {
        viewModelScope.launch {
            _selectedRestaurant.value = _restaurants.value.find { it.id == restaurantId }
            Log.d("RestaurantViewModel", "Selected restaurant: ${_selectedRestaurant.value?.name}")
            Log.d("RestaurantViewModel", "Reviews count: ${_selectedRestaurant.value?.reviews?.size}")
            Log.d("RestaurantViewModel", "Reviews data structure: ${_selectedRestaurant.value?.reviews?.toString()}")
            Log.d("RestaurantViewModel", "First review if exists: ${_selectedRestaurant.value?.reviews?.firstOrNull()}")
            if (_selectedRestaurant.value == null) {
                _error.value = "Restaurant not found"
            }
        }
    }

}
