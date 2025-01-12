package com.example.fooddeliveryappfrontend.model

//data class MenuItem()
data class MenuItem(
    val id: String,
    val name: String,
    val price: Float,
    val imageUrl: String? = null,
    val rating: Float,
    val description : String? = null ,
    val isFavorite: Boolean = false
)

