package com.app.freshcart.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "users")
data class UserEntity(
    @PrimaryKey
    val id: String,
    val fullName: String,
    val email: String,
    val phone: String,
    val role: String,
    val profileImageUrl: String? = null,
    val isActive: Boolean = true,
    val createdAt: Long = 0L
)
