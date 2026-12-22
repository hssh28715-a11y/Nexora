package com.nexora.app

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.nexora.app.ui.navigation.NexoraMainShell
import com.nexora.app.ui.navigation.NexoraRoutes
import com.nexora.app.ui.screens.OnboardingGraph
import com.nexora.app.ui.theme.NexoraTheme

@Composable
fun NexoraApp() {
    NexoraTheme {
        val rootNavController = rememberNavController()
        NavHost(
            navController = rootNavController,
            startDestination = NexoraRoutes.Onboarding,
            modifier = Modifier,
        ) {
            composable(NexoraRoutes.Onboarding) {
                OnboardingGraph(rootNavController)
            }
            composable(NexoraRoutes.Home) {
                NexoraMainShell()
            }
        }
    }
}
