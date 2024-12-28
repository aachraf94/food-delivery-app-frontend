package com.example.fooddeliveryappfrontend.data.network

import com.example.fooddeliveryappfrontend.data.model.Order
import com.example.fooddeliveryappfrontend.data.model.Restaurant
import com.example.fooddeliveryappfrontend.data.model.User
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Path
import retrofit2.http.Query

interface ApiService {
    // Auth
    @POST("auth/register")
    suspend fun register(@Body user: User): Response<User>

    @POST("auth/login")
    suspend fun login(@Body credentials: Map<String, String>): Response<User>

    @POST("auth/forgot-password")
    suspend fun forgotPassword(@Body email: Map<String, String>): Response<Unit>

    // Restaurants
    @GET("restaurants")
    suspend fun getAllRestaurants(): Response<List<Restaurant>>

    @GET("restaurants/{id}")
    suspend fun getRestaurantById(@Path("id") id: String): Response<Restaurant>

    @GET("restaurants/search")
    suspend fun searchRestaurants(@Query("query") query: String): Response<List<Restaurant>>

    // Orders
    @POST("orders")
    suspend fun placeOrder(@Body order: Order): Response<Order>

    @GET("orders/{id}")
    suspend fun getOrderById(@Path("id") id: String): Response<Order>

    @GET("orders")
    suspend fun getUserOrders(): Response<List<Order>>
}