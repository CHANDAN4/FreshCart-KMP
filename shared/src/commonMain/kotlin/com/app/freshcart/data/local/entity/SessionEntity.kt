package com.app.freshcart.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "sessions")
data class SessionEntity(
    @PrimaryKey(autoGenerate = false)
    val id: Int = 1,
    val userId: String,
    val token: String,
    val role: String,
    val expiresAt: Long
)
