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
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch




// Create an OrderViewModel to handle order creation
class OrderViewModel : ViewModel() {
    private val orderApiService = ServiceProvider.orderApiService
    private var preferencesHelper: PreferencesHelper? = null

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()

    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error.asStateFlow()

    private val _orderCreated = MutableStateFlow<Boolean>(false)
    val orderCreated: StateFlow<Boolean> = _orderCreated.asStateFlow()


    fun init(context: Context) {
        preferencesHelper = PreferencesManager.getInstance(context)
        Log.d("OrderViewModel", "Initialized with PreferencesHelper")
        Log.d("OrderViewModel", "Current token exists: ${preferencesHelper?.getToken() != null}")
    }

//    fun init(context: Context) {
//        if (preferencesHelper == null) {
//            preferencesHelper = PreferencesHelper(context)
//        }
//    }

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

                // Create order request from cart items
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
//                    response.body()?.success == true
                    _orderCreated.value = true
                    onSuccess()
                } else {
//                    val errorMsg = response.body()?.message ?: "Failed to create order"
//                    _error.value = errorMsg
//                    onError(errorMsg)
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

//class OrderViewModel : ViewModel() {
//    private val orderApi = ServiceProvider.orderApiService
//    private var preferencesHelper: PreferencesHelper? = null
//
//    private val _isLoading = MutableStateFlow(false)
//    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()
//
//    private val _error = MutableStateFlow<String?>(null)
//    val error: StateFlow<String?> = _error.asStateFlow()
//
//    fun init(context: Context) {
//        if (preferencesHelper == null) {
//            preferencesHelper = PreferencesHelper(context)
//        }
//    }
//
//    fun createOrder(
//        cartItems: List<CartItem>,
//        deliveryNotes: String,
//        onSuccess: () -> Unit,
//        onError: (String) -> Unit
//    ) {
//        viewModelScope.launch {
//            _isLoading.value = true
//            _error.value = null
//
//            try {
//                val token = preferencesHelper?.getToken()
//                if (token == null) {
//                    _error.value = "Not authenticated"
//                    onError("Not authenticated")
//                    return@launch
//                }
//
//                // Create order items from cart items
//                val orderItems = cartItems.map { cartItem ->
//                    OrderItemRequest(
//                        foodId = cartItem.foodId,
//                        quantity = cartItem.quantity
//                    )
//                }
//
//                // Create the order request
//                val orderRequest = CreateOrderRequest(
//                    restaurantId = cartItems.firstOrNull()?.restaurantId ?: 0,
//                    deliveryNotes = deliveryNotes,
//                    items = orderItems,
//                    deliveryAddress = ""
//                )
//
//                val response = orderApi.createOrder(
//                    "Bearer $token",
//                    orderRequest
//                )
//
//                if (response.isSuccessful && response.body() != null) {
//                    onSuccess()
//                } else {
//                    val errorMessage = "Failed to create order: ${response.message()}"
//                    _error.value = errorMessage
//                    onError(errorMessage)
//                }
//            } catch (e: Exception) {
//                val errorMessage = e.message ?: "Unknown error occurred"
//                _error.value = errorMessage
//                onError(errorMessage)
//            } finally {
//                _isLoading.value = false
//            }
//        }
//    }
//}
