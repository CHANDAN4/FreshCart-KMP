package com.app.freshcart.data.repository

import com.app.freshcart.data.local.database.FreshCartDatabase
import com.app.freshcart.data.local.entity.CartItemEntity
import com.app.freshcart.domain.model.CartItem
import com.app.freshcart.domain.repository.CartRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class CartRepositoryImpl(
    private val database: FreshCartDatabase
) : CartRepository {

    private val cartDao = database.cartDao()

    override fun getCartItems(): Flow<List<CartItem>> {
        return cartDao.getCartItems().map { list ->
            list.map {
                CartItem(
                    id = it.id,
                    productId = it.productId,
                    productName = it.productName,
                    productImageUrl = it.productImageUrl,
                    unitPrice = it.unitPrice,
                    quantity = it.quantity,
                    unit = it.unit,
                    selectedVariation = it.selectedVariation
                )
            }
        }
    }

    override suspend fun addToCart(item: CartItem) {
        val entity = CartItemEntity(
            id = item.id,
            productId = item.productId,
            productName = item.productName,
            productImageUrl = item.productImageUrl,
            unitPrice = item.unitPrice,
            quantity = item.quantity,
            unit = item.unit,
            selectedVariation = item.selectedVariation
        )
        cartDao.insertCartItem(entity)
    }

    override suspend fun updateQuantity(itemId: String, quantity: Int) {
        if (quantity <= 0) {
            cartDao.removeCartItem(itemId)
        } else {
            cartDao.updateQuantity(itemId, quantity)
        }
    }

    override suspend fun removeItem(itemId: String) {
        cartDao.removeCartItem(itemId)
    }

    override suspend fun clearCart() {
        cartDao.clearCart()
    }
}
