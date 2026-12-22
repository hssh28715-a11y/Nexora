package com.nexora.app.ui.navigation

import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.foundation.layout.padding
import androidx.compose.ui.Modifier
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavType
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.navArgument
import com.nexora.app.ui.screens.ConversationScreen
import com.nexora.app.ui.screens.CreateScreen
import com.nexora.app.ui.screens.ExploreScreen
import com.nexora.app.ui.screens.HomeScreen
import com.nexora.app.ui.screens.MessengerScreen
import com.nexora.app.ui.screens.ProfileScreen
import com.nexora.app.ui.screens.ReelsScreen
import androidx.navigation.compose.rememberNavController

@Composable
fun NexoraMainShell() {
    val navController = rememberNavController()
    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = backStackEntry?.destination?.route
    val showBottomBar = currentRoute != NexoraRoutes.Create &&
        currentRoute != NexoraRoutes.Conversation

    Scaffold(
        bottomBar = {
            if (showBottomBar) {
                NexoraBottomBar(
                    currentRoute = currentRoute,
                    onNavigate = { route -> navController.navigateToTopLevel(route) },
                )
            }
        },
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = NexoraRoutes.Home,
            modifier = Modifier.padding(innerPadding),
        ) {
            composable(NexoraRoutes.Home) { HomeScreen() }
            composable(NexoraRoutes.Explore) { ExploreScreen() }
            composable(NexoraRoutes.Reels) { ReelsScreen() }
            composable(NexoraRoutes.Messages) {
                MessengerScreen(
                    onOpenConversation = { id ->
                        navController.navigate(NexoraRoutes.conversation(id))
                    },
                )
            }
            composable(NexoraRoutes.Profile) { ProfileScreen() }
            composable(NexoraRoutes.Create) {
                CreateScreen(onBack = { navController.popBackStack() })
            }
            composable(
                route = NexoraRoutes.Conversation,
                arguments = listOf(navArgument("conversationId") { type = NavType.StringType }),
            ) { entry ->
                ConversationScreen(
                    conversationId = entry.arguments?.getString("conversationId").orEmpty(),
                    onBack = { navController.popBackStack() },
                )
            }
        }
    }
}

private fun NavHostController.navigateToTopLevel(route: String) {
    val startDestinationId = graph.findStartDestination().id
    navigate(route) {
        popUpTo(startDestinationId) {
            saveState = true
        }
        launchSingleTop = true
        restoreState = true
    }
}
