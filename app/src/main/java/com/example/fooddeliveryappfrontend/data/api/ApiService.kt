//package com.example.fooddeliveryappfrontend.data.api
//
//// ApiService.kt
//
//import retrofit2.http.*
//import retrofit2.Response
//
//// Data classes for requests and responses
//data class RegisterRequest(
//    val email: String,
//    val username: String,
//    val password: String,
//    val phoneNumber: String,
//    val address: String
//)
//
//data class LoginRequest(
//    val email: String,
//    val password: String
//)
//
//data class AuthResponse(
//    val token: String,
//    val user: User
//)
//
//data class User(
//    val id: String,
//    val email: String,
//    val username: String,
//    val phoneNumber: String,
//    val address: String
//)
//
//data class Restaurant(
//    val id: String,
//    val name: String,
//    val description: String,
//    val imageUrl: String,
//    val rating: Float,
//    val deliveryTime: String,
//    val minimumOrder: Double,
//    val deliveryFee: Double,
//    val categories: List<String>
//)
//
//data class MenuItem(
//    val id: String,
//    val name: String,
//    val description: String,
//    val price: Double,
//    val imageUrl: String,
//    val categoryId: String
//)
//
//data class Order(
//    val id: String,
//    val items: List<OrderItem>,
//    val totalAmount: Double,
//    val status: String,
//    val deliveryAddress: String,
//    val restaurantId: String
//)
//
//data class OrderItem(
//    val menuItemId: String,
//    val quantity: Int,
//    val notes: String?
//)
//
//interface ApiService {
//    @POST("auth/register")
//    suspend fun register(@Body request: RegisterRequest): Response<AuthResponse>
//
//    @POST("auth/login")
//    suspend fun login(@Body request: LoginRequest): Response<AuthResponse>
//
//    @GET("restaurants")
//    suspend fun getRestaurants(): Response<List<Restaurant>>
//
//    @GET("restaurants/{id}")
//    suspend fun getRestaurantDetails(@Path("id") id: String): Response<Restaurant>
//
//    @GET("restaurants/{id}/menu")
//    suspend fun getRestaurantMenu(@Path("id") id: String): Response<List<MenuItem>>
//
//    @POST("orders")
//    suspend fun createOrder(@Body order: Order): Response<Order>
//
//    @GET("orders")
//    suspend fun getOrders(): Response<List<Order>>
//}
