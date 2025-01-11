package com.example.fooddeliveryappfrontend.model

import android.location.Address
import java.time.LocalDateTime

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

