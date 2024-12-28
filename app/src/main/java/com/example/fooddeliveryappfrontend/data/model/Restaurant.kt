package com.example.fooddeliveryappfrontend.data.model

import android.view.MenuItem

data class Restaurant(
    val id: String = "",
    val name: String = "",
    val logoUrl: String = "",
    val coverImageUrl: String = "",
    val cuisineType: String = "",
//    val address: Address = Address(),
    val rating: Float = 0f,
    val numberOfReviews: Int = 0,
    val phone: String = "",
    val email: String = "",
    val socialLinks: Map<String, String> = emptyMap(),
    val menu: List<MenuItem> = emptyList(),
    val isOpen: Boolean = false,
    val deliveryFee: Double = 0.0,
    val minimumOrder: Double = 0.0
)
