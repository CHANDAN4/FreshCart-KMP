package com.app.freshcart.domain.model

import kotlinx.serialization.Serializable

@Serializable
data class Order(
    val id: String,
    val userId: String,
    val customerName: String,
    val customerPhone: String,
    val storeId: String,
    val storeName: String,
    val items: List<CartItem>,
    val subtotal: Double,
    val deliveryFee: Double,
    val totalAmount: Double,
    val paymentMethod: String = "COD",
    val paymentStatus: String = "Pending",
    val orderStatus: OrderStatus = OrderStatus.PENDING,
    val deliveryAddress: String,
    val createdAtEpochMs: Long
)

enum class OrderStatus {
    PENDING,
    ACCEPTED,
    REJECTED,
    ONGOING,
    COMPLETED,
    CANCELLED
}
