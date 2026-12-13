package com.app.freshcart.di

import com.app.freshcart.data.local.database.FreshCartDatabase
import com.app.freshcart.data.local.database.getDatabaseBuilder
import com.app.freshcart.data.local.datasource.LocalAuthDataSource
import com.app.freshcart.data.repository.AuthRepositoryImpl
import com.app.freshcart.data.repository.CartRepositoryImpl
import com.app.freshcart.data.repository.CatalogRepositoryImpl
import com.app.freshcart.data.repository.OrderRepositoryImpl
import com.app.freshcart.domain.repository.AuthRepository
import com.app.freshcart.domain.repository.CartRepository
import com.app.freshcart.domain.repository.CatalogRepository
import com.app.freshcart.domain.repository.OrderRepository
import com.app.freshcart.domain.usecase.auth.GetAuthStateUseCase
import com.app.freshcart.domain.usecase.auth.IsLoggedInUseCase
import com.app.freshcart.domain.usecase.auth.LoginAdminUseCase
import com.app.freshcart.domain.usecase.auth.LoginCustomerUseCase
import com.app.freshcart.domain.usecase.auth.LogoutUseCase
import com.app.freshcart.domain.usecase.auth.ResetPasswordUseCase
import com.app.freshcart.domain.usecase.auth.SignupCustomerUseCase
import com.app.freshcart.presentation.auth.AuthViewModel
import com.app.freshcart.presentation.customer.CartViewModel
import com.app.freshcart.presentation.customer.CustomerHomeViewModel
import com.app.freshcart.presentation.customer.OrdersViewModel
import com.app.freshcart.presentation.customer.ProfileViewModel
import com.app.freshcart.presentation.splash.SplashViewModel
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module

val databaseModule = module {
    single<FreshCartDatabase> {
        getDatabaseBuilder()
            .fallbackToDestructiveMigration(dropAllTables = true)
            .build()
    }
    single { get<FreshCartDatabase>().userDao() }
    single { get<FreshCartDatabase>().sessionDao() }
    single { get<FreshCartDatabase>().categoryDao() }
    single { get<FreshCartDatabase>().productDao() }
    single { get<FreshCartDatabase>().cartDao() }
    single { get<FreshCartDatabase>().orderDao() }
    single { get<FreshCartDatabase>().addressDao() }
}

val dataModule = module {
    single { LocalAuthDataSource(get(), get()) }
    single<AuthRepository> { AuthRepositoryImpl(get()) }
    single<CatalogRepository> { CatalogRepositoryImpl(get()) }
    single<CartRepository> { CartRepositoryImpl(get()) }
    single<OrderRepository> { OrderRepositoryImpl(get()) }
}

val domainModule = module {
    factory { LoginAdminUseCase(get()) }
    factory { LoginCustomerUseCase(get()) }
    factory { SignupCustomerUseCase(get()) }
    factory { ResetPasswordUseCase(get()) }
    factory { LogoutUseCase(get()) }
    factory { GetAuthStateUseCase(get()) }
    factory { IsLoggedInUseCase(get()) }
}

val viewModelModule = module {
    viewModel { SplashViewModel(get(), get()) }
    viewModel { AuthViewModel(get(), get(), get(), get()) }
    viewModel { CustomerHomeViewModel(get(), get(), get()) }
    viewModel { CartViewModel(get(), get(), get()) }
    viewModel { OrdersViewModel(get(), get(), get()) }
    viewModel { ProfileViewModel(get(), get()) }
}

fun appModules() = listOf(databaseModule, dataModule, domainModule, viewModelModule)
