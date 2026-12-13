package com.app.freshcart.presentation.customer

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.app.freshcart.domain.model.CartItem
import com.app.freshcart.domain.model.Category
import com.app.freshcart.domain.model.Product
import com.app.freshcart.domain.repository.AuthRepository
import com.app.freshcart.domain.repository.CartRepository
import com.app.freshcart.domain.repository.CatalogRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

data class CustomerHomeUiState(
    val categories: List<Category> = emptyList(),
    val products: List<Product> = emptyList(),
    val featuredProducts: List<Product> = emptyList(),
    val cartItemsCount: Int = 0,
    val customerName: String = "Customer",
    val selectedCategory: Category? = null,
    val searchQuery: String = "",
    val isLoading: Boolean = false
)

class CustomerHomeViewModel(
    private val catalogRepository: CatalogRepository,
    private val cartRepository: CartRepository,
    private val authRepository: AuthRepository
) : ViewModel() {

    init {
        viewModelScope.launch {
            try {
                catalogRepository.seedInitialData()
            } catch (e: Exception) {
                // Ignore if already seeded
            }
        }
    }

    val uiState: StateFlow<CustomerHomeUiState> = combine(
        catalogRepository.getCategories(),
        catalogRepository.getProducts(),
        catalogRepository.getFeaturedProducts(),
        cartRepository.getCartItems()
    ) { categories, products, featured, cartItems ->
        CustomerHomeUiState(
            categories = categories,
            products = products,
            featuredProducts = featured,
            cartItemsCount = cartItems.sumOf { it.quantity },
            customerName = "Valued Customer"
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = CustomerHomeUiState(isLoading = true)
    )

    fun addToCart(product: Product, quantity: Int = 1) {
        viewModelScope.launch {
            val cartItem = CartItem(
                id = "cart_${product.id}",
                productId = product.id,
                productName = product.name,
                productImageUrl = product.imageUrl,
                unitPrice = product.effectivePrice,
                quantity = quantity,
                unit = product.quantity
            )
            cartRepository.addToCart(cartItem)
        }
    }
}
