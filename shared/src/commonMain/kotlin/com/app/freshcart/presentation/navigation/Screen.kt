package com.app.freshcart.presentation.navigation

import androidx.navigation.NavController

sealed class Screen(val route: String) {
    // Auth Flow
    object Splash : Screen("splash")
    object AuthSelection : Screen("auth_selection")
    object AdminLogin : Screen("admin_login")
    object CustomerLogin : Screen("customer_login")
    object Signup : Screen("signup")
    object ResetPassword : Screen("reset_password")

    // Admin Flow
    object AdminDashboard : Screen("admin_dashboard")
    object AdminStores : Screen("admin_stores")
    object AdminCategories : Screen("admin_categories")
    object AdminProducts : Screen("admin_products")
    object AdminOrders : Screen("admin_orders")
    object AdminProfile : Screen("admin_profile")

    // Customer Flow
    object CustomerHome : Screen("customer_home")
    object CustomerCategories : Screen("customer_categories")
    object CustomerCart : Screen("customer_cart")
    object CustomerOrders : Screen("customer_orders")
    object CustomerProfile : Screen("customer_profile")
}

fun NavController.navigateAndClear(route: String) {
    navigate(route) {
        popUpTo(0) { inclusive = true }
        launchSingleTop = true
    }
}
