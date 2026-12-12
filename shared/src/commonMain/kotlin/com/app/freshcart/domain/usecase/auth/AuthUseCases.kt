package com.app.freshcart.domain.usecase.auth

import com.app.freshcart.domain.model.AuthState
import com.app.freshcart.domain.model.Result
import com.app.freshcart.domain.repository.AuthRepository

class LoginAdminUseCase(private val repository: AuthRepository) {
    suspend operator fun invoke(email: String, password: String): Result<AuthState> {
        if (email.isBlank()) return Result.Error("Email cannot be empty")
        if (!email.contains("@")) return Result.Error("Invalid email format")
        if (password.isBlank()) return Result.Error("Password cannot be empty")
        if (password.length < 6) return Result.Error("Password must be at least 6 characters")
        return repository.loginAdmin(email.trim(), password)
    }
}

class LoginCustomerUseCase(private val repository: AuthRepository) {
    suspend operator fun invoke(email: String, password: String): Result<AuthState> {
        if (email.isBlank()) return Result.Error("Email cannot be empty")
        if (!email.contains("@")) return Result.Error("Invalid email format")
        if (password.isBlank()) return Result.Error("Password cannot be empty")
        if (password.length < 6) return Result.Error("Password must be at least 6 characters")
        return repository.loginCustomer(email.trim(), password)
    }
}

class SignupCustomerUseCase(private val repository: AuthRepository) {
    suspend operator fun invoke(
        fullName: String,
        email: String,
        phone: String,
        password: String,
        confirmPassword: String
    ): Result<AuthState> {
        if (fullName.isBlank()) return Result.Error("Full name cannot be empty")
        if (fullName.length < 2) return Result.Error("Full name must be at least 2 characters")
        if (email.isBlank()) return Result.Error("Email cannot be empty")
        if (!email.contains("@")) return Result.Error("Invalid email format")
        if (phone.isBlank()) return Result.Error("Phone number cannot be empty")
        if (phone.length < 10) return Result.Error("Invalid phone number")
        if (password.isBlank()) return Result.Error("Password cannot be empty")
        if (password.length < 8) return Result.Error("Password must be at least 8 characters")
        if (password != confirmPassword) return Result.Error("Passwords do not match")
        return repository.signupCustomer(fullName.trim(), email.trim(), phone.trim(), password)
    }
}

class ResetPasswordUseCase(private val repository: AuthRepository) {
    suspend operator fun invoke(email: String): Result<Unit> {
        if (email.isBlank()) return Result.Error("Email cannot be empty")
        if (!email.contains("@")) return Result.Error("Invalid email format")
        return repository.resetPassword(email.trim())
    }
}

class LogoutUseCase(private val repository: AuthRepository) {
    suspend operator fun invoke(): Result<Unit> = repository.logout()
}

class GetAuthStateUseCase(private val repository: AuthRepository) {
    operator fun invoke() = repository.getAuthState()
}

class IsLoggedInUseCase(private val repository: AuthRepository) {
    suspend operator fun invoke() = repository.isLoggedIn()
}
