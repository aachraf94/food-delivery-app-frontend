package com.example.fooddeliveryappfrontend.data.api

import android.location.Address
import com.example.fooddeliveryappfrontend.model.DeliveryPerson
import com.example.fooddeliveryappfrontend.model.Food
import com.example.fooddeliveryappfrontend.model.Notification
import com.example.fooddeliveryappfrontend.model.Order
import com.example.fooddeliveryappfrontend.model.Review
import com.example.fooddeliveryappfrontend.model.User
import com.example.fooddeliveryappfrontend.model.UserRole
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.Headers
import retrofit2.http.POST
import java.time.LocalDateTime

data class LoginRequest(val email: String, val password: String)

// Add LoginData class if not already defined
data class LoginData(
    val token: String,
    val user: User
)
data class LoginResponse(
    val success: Boolean,
    val message: String,
    val data: LoginData?
)

data class User(
    val id: Int,
    val userName: String,
    val email: String,
    val phone: String?,
    val password: String,
    val profilePicture: String?,
    val createdAt: LocalDateTime,
    val updatedAt: LocalDateTime,
    val deliveryAddresses: List<Address>,
    val orders: List<Order>,
    val reviews: List<Review>,
    val favorites: List<Food>,
    val isActive: Boolean = true,
    val role: UserRole = UserRole.USER,
    val deliveryPerson: List<DeliveryPerson>,
    val notifications: List<Notification>
)

interface AuthService {
    @POST("users/login")
    @Headers("Content-Type: application/json")
    suspend fun login(@Body request: LoginRequest): Response<LoginResponse>
}