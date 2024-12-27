package com.example.fooddeliveryappfrontend.data.repository

import com.example.fooddeliveryappfrontend.data.model.User
import kotlinx.coroutines.flow.Flow


interface UserRepository {
    suspend fun registerUser(email: String, password: String, user: User): Result<User>
    suspend fun loginWithEmail(email: String, password: String): Result<User>
    suspend fun loginWithGoogle(idToken: String): Result<User>
    suspend fun resetPassword(email: String): Result<Unit>
    suspend fun updateUser(user: User): Result<User>
    suspend fun getCurrentUser(): Flow<User?>
    suspend fun logout(): Result<Unit>
}