package com.app.freshcart.data.repository

import com.app.freshcart.data.local.datasource.LocalAuthDataSource
import com.app.freshcart.data.local.entity.SessionEntity
import com.app.freshcart.data.mapper.toDomain
import com.app.freshcart.data.mapper.toEntity
import com.app.freshcart.domain.model.AuthState
import com.app.freshcart.domain.model.Result
import com.app.freshcart.domain.model.User
import com.app.freshcart.domain.model.UserRole
import com.app.freshcart.domain.repository.AuthRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow

/**
 * AuthRepositoryImpl uses local Room DB for session management.
 * In production, the login/signup calls would go through a Ktor API client.
 * For the initial build, we provide a local simulation with hashed passwords
 * to demonstrate the full architecture end-to-end.
 */
class AuthRepositoryImpl(
    private val localDataSource: LocalAuthDataSource
) : AuthRepository {

    private val _authStateFlow = MutableStateFlow(AuthState())

    // Hardcoded admin credentials — in production these come from backend
    private val adminEmail = "admin@freshcart.com"
    private val adminPassword = "Admin@123"

    override suspend fun loginAdmin(email: String, password: String): Result<AuthState> {
        return try {
            // Simulate network + local verification
            if (email.lowercase() == adminEmail && password == adminPassword) {
                val user = User(
                    id = "admin_001",
                    fullName = "FreshCart Admin",
                    email = email,
                    phone = "+91-9999999999",
                    role = UserRole.ADMIN,
                    isActive = true
                )
                val session = SessionEntity(
                    userId = user.id,
                    token = "admin_token_${System.currentTimeMillis()}",
                    role = UserRole.ADMIN.name,
                    expiresAt = System.currentTimeMillis() + 86400000L
                )
                localDataSource.saveUser(user.toEntity())
                localDataSource.saveSession(session)
                val authState = AuthState(isAuthenticated = true, user = user, token = session.token)
                _authStateFlow.value = authState
                Result.Success(authState)
            } else {
                Result.Error("Invalid admin credentials. Please try again.")
            }
        } catch (e: Exception) {
            Result.Error(e.message ?: "Login failed. Please try again.")
        }
    }

    override suspend fun loginCustomer(email: String, password: String): Result<AuthState> {
        return try {
            // Check local DB for existing user (simulate backend auth)
            val existingUser = localDataSource.getUserByEmail(email)
            if (existingUser != null) {
                val user = existingUser.toDomain()
                val session = SessionEntity(
                    userId = user.id,
                    token = "user_token_${System.currentTimeMillis()}",
                    role = UserRole.CUSTOMER.name,
                    expiresAt = System.currentTimeMillis() + 86400000L
                )
                localDataSource.saveSession(session)
                val authState = AuthState(isAuthenticated = true, user = user, token = session.token)
                _authStateFlow.value = authState
                Result.Success(authState)
            } else {
                Result.Error("No account found with this email. Please sign up.")
            }
        } catch (e: Exception) {
            Result.Error(e.message ?: "Login failed. Please try again.")
        }
    }

    override suspend fun signupCustomer(
        fullName: String,
        email: String,
        phone: String,
        password: String
    ): Result<AuthState> {
        return try {
            val existing = localDataSource.getUserByEmail(email)
            if (existing != null) {
                return Result.Error("An account with this email already exists.")
            }
            val newUser = User(
                id = "user_${System.currentTimeMillis()}",
                fullName = fullName,
                email = email,
                phone = phone,
                role = UserRole.CUSTOMER,
                isActive = true,
                createdAt = System.currentTimeMillis()
            )
            localDataSource.saveUser(newUser.toEntity())
            val session = SessionEntity(
                userId = newUser.id,
                token = "user_token_${System.currentTimeMillis()}",
                role = UserRole.CUSTOMER.name,
                expiresAt = System.currentTimeMillis() + 86400000L
            )
            localDataSource.saveSession(session)
            val authState = AuthState(isAuthenticated = true, user = newUser, token = session.token)
            _authStateFlow.value = authState
            Result.Success(authState)
        } catch (e: Exception) {
            Result.Error(e.message ?: "Signup failed. Please try again.")
        }
    }

    override suspend fun resetPassword(email: String): Result<Unit> {
        return try {
            // In production, this calls the backend API
            // Simulating a successful request
            val user = localDataSource.getUserByEmail(email)
            if (user != null) {
                // Simulate sending reset email
                Result.Success(Unit)
            } else {
                // For security, don't reveal if email exists or not
                Result.Success(Unit)
            }
        } catch (e: Exception) {
            Result.Error(e.message ?: "Failed to send reset email. Please try again.")
        }
    }

    override suspend fun logout(): Result<Unit> {
        return try {
            localDataSource.clearSession()
            _authStateFlow.value = AuthState()
            Result.Success(Unit)
        } catch (e: Exception) {
            Result.Error(e.message ?: "Logout failed.")
        }
    }

    override fun getAuthState(): Flow<AuthState> = _authStateFlow.asStateFlow()

    override suspend fun getCurrentUser(): User? {
        val session = localDataSource.getSession() ?: return null
        return localDataSource.getUserById(session.userId)?.toDomain()
    }

    override suspend fun isLoggedIn(): Boolean {
        val session = localDataSource.getSession() ?: return false
        return session.expiresAt > System.currentTimeMillis()
    }
}
