package com.app.freshcart.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "orders")
data class OrderEntity(
    @PrimaryKey
    val id: String,
    val userId: String,
    val customerName: String,
    val customerPhone: String,
    val storeId: String,
    val storeName: String,
    val itemsJson: String, // serialized list of CartItem
    val subtotal: Double,
    val deliveryFee: Double,
    val totalAmount: Double,
    val paymentMethod: String,
    val paymentStatus: String,
    val orderStatus: String,
    val deliveryAddress: String,
    val createdAtEpochMs: Long
)
