package com.app.freshcart.domain.model

import kotlinx.serialization.Serializable

@Serializable
data class Product(
    val id: String,
    val name: String,
    val description: String,
    val price: Double,
    val discountedPrice: Double?,
    val quantity: String, // e.g. "1 kg", "500 g", "1 pc"
    val unit: String,
    val stockQuantity: Int,
    val sku: String,
    val imageUrl: String,
    val categoryId: String,
    val storeId: String,
    val isFeatured: Boolean = false,
    val isActive: Boolean = true
) {
    val effectivePrice: Double
        get() = discountedPrice ?: price
}
