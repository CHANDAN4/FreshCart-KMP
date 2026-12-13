package com.app.freshcart.domain.repository

import com.app.freshcart.domain.model.Order
import kotlinx.coroutines.flow.Flow

interface OrderRepository {
    fun getOrdersForUser(userId: String): Flow<List<Order>>
    suspend fun placeOrder(order: Order)
    suspend fun updateOrderStatus(orderId: String, status: String)
}
