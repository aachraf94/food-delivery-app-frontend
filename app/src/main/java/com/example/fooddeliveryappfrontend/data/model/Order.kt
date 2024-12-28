package com.example.fooddeliveryappfrontend.data.model

import android.location.Address
import java.util.Date

data class Order(
    val id: String = "",
    val userId: String = "",
    val restaurantId: String = "",
    val items: List<OrderItem> = emptyList(),
    val status: OrderStatus = OrderStatus.PENDING,
    val subtotal: Double = 0.0,
    val deliveryFee: Double = 0.0,
    val tax: Double = 0.0,
    val total: Double = 0.0,
//    val deliveryAddress: Address = Address(),
    val paymentMethod: PaymentMethod = PaymentMethod.CASH,
    val notes: String = "",
    val createdAt: Date = Date(),
    val estimatedDeliveryTime: Date? = null,
    val deliveryPersonId: String? = null
)

enum class OrderStatus {
    PENDING,
    CONFIRMED,
    PREPARING,
    READY_FOR_PICKUP,
    ON_THE_WAY,
    DELIVERED,
    CANCELLED
}

enum class PaymentMethod {
    CASH,
    CREDIT_CARD,
    DEBIT_CARD,
    ONLINE_PAYMENT
}

data class OrderItem(
    val menuItemId: String = "",
    val quantity: Int = 1,
    val customizations: List<String> = emptyList(),
    val notes: String = "",
    val price: Double = 0.0
)