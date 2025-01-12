package com.example.fooddeliveryappfrontend.model

// Generated Kotlin Data Classes for the Prisma Schema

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
    val deliveryAddresses: List<Address> = emptyList(),
    val orders: List<Order> = emptyList(),
    val reviews: List<Review> = emptyList(),
    val favorites: List<Food> = emptyList(),
    val isActive: Boolean = true,
    val role: UserRole = UserRole.USER,
    val deliveryPersons: List<DeliveryPerson> = emptyList(),
    val notifications: List<Notification> = emptyList()
)

data class Address(
    val id: Int,
    val street: String,
    val city: String,
    val wilaya: String,
    val userId: Int,
    val user: User
)

//data class Restaurant(
//    val id: Int,
//    val name: String,
//    val photo: String,
//    val address: String,
//    val mapLocation: String?,
//    val contactInfo: String?,
//    val cuisineTypes: Cuisine,
//    val openingHours: String,
//    val deliveryTime: Int,
//    val deliveryFees: Float,
//    val rating: Float = 0.0f,
//    val reviewCount: Int = 0,
//    val menuItems: List<Category> = emptyList(),
//    val reviews: List<Review> = emptyList(),
//    val orders: List<Order> = emptyList()
//)

data class Restaurant(
    val id: Int,
    val name: String,
    val photo: String,
    val address: String,
    val mapLocation: String?,
    val contactInfo: String?,
    val cuisineTypes: Cuisine,
    val openingHours: String,
    val deliveryTime: Int,
    val deliveryFees: Float,
    val rating: Float,
    val reviewCount: Int,
    val menuItems: List<Category> = emptyList(),
    val _count: ReviewCount
)

data class ReviewCount(
    val reviews: Int
)

data class Category(
    val id: Int,
    val name: String,
    val restaurantId: Int,
    val restaurant: Restaurant,
    val foods: List<Food> = emptyList()
)

data class Food(
    val id: Int,
    val name: String,
    val description: String,
    val price: Float,
    val photo: String,
    val categoryId: Int,
    val category: Category,
    val orderItems: List<OrderItem> = emptyList(),
    val users: List<User> = emptyList()
)

data class Order(
    val id: Int,
    val userId: Int,
    val user: User,
    val restaurantId: Int,
    val restaurant: Restaurant,
    val status: OrderStatus,
    val totalPrice: Float,
    val deliveryAddress: String,
    val orderItems: List<OrderItem> = emptyList(),
    val createdAt: LocalDateTime,
    val updatedAt: LocalDateTime,
    val paymentId: Int?,
    val payment: Payment?,
    val deliveryPersonId: Int?,
    val deliveryPerson: DeliveryPerson?,
    val deliveryNotes: String?,
    val estimatedDeliveryTime: LocalDateTime?,
    val actualDeliveryTime: LocalDateTime?
)

data class OrderItem(
    val id: Int,
    val orderId: Int,
    val foodId: Int,
    val quantity: Int,
    val addons: String?,
    val order: Order,
    val food: Food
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

data class Payment(
    val id: Int,
    val orderId: Int,
    val order: Order,
    val amount: Float,
    val status: PaymentStatus,
    val method: PaymentMethod,
    val transactionRef: String?,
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

enum class OrderStatus {
    PLACED,
    BEING_PREPARED,
    PICKED_UP,
    ON_THE_WAY,
    DELIVERED
}

enum class PaymentStatus {
    PENDING,
    COMPLETED,
    FAILED,
    REFUNDED
}

enum class PaymentMethod {
    CREDIT_CARD,
    CASH_ON_DELIVERY,
    ONLINE_PAYMENT
}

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






















