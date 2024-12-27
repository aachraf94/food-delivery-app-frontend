package com.example.fooddeliveryappfrontend.data.repository

import com.example.fooddeliveryappfrontend.data.model.User
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOf

class StaticUserRepository : UserRepository {
    override suspend fun registerUser(email: String, password: String, user: User): Result<User> {
        // Simulate a success response
        return Result.success(User(name = "John Doe", email = email))
    }

    // Other methods can be similarly mocked
    override suspend fun loginWithEmail(email: String, password: String): Result<User> {
        return Result.success(User(name = "John Doe", email = email))
    }

    // Implement other methods similarly for your test case.
    override suspend fun loginWithGoogle(idToken: String): Result<User> = Result.success(User(name = "Google User", email = "google@example.com"))
    override suspend fun resetPassword(email: String): Result<Unit> = Result.success(Unit)
    override suspend fun updateUser(user: User): Result<User> = Result.success(user)
    override suspend fun getCurrentUser(): Flow<User?> = flowOf(User(name = "John Doe", email = "john@example.com"))
    override suspend fun logout(): Result<Unit> = Result.success(Unit)
}

