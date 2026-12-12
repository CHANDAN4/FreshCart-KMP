package com.app.freshcart.presentation.splash

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.app.freshcart.domain.model.UserRole
import com.app.freshcart.domain.usecase.auth.GetAuthStateUseCase
import com.app.freshcart.domain.usecase.auth.IsLoggedInUseCase
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

sealed class SplashDestination {
    object Loading : SplashDestination()
    object AuthSelection : SplashDestination()
    object AdminDashboard : SplashDestination()
    object CustomerHome : SplashDestination()
}

class SplashViewModel(
    private val isLoggedInUseCase: IsLoggedInUseCase,
    private val getAuthStateUseCase: GetAuthStateUseCase
) : ViewModel() {

    private val _destination = MutableStateFlow<SplashDestination>(SplashDestination.Loading)
    val destination = _destination.asStateFlow()

    init {
        checkAuthStatus()
    }

    private fun checkAuthStatus() {
        viewModelScope.launch {
            delay(2000L) // Splash display duration
            val isLoggedIn = isLoggedInUseCase()
            if (isLoggedIn) {
                getAuthStateUseCase().collect { authState ->
                    val role = authState.user?.role
                    _destination.value = when (role) {
                        UserRole.ADMIN -> SplashDestination.AdminDashboard
                        UserRole.CUSTOMER -> SplashDestination.CustomerHome
                        else -> SplashDestination.AuthSelection
                    }
                    return@collect
                }
            } else {
                _destination.value = SplashDestination.AuthSelection
            }
        }
    }
}
