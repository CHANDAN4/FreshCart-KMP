package com.app.freshcart.data.local.database

import android.content.Context
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.sqlite.driver.bundled.BundledSQLiteDriver

lateinit var appContext: Context

actual fun getDatabaseBuilder(): RoomDatabase.Builder<FreshCartDatabase> {
    val dbFile = appContext.getDatabasePath(FreshCartDatabase.DATABASE_NAME)
    return Room.databaseBuilder<FreshCartDatabase>(
        context = appContext,
        name = dbFile.absolutePath
    ).setDriver(BundledSQLiteDriver())
}
