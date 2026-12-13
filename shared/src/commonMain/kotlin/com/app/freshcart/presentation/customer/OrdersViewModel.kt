package com.app.freshcart.presentation.customer

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.app.freshcart.domain.model.Order
import com.app.freshcart.domain.repository.AuthRepository
import com.app.freshcart.domain.repository.CartRepository
import com.app.freshcart.domain.repository.OrderRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

data class OrdersUiState(
    val orders: List<Order> = emptyList(),
    val isLoading: Boolean = false
)

class OrdersViewModel(
    private val orderRepository: OrderRepository,
    private val authRepository: AuthRepository,
    private val cartRepository: CartRepository
) : ViewModel() {

    val uiState: StateFlow<OrdersUiState> = flow {
        val user = authRepository.getCurrentUser()
        if (user != null) {
            orderRepository.getOrdersForUser(user.id).collect { orders ->
                emit(OrdersUiState(orders = orders, isLoading = false))
            }
        } else {
            emit(OrdersUiState(orders = emptyList(), isLoading = false))
        }
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = OrdersUiState(isLoading = true)
    )

    fun reorder(order: Order) {
        viewModelScope.launch {
            order.items.forEach { item ->
                cartRepository.addToCart(item)
            }
        }
    }
}
