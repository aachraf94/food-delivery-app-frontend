package com.example.fooddeliveryappfrontend.data.api

object ServiceProvider {
    val authService: AuthService by lazy {
        ApiClient.retrofit.create(AuthService::class.java)
    }



    // Future services can be added here
}