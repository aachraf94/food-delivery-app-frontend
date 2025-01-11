package com.example.fooddeliveryappfrontend.model

//data class MenuItem()
data class MenuItem(
    val id: String,
    val name: String,
    val price: Double,
    val imageUrl: String? = null,
    val rating: Double,
    val description : String? = null ,
    val isFavorite: Boolean = false
)

