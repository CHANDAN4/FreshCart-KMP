package com.app.freshcart.data.repository

import com.app.freshcart.data.local.database.FreshCartDatabase
import com.app.freshcart.data.local.entity.OrderEntity
import com.app.freshcart.domain.model.CartItem
import com.app.freshcart.domain.model.Order
import com.app.freshcart.domain.model.OrderStatus
import com.app.freshcart.domain.repository.OrderRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json

class OrderRepositoryImpl(
    private val database: FreshCartDatabase
) : OrderRepository {

    private val orderDao = database.orderDao()

    override fun getOrdersForUser(userId: String): Flow<List<Order>> {
        return orderDao.getOrdersForUser(userId).map { list ->
            list.map { entity ->
                val items = try {
                    Json.decodeFromString<List<CartItem>>(entity.itemsJson)
                } catch (e: Exception) {
                    emptyList()
                }
                Order(
                    id = entity.id,
                    userId = entity.userId,
                    customerName = entity.customerName,
                    customerPhone = entity.customerPhone,
                    storeId = entity.storeId,
                    storeName = entity.storeName,
                    items = items,
                    subtotal = entity.subtotal,
                    deliveryFee = entity.deliveryFee,
                    totalAmount = entity.totalAmount,
                    paymentMethod = entity.paymentMethod,
                    paymentStatus = entity.paymentStatus,
                    orderStatus = try { OrderStatus.valueOf(entity.orderStatus) } catch (e: Exception) { OrderStatus.PENDING },
                    deliveryAddress = entity.deliveryAddress,
                    createdAtEpochMs = entity.createdAtEpochMs
                )
            }
        }
    }

    override suspend fun placeOrder(order: Order) {
        val itemsJson = Json.encodeToString(order.items)
        val entity = OrderEntity(
            id = order.id,
            userId = order.userId,
            customerName = order.customerName,
            customerPhone = order.customerPhone,
            storeId = order.storeId,
            storeName = order.storeName,
            itemsJson = itemsJson,
            subtotal = order.subtotal,
            deliveryFee = order.deliveryFee,
            totalAmount = order.totalAmount,
            paymentMethod = order.paymentMethod,
            paymentStatus = order.paymentStatus,
            orderStatus = order.orderStatus.name,
            deliveryAddress = order.deliveryAddress,
            createdAtEpochMs = order.createdAtEpochMs
        )
        orderDao.insertOrder(entity)
    }

    override suspend fun updateOrderStatus(orderId: String, status: String) {
        orderDao.updateOrderStatus(orderId, status)
    }
}
