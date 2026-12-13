package com.app.freshcart.presentation.customer

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.app.freshcart.domain.model.CartItem
import com.app.freshcart.domain.model.Order
import com.app.freshcart.domain.model.OrderStatus
import com.app.freshcart.domain.repository.AuthRepository
import com.app.freshcart.domain.repository.CartRepository
import com.app.freshcart.domain.repository.OrderRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import kotlinx.datetime.Clock

data class CartUiState(
    val items: List<CartItem> = emptyList(),
    val subtotal: Double = 0.0,
    val deliveryFee: Double = 2.99,
    val total: Double = 0.0,
    val isCheckingOut: Boolean = false,
    val orderPlacedSuccess: Boolean = false,
    val errorMessage: String? = null
)

class CartViewModel(
    private val cartRepository: CartRepository,
    private val orderRepository: OrderRepository,
    private val authRepository: AuthRepository
) : ViewModel() {

    val uiState: StateFlow<CartUiState> = combine(
        cartRepository.getCartItems(),
        authRepository.getAuthState()
    ) { items, authState ->
        val subtotal = items.sumOf { it.subtotal }
        val deliveryFee = if (items.isEmpty()) 0.0 else 2.99
        val total = subtotal + deliveryFee
        CartUiState(
            items = items,
            subtotal = subtotal,
            deliveryFee = deliveryFee,
            total = total
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = CartUiState()
    )

    fun updateQuantity(itemId: String, quantity: Int) {
        viewModelScope.launch {
            cartRepository.updateQuantity(itemId, quantity)
        }
    }

    fun removeItem(itemId: String) {
        viewModelScope.launch {
            cartRepository.removeItem(itemId)
        }
    }

    fun placeOrder(address: String, customerPhone: String) {
        viewModelScope.launch {
            val items = uiState.value.items
            if (items.isEmpty()) return@launch
            val user = authRepository.getCurrentUser() ?: return@launch

            val order = Order(
                id = "ord_${Clock.System.now().toEpochMilliseconds()}",
                userId = user.id,
                customerName = user.fullName,
                customerPhone = customerPhone.ifBlank { user.phone },
                storeId = "store_1",
                storeName = "FreshCart Main Store",
                items = items,
                subtotal = uiState.value.subtotal,
                deliveryFee = uiState.value.deliveryFee,
                totalAmount = uiState.value.total,
                paymentMethod = "COD",
                paymentStatus = "Pending COD",
                orderStatus = OrderStatus.PENDING,
                deliveryAddress = address,
                createdAtEpochMs = Clock.System.now().toEpochMilliseconds()
            )

            orderRepository.placeOrder(order)
            cartRepository.clearCart()
        }
    }
}
