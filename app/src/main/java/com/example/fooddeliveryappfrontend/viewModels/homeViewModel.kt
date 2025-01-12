package com.example.fooddeliveryappfrontend.viewModels
//
//import androidx.lifecycle.ViewModel
//import androidx.lifecycle.viewModelScope
//import com.example.fooddeliveryappfrontend.data.api.ApiClient
//import com.example.fooddeliveryappfrontend.data.api.ServiceProvider
//import com.example.fooddeliveryappfrontend.model.Restaurant
//import kotlinx.coroutines.flow.MutableStateFlow
//import kotlinx.coroutines.flow.StateFlow
//import kotlinx.coroutines.launch
//
//class HomeViewModel : ViewModel() {
//
//    val restaurantApi = ServiceProvider.restaurantsApi
//    private val _restaurants = MutableStateFlow<List<Restaurant>>(emptyList())
//    val restaurants: StateFlow<List<Restaurant>> = _restaurants
//
//    private val _isLoading = MutableStateFlow(false)
//    val isLoading: StateFlow<Boolean> = _isLoading
//
//    init {
//        fetchRestaurants()
//    }
//
//    private fun fetchRestaurants() {
//        viewModelScope.launch {
//            _isLoading.value = true
//            try {
//                val response = ApiClient.apiService.getRestaurants()
//                _restaurants.value = response
//            } catch (e: Exception) {
//                e.printStackTrace() // Handle error
//            } finally {
//                _isLoading.value = false
//            }
//        }
//    }
//}