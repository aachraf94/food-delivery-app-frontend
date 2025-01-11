package com.example.fooddeliveryappfrontend.model

// Generated Kotlin Data Classes for the Prisma Schema

import java.time.LocalDateTime



enum class UserRole {
    USER,
    ADMIN
}

data class DeliveryPerson(
    val id: Int,
    val userId: Int,
    val user: User,
    val orders: List<Order>,
    val available: Boolean = true,
    val latitude: Double?,
    val longitude: Double?
)

data class Address(
    val id: Int,
    val street: String,
    val city: String,
    val wilaya: String,
    val userId: Int,
    val user: User
)

data class Notification(
    val id: Int,
    val userId: Int,
    val user: User,
    val title: String,
    val message: String,
    val type: NotificationType,
    val read: Boolean = false,
    val createdAt: LocalDateTime
)

enum class NotificationType {
    ORDER_STATUS,
    DELIVERY_UPDATE,
    SYSTEM,
    PROMOTION
}


data class Category(
    val id: Int,
    val name: String,
    val restaurantId: Int,
    val restaurant: Restaurant,
    val foods: List<Food>
)

data class Food(
    val id: Int,
    val name: String,
    val description: String,
    val price: Double,
    val photo: String,
    val categoryId: Int,
    val category: Category,
    val orderItems: List<OrderItem>,
    val users: List<User>
)







data class Review(
    val id: Int,
    val rating: Int,
    val comment: String?,
    val restaurantId: Int,
    val userId: Int,
    val restaurant: Restaurant,
    val user: User,
    val createdAt: LocalDateTime,
    val updatedAt: LocalDateTime
)

enum class Cuisine {
    INDIAN,
    ASIAN,
    BURGERS,
    DESSERTS,
    SANDWICHES,
    SUSHI,
    TACOS,
    SALADS,
    PIZZA,
    CREPES,
    TUNISIAN,
    SYRIAN,
    DONUTS,
    ITALIAN,
    PASTRY,
    FRIED_CHICKEN,
    SHAWARMA,
    MEXICAN,
    ALGERIAN,
    GRILL,
    HOT_DOG,
    SEAFOOD,
    TEA,
    ICE_CREAM
}

data class Payment(
    val id: Int,
    val orderId: Int,
    val order: Order,
    val amount: Double,
    val status: PaymentStatus,
    val method: PaymentMethod,
    val transactionRef: String?,
    val createdAt: LocalDateTime,
    val updatedAt: LocalDateTime
)









