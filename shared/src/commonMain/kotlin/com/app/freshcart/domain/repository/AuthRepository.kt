package com.app.freshcart.domain.repository

import com.app.freshcart.domain.model.AuthState
import com.app.freshcart.domain.model.Result
import com.app.freshcart.domain.model.User
import kotlinx.coroutines.flow.Flow

interface AuthRepository {
    suspend fun loginAdmin(email: String, password: String): Result<AuthState>
    suspend fun loginCustomer(email: String, password: String): Result<AuthState>
    suspend fun signupCustomer(
        fullName: String,
        email: String,
        phone: String,
        password: String
    ): Result<AuthState>
    suspend fun resetPassword(email: String): Result<Unit>
    suspend fun logout(): Result<Unit>
    fun getAuthState(): Flow<AuthState>
    suspend fun getCurrentUser(): User?
    suspend fun isLoggedIn(): Boolean
}
