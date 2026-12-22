package com.nexora.app.ui.screens

import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.nexora.app.R
import com.nexora.app.ui.branding.NexoraEmblem
import com.nexora.app.ui.branding.NexoraWordmark
import com.nexora.app.ui.components.NexoraPrimaryButton
import com.nexora.app.ui.navigation.NexoraRoutes
import com.nexora.app.ui.theme.NexoraColors
import kotlinx.coroutines.delay

@Composable
fun OnboardingGraph(rootNavController: NavHostController) {
    val onboardingNavController = rememberNavController()
    NavHost(
        navController = onboardingNavController,
        startDestination = NexoraRoutes.Splash,
    ) {
        composable(NexoraRoutes.Splash) {
            NexoraSplashScreen {
                onboardingNavController.navigate(NexoraRoutes.Welcome) {
                    popUpTo(NexoraRoutes.Splash) { inclusive = true }
                }
            }
        }
        composable(NexoraRoutes.Welcome) {
            WelcomeScreen {
                rootNavController.navigate(NexoraRoutes.Home) {
                    popUpTo(NexoraRoutes.Onboarding) { inclusive = true }
                }
            }
        }
    }
}

@Composable
private fun NexoraSplashScreen(onFinished: () -> Unit) {
    var animateIn by remember { mutableStateOf(false) }
    val progress by animateFloatAsState(
        targetValue = if (animateIn) 1f else 0f,
        animationSpec = tween(900, easing = FastOutSlowInEasing),
        label = "splash-emblem",
    )

    androidx.compose.runtime.LaunchedEffect(Unit) {
        animateIn = true
        delay(1_350)
        onFinished()
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.radialGradient(
                    colors = listOf(NexoraColors.Surface, NexoraColors.Ink, NexoraColors.Ink),
                    radius = 900f,
                ),
            ),
        contentAlignment = Alignment.Center,
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            NexoraEmblem(
                modifier = Modifier
                    .scale(0.96f + (0.04f * progress))
                    .alpha(0.72f + (0.28f * progress)),
                size = 100.dp,
            )
            Spacer(Modifier.height(20.dp))
            NexoraWordmark(showTagline = true, textAlign = TextAlign.Center)
        }
    }
}

@Composable
private fun WelcomeScreen(onContinue: () -> Unit) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    listOf(
                        NexoraColors.Surface,
                        NexoraColors.Ink,
                        NexoraColors.Ink,
                    ),
                ),
            )
            .statusBarsPadding()
            .navigationBarsPadding()
            .padding(horizontal = 26.dp, vertical = 32.dp),
        contentAlignment = Alignment.Center,
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState()),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
        ) {
            NexoraEmblem(size = 94.dp)
            Spacer(Modifier.height(20.dp))
            NexoraWordmark(showTagline = true, textAlign = TextAlign.Center)
            Spacer(Modifier.height(64.dp))
            Text(
                text = stringResource(R.string.welcome_eyebrow),
                style = MaterialTheme.typography.labelLarge,
                color = NexoraColors.Gold,
            )
            Spacer(Modifier.height(12.dp))
            Text(
                text = stringResource(R.string.welcome_title),
                style = MaterialTheme.typography.headlineLarge,
                color = NexoraColors.Ivory,
                textAlign = TextAlign.Center,
            )
            Spacer(Modifier.height(14.dp))
            Text(
                text = stringResource(R.string.welcome_body),
                style = MaterialTheme.typography.bodyLarge,
                color = NexoraColors.Muted,
                textAlign = TextAlign.Center,
            )
            Spacer(Modifier.height(42.dp))
            NexoraPrimaryButton(
                text = stringResource(R.string.welcome_continue),
                onClick = onContinue,
            )
        }
    }
}
