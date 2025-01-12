package com.example.fooddeliveryappfrontend.viewModels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.fooddeliveryappfrontend.model.Food
import com.example.fooddeliveryappfrontend.model.Restaurant
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

data class CartItem(
    val name: String,
    val description: String,
    val price: Float,
    var quantity: Int,
    // Add these to track which restaurant/food this item belongs to
    val restaurantId: Int,
    val foodId: Int,
    val restaurantName: String
)

class CartViewModel : ViewModel() {
    private val _cartItems = MutableStateFlow<List<CartItem>>(emptyList())
    val cartItems: StateFlow<List<CartItem>> = _cartItems.asStateFlow()

    private val _subtotal = MutableStateFlow(0f)
    val subtotal: StateFlow<Float> = _subtotal.asStateFlow()

    private val _deliveryFee = MutableStateFlow(0f)
    val deliveryFee: StateFlow<Float> = _deliveryFee.asStateFlow()

    private val _total = MutableStateFlow(0f)
    val total: StateFlow<Float> = _total.asStateFlow()

    fun addToCart(restaurant: Restaurant, food: Food) {
        val currentItems = _cartItems.value.toMutableList()

        // Check if trying to add item from different restaurant
        if (currentItems.isNotEmpty() && currentItems[0].restaurantId != restaurant.id) {
            // Handle error - can't add items from different restaurants
            return
        }

        val existingItem = currentItems.find { it.foodId == food.id }
        if (existingItem != null) {
            // Update quantity if item exists
            existingItem.quantity++
        } else {
            // Add new item
            currentItems.add(
                CartItem(
                    name = food.name,
                    description = food.description,
                    price = food.price,
                    quantity = 1,
                    restaurantId = restaurant.id,
                    foodId = food.id,
                    restaurantName = restaurant.name
                )
            )
        }

        _cartItems.value = currentItems
        updateTotals(restaurant.deliveryFees)
    }

    fun removeFromCart(foodId: Int) {
        val currentItems = _cartItems.value.toMutableList()
        currentItems.removeAll { it.foodId == foodId }
        _cartItems.value = currentItems
        updateTotals(if (currentItems.isEmpty()) 0f else _deliveryFee.value)
    }

    fun updateQuantity(foodId: Int, increase: Boolean) {
        val currentItems = _cartItems.value.toMutableList()
        val item = currentItems.find { it.foodId == foodId } ?: return

        if (increase) {
            item.quantity++
        } else if (item.quantity > 1) {
            item.quantity--
        }

        _cartItems.value = currentItems
        updateTotals(_deliveryFee.value)
    }

    private fun updateTotals(deliveryFee: Float) {
        _subtotal.value = _cartItems.value.sumOf { (it.price * it.quantity).toDouble() }.toFloat()
        _deliveryFee.value = deliveryFee
        _total.value = _subtotal.value + _deliveryFee.value
    }

    fun clearCart() {
        _cartItems.value = emptyList()
        updateTotals(0f)
    }
}