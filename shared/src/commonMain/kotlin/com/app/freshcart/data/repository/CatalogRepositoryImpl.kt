package com.app.freshcart.data.repository

import com.app.freshcart.data.local.database.FreshCartDatabase
import com.app.freshcart.data.local.entity.CategoryEntity
import com.app.freshcart.data.local.entity.ProductEntity
import com.app.freshcart.domain.model.Category
import com.app.freshcart.domain.model.Product
import com.app.freshcart.domain.repository.CatalogRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class CatalogRepositoryImpl(
    private val database: FreshCartDatabase
) : CatalogRepository {

    private val categoryDao = database.categoryDao()
    private val productDao = database.productDao()

    override fun getCategories(): Flow<List<Category>> {
        return categoryDao.getAllCategories().map { list ->
            list.map {
                Category(
                    id = it.id,
                    title = it.title,
                    description = it.description,
                    imageUrl = it.imageUrl,
                    displayOrder = it.displayOrder,
                    isActive = it.isActive
                )
            }
        }
    }

    override fun getProducts(): Flow<List<Product>> {
        return productDao.getAllProducts().map { list ->
            list.map { it.toDomain() }
        }
    }

    override fun getProductsByCategory(categoryId: String): Flow<List<Product>> {
        return productDao.getProductsByCategory(categoryId).map { list ->
            list.map { it.toDomain() }
        }
    }

    override fun getFeaturedProducts(): Flow<List<Product>> {
        return productDao.getFeaturedProducts().map { list ->
            list.map { it.toDomain() }
        }
    }

    override fun searchProducts(query: String): Flow<List<Product>> {
        return productDao.searchProducts(query).map { list ->
            list.map { it.toDomain() }
        }
    }

    override suspend fun seedInitialData() {
        val initialCategories = listOf(
            CategoryEntity("c1", "Fruits & Vegetables", "Fresh farm fruits and vegetables", "https://images.unsplash.com/photo-1610348725531-843dff563e2c", 1, true),
            CategoryEntity("c2", "Dairy Products", "Milk, cheese, butter and yogurt", "https://images.unsplash.com/photo-1628088062854-d1870b4553da", 2, true),
            CategoryEntity("c3", "Bakery", "Breads, cakes and pastries", "https://images.unsplash.com/photo-1509440159596-0249088772ff", 3, true),
            CategoryEntity("c4", "Beverages", "Juices, teas, coffees and soft drinks", "https://images.unsplash.com/photo-1544145945-f90425340c7e", 4, true),
            CategoryEntity("c5", "Snacks", "Chips, cookies, nuts and chocolates", "https://images.unsplash.com/photo-1621939514649-280e2ee25f60", 5, true),
            CategoryEntity("c6", "Grocery Essentials", "Rice, flour, oil, spices and pulses", "https://images.unsplash.com/photo-1584727638096-042c45049ebe", 6, true)
        )
        categoryDao.insertCategories(initialCategories)

        val initialProducts = listOf(
            ProductEntity("p1", "Organic Fresh Bananas", "Sweet and ripe organic bananas, rich in potassium.", 2.99, 2.49, "1 kg", "kg", 50, "SKU-BAN-01", "https://images.unsplash.com/photo-1571771894821-ce9b6c11b08e", "c1", "store_1", true, true),
            ProductEntity("p2", "Fresh Red Apples", "Crisp and juicy red apples from local orchards.", 3.99, 3.49, "1 kg", "kg", 40, "SKU-APP-02", "https://images.unsplash.com/photo-1560806887-1e4cd0b6cbd6", "c1", "store_1", true, true),
            ProductEntity("p3", "Whole Milk (1L)", "Pure farm-fresh pasteurized whole cow milk.", 1.99, null, "1 L", "L", 60, "SKU-MLK-03", "https://images.unsplash.com/photo-1550583724-b2692b85b150", "c2", "store_1", true, true),
            ProductEntity("p4", "Artisan Sourdough Bread", "Freshly baked crusty artisan sourdough bread.", 4.50, 3.99, "1 loaf", "pcs", 25, "SKU-BRD-04", "https://images.unsplash.com/photo-1589367920969-ab8e050bbc04", "c3", "store_1", false, true),
            ProductEntity("p5", "Fresh Orange Juice", "100% pure squeezed orange juice with pulp.", 3.25, 2.99, "1 L", "L", 30, "SKU-JCE-05", "https://images.unsplash.com/photo-1613478223719-2ab802602423", "c4", "store_1", true, true),
            ProductEntity("p6", "Premium Mixed Nuts", "Healthy roasted almonds, cashews, and walnuts.", 6.99, 5.99, "500 g", "pkt", 35, "SKU-NUT-06", "https://images.unsplash.com/photo-1536256263959-770b48d82b0a", "c5", "store_1", false, true),
            ProductEntity("p7", "Basmati Rice (5kg)", "Aromatic long-grain premium basmati rice.", 12.99, 10.99, "5 kg", "bag", 20, "SKU-RCE-07", "https://images.unsplash.com/photo-1586201375761-83865001e31c", "c6", "store_1", true, true)
        )
        productDao.insertProducts(initialProducts)
    }

    private fun ProductEntity.toDomain() = Product(
        id = id,
        name = name,
        description = description,
        price = price,
        discountedPrice = discountedPrice,
        quantity = quantity,
        unit = unit,
        stockQuantity = stockQuantity,
        sku = sku,
        imageUrl = imageUrl,
        categoryId = categoryId,
        storeId = storeId,
        isFeatured = isFeatured,
        isActive = isActive
    )
}
