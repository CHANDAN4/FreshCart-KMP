package com.app.freshcart.data.local.database

import androidx.room.Database
import androidx.room.RoomDatabase
import com.app.freshcart.data.local.dao.SessionDao
import com.app.freshcart.data.local.dao.UserDao
import com.app.freshcart.data.local.entity.SessionEntity
import com.app.freshcart.data.local.entity.UserEntity

@Database(
    entities = [
        UserEntity::class,
        SessionEntity::class
    ],
    version = 1,
    exportSchema = true
)
abstract class FreshCartDatabase : RoomDatabase() {
    abstract fun userDao(): UserDao
    abstract fun sessionDao(): SessionDao

    companion object {
        const val DATABASE_NAME = "freshcart.db"
    }
}
