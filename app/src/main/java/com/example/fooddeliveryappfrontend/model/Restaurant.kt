package com.example.fooddeliveryappfrontend.model

import android.view.MenuItem

// Data classes for UI state
data class Restaurant(
    val id: String,
    val name: String,
    val cuisineType: String,
    val menuItems: List<com.example.fooddeliveryappfrontend.model.MenuItem>,
    val deliveryFee: Double,
    val deliveryTime: String,
    val openingHours: String,
    val closingHours: String,
    val rating: Double,
    val imageUrl: String,
    val viewAllRoute: String,
    val adress: String
)


