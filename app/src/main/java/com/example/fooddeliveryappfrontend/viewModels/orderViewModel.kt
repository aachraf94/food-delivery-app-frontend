package com.example.fooddeliveryappfrontend.viewModels

import android.content.Context
import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.fooddeliveryappfrontend.data.api.CreateOrderRequest
import com.example.fooddeliveryappfrontend.data.api.OrderItemRequest
import com.example.fooddeliveryappfrontend.data.api.ServiceProvider
import com.example.fooddeliveryappfrontend.data.local.PreferencesHelper
import com.example.fooddeliveryappfrontend.data.local.PreferencesManager
import com.example.fooddeliveryappfrontend.model.Order
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch




class OrderViewModel : ViewModel() {
    private val orderApiService = ServiceProvider.orderApiService
    private var preferencesHelper: PreferencesHelper? = null

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()

    private val _orders = MutableStateFlow<List<Order>>(emptyList())
    val orders: StateFlow<List<Order>> = _orders.asStateFlow()

    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error.asStateFlow()

    private val _orderCreated = MutableStateFlow<Boolean>(false)
    val orderCreated: StateFlow<Boolean> = _orderCreated.asStateFlow()


    fun init(context: Context) {
        preferencesHelper = PreferencesManager.getInstance(context)
        Log.d("OrderViewModel", "Initialized with PreferencesHelper")
        Log.d("OrderViewModel", "Current token exists: ${preferencesHelper?.getToken() != null}")
        fetchOrders()
    }


    private fun fetchOrders() {
        viewModelScope.launch {
            _isLoading.value = true
            try {
                Log.d("OrderViewModel", "Fetching orders...")
                val token = preferencesHelper?.getToken()
                Log.d("OrderViewModel", "Token: ${token?.take(10)}...")
                if (token == null) {
                    _error.value = "Not authenticated"
                    return@launch
                }

                val response = orderApiService.getOrders("Bearer $token")
                if (response.isSuccessful && response.body() != null) {
                    _orders.value = response.body()!!
                    Log.d("OrderViewModel", "Orders fetched successfully: ${response.body()?.size} orders")
                } else {
                    _error.value = "Failed to fetch orders"
                    val errorBody = response.errorBody()?.string()
                    _error.value = "Failed to fetch orders: ${response.code()} - $errorBody"
                    Log.e("OrderViewModel", "Error fetching orders: ${response.code()} - $errorBody")
                }
            } catch (e: Exception) {
                _error.value = e.message ?: "Unknown error occurred"
            } finally {
                _isLoading.value = false
            }
        }
    }

    fun refreshOrders() {
        fetchOrders()
    }


    fun createOrder(
        cartItems: List<CartItem>,
        deliveryNotes: String?,
        onSuccess: () -> Unit,
        onError: (String) -> Unit
    ) {
        viewModelScope.launch {
            _isLoading.value = true
            _error.value = null

            try {
                val token = preferencesHelper?.getToken()
                if (token == null) {
                    _error.value = "Not authenticated"
                    onError("Not authenticated")
                    return@launch
                }


                val orderRequest = CreateOrderRequest(
                    restaurantId = cartItems.firstOrNull()?.restaurantId
                        ?: throw IllegalStateException("No restaurant ID found"),
                    deliveryAddress = "User's address", // You'll need to get this from user preferences or input
                    deliveryNotes = deliveryNotes,
                    items = cartItems.map { item ->
                        OrderItemRequest(
                            foodId = item.foodId,
                            quantity = item.quantity
                        )
                    }
                )

                val response = orderApiService.createOrder("Bearer $token", orderRequest)

                if (response.isSuccessful && response.body() != null ) {

                    _orderCreated.value = true
                    onSuccess()
                }
            } catch (e: Exception) {
                val errorMsg = e.message ?: "Unknown error occurred"
                _error.value = errorMsg
                onError(errorMsg)
            } finally {
                _isLoading.value = false
            }
        }
    }
}

