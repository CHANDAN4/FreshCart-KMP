package com.app.freshcart.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "products")
data class ProductEntity(
    @PrimaryKey
    val id: String,
    val name: String,
    val description: String,
    val price: Double,
    val discountedPrice: Double?,
    val quantity: String,
    val unit: String,
    val stockQuantity: Int,
    val sku: String,
    val imageUrl: String,
    val categoryId: String,
    val storeId: String,
    val isFeatured: Boolean,
    val isActive: Boolean
)
