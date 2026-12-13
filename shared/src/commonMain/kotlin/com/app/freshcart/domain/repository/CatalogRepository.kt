package com.app.freshcart.domain.repository

import com.app.freshcart.domain.model.Category
import com.app.freshcart.domain.model.Product
import kotlinx.coroutines.flow.Flow

interface CatalogRepository {
    fun getCategories(): Flow<List<Category>>
    fun getProducts(): Flow<List<Product>>
    fun getProductsByCategory(categoryId: String): Flow<List<Product>>
    fun getFeaturedProducts(): Flow<List<Product>>
    fun searchProducts(query: String): Flow<List<Product>>
    suspend fun seedInitialData()
}
