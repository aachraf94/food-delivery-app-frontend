package com.example.fooddeliveryappfrontend.model

import android.view.MenuItem


data class Restaurant(
    val id: Int,
    val name: String,
    val photo: String,
    val address: String,
    val mapLocation: String?,
    val contactInfo: String?,
    val cuisineTypes: List<Cuisine>,
    val openingHours: String,
    val deliveryTime: Int,
    val deliveryFees: Double,
    val rating: Double = 0.0,
    val reviewCount: Int = 0,
    val menuItems: List<Category>,
    val reviews: List<Review>,
    val orders: List<Order>
)


