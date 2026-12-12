package com.app.freshcart.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.app.freshcart.presentation.admin.AdminDashboardScreen
import com.app.freshcart.presentation.auth.AdminLoginScreen
import com.app.freshcart.presentation.auth.AuthSelectionScreen
import com.app.freshcart.presentation.auth.CustomerLoginScreen
import com.app.freshcart.presentation.auth.ResetPasswordScreen
import com.app.freshcart.presentation.auth.SignupScreen
import com.app.freshcart.presentation.customer.CustomerHomeScreen
import com.app.freshcart.presentation.splash.SplashScreen

@Composable
fun FreshCartNavGraph() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Screen.Splash.route
    ) {
        // ─── Splash ───────────────────────────────────────────────
        composable(Screen.Splash.route) {
            SplashScreen(
                onNavigate = { route ->
                    navController.navigateAndClear(route)
                }
            )
        }

        // ─── Auth Selection ───────────────────────────────────────
        composable(Screen.AuthSelection.route) {
            AuthSelectionScreen(
                onNavigate = { route ->
                    navController.navigate(route)
                }
            )
        }

        // ─── Admin Login ──────────────────────────────────────────
        composable(Screen.AdminLogin.route) {
            AdminLoginScreen(
                onNavigate = { route ->
                    navController.navigateAndClear(route)
                },
                onBack = { navController.popBackStack() }
            )
        }

        // ─── Customer Login ───────────────────────────────────────
        composable(Screen.CustomerLogin.route) {
            CustomerLoginScreen(
                onNavigate = { route ->
                    when (route) {
                        Screen.CustomerHome.route -> navController.navigateAndClear(route)
                        else -> navController.navigate(route)
                    }
                },
                onBack = { navController.popBackStack() }
            )
        }

        // ─── Signup ───────────────────────────────────────────────
        composable(Screen.Signup.route) {
            SignupScreen(
                onNavigate = { route ->
                    navController.navigateAndClear(route)
                },
                onBack = { navController.popBackStack() }
            )
        }

        // ─── Reset Password ───────────────────────────────────────
        composable(Screen.ResetPassword.route) {
            ResetPasswordScreen(
                onBack = { navController.popBackStack() }
            )
        }

        // ─── Admin Dashboard ──────────────────────────────────────
        composable(Screen.AdminDashboard.route) {
            AdminDashboardScreen(
                onNavigate = { route -> navController.navigate(route) }
            )
        }

        // ─── Customer Home ────────────────────────────────────────
        composable(Screen.CustomerHome.route) {
            CustomerHomeScreen(
                onNavigate = { route -> navController.navigate(route) }
            )
        }
    }
}
