package com.app.freshcart.presentation.auth

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AdminPanelSettings
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.app.freshcart.presentation.navigation.Screen
import com.app.freshcart.ui.theme.AdminBlue
import com.app.freshcart.ui.theme.AdminBlueContainer
import com.app.freshcart.ui.theme.FreshGreen
import com.app.freshcart.ui.theme.FreshGreenContainer
import com.app.freshcart.ui.theme.FreshGreenDark
import com.app.freshcart.ui.theme.GradientEnd
import com.app.freshcart.ui.theme.GradientStart
import com.app.freshcart.ui.theme.NeutralBackground
import com.app.freshcart.ui.theme.NeutralWhite
import com.app.freshcart.ui.theme.TextPrimary
import kotlinx.coroutines.launch

@Composable
fun AuthSelectionScreen(
    onNavigate: (String) -> Unit
) {
    val headerAlpha = remember { Animatable(0f) }
    val card1Offset = remember { Animatable(100f) }
    val card2Offset = remember { Animatable(100f) }

    LaunchedEffect(Unit) {
        launch { headerAlpha.animateTo(1f, tween(600, easing = FastOutSlowInEasing)) }
        launch { card1Offset.animateTo(0f, tween(600, 200, easing = FastOutSlowInEasing)) }
        launch { card2Offset.animateTo(0f, tween(600, 350, easing = FastOutSlowInEasing)) }
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(NeutralBackground)
    ) {
        // Top gradient header
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(300.dp)
                .background(
                    Brush.verticalGradient(
                        listOf(FreshGreenDark, GradientStart, GradientEnd)
                    )
                )
        ) {
            // Decorative circle
            Box(
                modifier = Modifier
                    .size(200.dp)
                    .align(Alignment.TopEnd)
                    .graphicsLayer(translationX = 60f, translationY = -60f)
                    .clip(CircleShape)
                    .background(Color.White.copy(alpha = 0.08f))
            )
        }

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(modifier = Modifier.height(60.dp))

            // Header section
            Column(
                modifier = Modifier.graphicsLayer(alpha = headerAlpha.value),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                // Logo
                Box(
                    modifier = Modifier
                        .size(80.dp)
                        .shadow(16.dp, RoundedCornerShape(22.dp))
                        .clip(RoundedCornerShape(22.dp))
                        .background(Color.White),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Default.ShoppingCart,
                        contentDescription = "FreshCart",
                        modifier = Modifier.size(44.dp),
                        tint = FreshGreen
                    )
                }
                Spacer(modifier = Modifier.height(16.dp))
                Text(
                    text = "Welcome to FreshCart",
                    style = MaterialTheme.typography.headlineSmall.copy(
                        fontWeight = FontWeight.Bold,
                        color = NeutralWhite
                    )
                )
                Text(
                    text = "Choose how you want to continue",
                    style = MaterialTheme.typography.bodyMedium.copy(
                        color = NeutralWhite.copy(alpha = 0.8f)
                    )
                )
            }

            Spacer(modifier = Modifier.height(60.dp))

            // Admin Card
            LoginTypeCard(
                title = "Admin",
                subtitle = "Manage stores, products & orders",
                icon = Icons.Default.AdminPanelSettings,
                iconBgColor = AdminBlueContainer,
                iconColor = AdminBlue,
                accentColor = AdminBlue,
                modifier = Modifier.graphicsLayer(
                    translationY = card1Offset.value,
                    alpha = if (card1Offset.value < 10f) 1f else 1f - (card1Offset.value / 200f)
                ),
                onClick = { onNavigate(Screen.AdminLogin.route) }
            )

            Spacer(modifier = Modifier.height(16.dp))

            // Customer Card
            LoginTypeCard(
                title = "Customer",
                subtitle = "Shop fresh groceries & track orders",
                icon = Icons.Default.Person,
                iconBgColor = FreshGreenContainer,
                iconColor = FreshGreen,
                accentColor = FreshGreen,
                modifier = Modifier.graphicsLayer(
                    translationY = card2Offset.value,
                    alpha = if (card2Offset.value < 10f) 1f else 1f - (card2Offset.value / 200f)
                ),
                onClick = { onNavigate(Screen.CustomerLogin.route) }
            )

            Spacer(modifier = Modifier.weight(1f))

            Text(
                text = "By continuing, you agree to our Terms of Service & Privacy Policy",
                style = MaterialTheme.typography.labelSmall.copy(
                    color = TextPrimary.copy(alpha = 0.5f),
                    textAlign = TextAlign.Center
                ),
                modifier = Modifier.padding(bottom = 32.dp)
            )
        }
    }
}

@Composable
private fun LoginTypeCard(
    title: String,
    subtitle: String,
    icon: ImageVector,
    iconBgColor: Color,
    iconColor: Color,
    accentColor: Color,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .clickable { onClick() },
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = NeutralWhite),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(20.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Box(
                modifier = Modifier
                    .size(60.dp)
                    .clip(RoundedCornerShape(16.dp))
                    .background(iconBgColor),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = title,
                    modifier = Modifier.size(32.dp),
                    tint = iconColor
                )
            }
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleMedium.copy(
                        fontWeight = FontWeight.Bold,
                        color = TextPrimary
                    )
                )
                Text(
                    text = subtitle,
                    style = MaterialTheme.typography.bodySmall.copy(
                        color = TextPrimary.copy(alpha = 0.6f)
                    )
                )
            }
            Box(
                modifier = Modifier
                    .size(36.dp)
                    .clip(CircleShape)
                    .background(accentColor.copy(alpha = 0.1f))
                    .border(1.dp, accentColor.copy(alpha = 0.3f), CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "→",
                    style = MaterialTheme.typography.titleMedium.copy(
                        color = accentColor,
                        fontWeight = FontWeight.Bold
                    )
                )
            }
        }
    }
}
