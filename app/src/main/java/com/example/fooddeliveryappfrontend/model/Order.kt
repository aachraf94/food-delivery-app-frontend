package com.example.fooddeliveryappfrontend.model

import android.location.Address
import java.time.LocalDateTime
import java.util.Date

data class Order(
    val id: Int,
    val userId: Int,
    val user: User,
    val restaurantId: Int,
    val restaurant: Restaurant,
    val status: OrderStatus,
    val totalPrice: Double,
    val deliveryAddress: String,
    val orderItems: List<OrderItem>,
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

enum class OrderStatus {
    PLACED,
    BEING_PREPARED,
    PICKED_UP,
    ON_THE_WAY,
    DELIVERED
}

enum class PaymentMethod {
    CREDIT_CARD,
    CASH_ON_DELIVERY,
    ONLINE_PAYMENT
}


enum class PaymentStatus {
    PENDING,
    COMPLETED,
    FAILED,
    REFUNDED
}

data class OrderItem(
    val id: Int,
    val orderId: Int,
    val foodId: Int,
    val quantity: Int,
    val addons: String?,
    val order: Order,
    val food: Food
)