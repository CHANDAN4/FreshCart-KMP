package com.app.freshcart

import androidx.compose.runtime.Composable
import com.app.freshcart.di.appModules
import com.app.freshcart.presentation.navigation.FreshCartNavGraph
import com.app.freshcart.ui.theme.FreshCartTheme
import org.koin.compose.KoinApplication

@Composable
fun App() {
    KoinApplication(application = { modules(appModules()) }) {
        FreshCartTheme {
            FreshCartNavGraph()
        }
    }
}
