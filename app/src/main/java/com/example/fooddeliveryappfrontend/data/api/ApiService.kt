package com.example.fooddeliveryappfrontend.data.api

import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.POST

data class LoginRequest(val email: String, val password: String)
data class LoginResponse(val user: User, val token: String)

data class User(
    val id: String,
    val email: String,
    val userName: String,
    val phone: String?,
    val role: String,
    val profilePicture: String?,
    val isActive: Boolean
)

interface AuthService {
    @POST("/auth/login")
    suspend fun login(@Body request: LoginRequest): Response<LoginResponse>
}