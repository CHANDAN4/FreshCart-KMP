package com.app.freshcart.domain.model

import kotlinx.serialization.Serializable

@Serializable
data class CartItem(
    val id: String,
    val productId: String,
    val productName: String,
    val productImageUrl: String,
    val unitPrice: Double,
    val quantity: Int,
    val unit: String,
    val selectedVariation: String? = null
) {
    val subtotal: Double
        get() = unitPrice * quantity
}
