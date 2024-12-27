package com.example.fooddeliveryappfrontend.data.model

data class Adress(
    val id: String = "",
    val label: String = "", // Home, Work, etc.
    val street: String = "",
    val city: String = "",
    val state: String = "",
    val postalCode: String = "",
    val latitude: Double = 0.0,
    val longitude: Double = 0.0,
    val isDefault: Boolean = false
)
