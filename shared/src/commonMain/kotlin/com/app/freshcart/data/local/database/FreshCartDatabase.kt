package com.app.freshcart.data.local.database

import androidx.room.Database
import androidx.room.RoomDatabase
import com.app.freshcart.data.local.dao.AddressDao
import com.app.freshcart.data.local.dao.CartDao
import com.app.freshcart.data.local.dao.CategoryDao
import com.app.freshcart.data.local.dao.OrderDao
import com.app.freshcart.data.local.dao.ProductDao
import com.app.freshcart.data.local.dao.SessionDao
import com.app.freshcart.data.local.dao.UserDao
import com.app.freshcart.data.local.entity.AddressEntity
import com.app.freshcart.data.local.entity.CartItemEntity
import com.app.freshcart.data.local.entity.CategoryEntity
import com.app.freshcart.data.local.entity.OrderEntity
import com.app.freshcart.data.local.entity.ProductEntity
import com.app.freshcart.data.local.entity.SessionEntity
import com.app.freshcart.data.local.entity.UserEntity

@Database(
    entities = [
        UserEntity::class,
        SessionEntity::class,
        CategoryEntity::class,
        ProductEntity::class,
        CartItemEntity::class,
        OrderEntity::class,
        AddressEntity::class
    ],
    version = 2,
    exportSchema = true
)
abstract class FreshCartDatabase : RoomDatabase() {
    abstract fun userDao(): UserDao
    abstract fun sessionDao(): SessionDao
    abstract fun categoryDao(): CategoryDao
    abstract fun productDao(): ProductDao
    abstract fun cartDao(): CartDao
    abstract fun orderDao(): OrderDao
    abstract fun addressDao(): AddressDao

    companion object {
        const val DATABASE_NAME = "freshcart.db"
    }
}
