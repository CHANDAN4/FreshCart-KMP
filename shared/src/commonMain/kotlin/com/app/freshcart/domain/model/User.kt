package com.app.freshcart.domain.model

import kotlinx.serialization.Serializable

@Serializable
enum class UserRole {
    ADMIN, CUSTOMER
}

@Serializable
data class User(
    val id: String = "",
    val fullName: String = "",
    val email: String = "",
    val phone: String = "",
    val role: UserRole = UserRole.CUSTOMER,
    val profileImageUrl: String? = null,
    val isActive: Boolean = true,
    val createdAt: Long = 0L
)

@Serializable
data class AuthState(
    val isAuthenticated: Boolean = false,
    val user: User? = null,
    val token: String? = null
)
