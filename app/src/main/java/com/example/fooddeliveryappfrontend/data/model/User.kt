package com.example.fooddeliveryappfrontend.data.model

import android.location.Address

data class User(
    val id: String = "",
    val name: String = "",
    val email: String = "",
    val phone: String = "",
    val profilePictureUrl: String = "",
    val addresses: List<Address> = emptyList(),
    val favoriteRestaurants: List<String> = emptyList()
){
    constructor(): this("","","","","", listOf(),listOf())
}

