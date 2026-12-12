package com.app.freshcart.presentation.splash

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.launch
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.app.freshcart.presentation.navigation.Screen
import com.app.freshcart.ui.components.PulsingDot
import com.app.freshcart.ui.theme.FreshGreen
import com.app.freshcart.ui.theme.FreshGreenDark
import com.app.freshcart.ui.theme.FreshGreenLight
import com.app.freshcart.ui.theme.GradientEnd
import com.app.freshcart.ui.theme.GradientStart
import com.app.freshcart.ui.theme.NeutralWhite
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun SplashScreen(
    onNavigate: (String) -> Unit
) {
    val viewModel: SplashViewModel = koinViewModel()
    val destination by viewModel.destination.collectAsState()

    // Entrance animations
    val logoAlpha = remember { Animatable(0f) }
    val logoScale = remember { Animatable(0.5f) }
    val textAlpha = remember { Animatable(0f) }
    val textTranslateY = remember { Animatable(40f) }

    LaunchedEffect(Unit) {
        // Logo entrance
        coroutineScope {
            launch {
                logoAlpha.animateTo(1f, tween(600, easing = FastOutSlowInEasing))
            }
            launch {
                logoScale.animateTo(1f, tween(700, easing = FastOutSlowInEasing))
            }
        }
        // Text entrance after logo
        coroutineScope {
            launch {
                textAlpha.animateTo(1f, tween(500, 300, easing = FastOutSlowInEasing))
            }
            launch {
                textTranslateY.animateTo(0f, tween(500, 300, easing = FastOutSlowInEasing))
            }
        }
    }

    LaunchedEffect(destination) {
        when (destination) {
            is SplashDestination.AuthSelection -> onNavigate(Screen.AuthSelection.route)
            is SplashDestination.AdminDashboard -> onNavigate(Screen.AdminDashboard.route)
            is SplashDestination.CustomerHome -> onNavigate(Screen.CustomerHome.route)
            is SplashDestination.Loading -> Unit
        }
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = listOf(FreshGreenDark, GradientStart, GradientEnd, FreshGreenLight),
                    startY = 0f,
                    endY = Float.POSITIVE_INFINITY
                )
            ),
        contentAlignment = Alignment.Center
    ) {
        // Background decorative circles
        Box(
            modifier = Modifier
                .size(300.dp)
                .align(Alignment.TopEnd)
                .graphicsLayer(translationX = 80f, translationY = -80f)
                .clip(CircleShape)
                .background(Color.White.copy(alpha = 0.05f))
        )
        Box(
            modifier = Modifier
                .size(200.dp)
                .align(Alignment.BottomStart)
                .graphicsLayer(translationX = -60f, translationY = 60f)
                .clip(CircleShape)
                .background(Color.White.copy(alpha = 0.05f))
        )

        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
            modifier = Modifier.padding(32.dp)
        ) {
            // App Logo
            Box(
                modifier = Modifier
                    .size(120.dp)
                    .graphicsLayer(
                        alpha = logoAlpha.value,
                        scaleX = logoScale.value,
                        scaleY = logoScale.value
                    )
                    .shadow(24.dp, RoundedCornerShape(32.dp))
                    .clip(RoundedCornerShape(32.dp))
                    .background(Color.White),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Default.ShoppingCart,
                    contentDescription = "FreshCart Logo",
                    modifier = Modifier.size(64.dp),
                    tint = FreshGreen
                )
            }

            Spacer(modifier = Modifier.height(32.dp))

            // App Name
            Column(
                modifier = Modifier.graphicsLayer(
                    alpha = textAlpha.value,
                    translationY = textTranslateY.value
                ),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "FreshCart",
                    style = MaterialTheme.typography.displaySmall.copy(
                        fontWeight = FontWeight.ExtraBold,
                        color = NeutralWhite,
                        letterSpacing = 1.sp
                    )
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = "Fresh Groceries, Delivered Fast",
                    style = MaterialTheme.typography.bodyMedium.copy(
                        color = NeutralWhite.copy(alpha = 0.85f),
                        textAlign = TextAlign.Center,
                        letterSpacing = 0.5.sp
                    )
                )
            }

            Spacer(modifier = Modifier.height(80.dp))

            // Loading indicator
            Row(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.graphicsLayer(alpha = textAlpha.value)
            ) {
                PulsingDot(size = 10.dp, color = NeutralWhite, delay = 0)
                PulsingDot(size = 10.dp, color = NeutralWhite, delay = 200)
                PulsingDot(size = 10.dp, color = NeutralWhite, delay = 400)
            }
        }

        // Bottom tagline
        Text(
            text = "v1.0 • Premium Grocery Experience",
            style = MaterialTheme.typography.labelSmall.copy(
                color = NeutralWhite.copy(alpha = 0.5f)
            ),
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(bottom = 32.dp)
                .graphicsLayer(alpha = textAlpha.value)
        )
    }
}
