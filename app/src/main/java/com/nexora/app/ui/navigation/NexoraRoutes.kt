package com.nexora.app.ui.navigation

object NexoraRoutes {
    const val Onboarding = "onboarding"
    const val Splash = "splash"
    const val Welcome = "welcome"
    const val Home = "home"
    const val Explore = "explore"
    const val Reels = "reels"
    const val Messages = "messages"
    const val Profile = "profile"
    const val Create = "create"
    const val Conversation = "conversation/{conversationId}"

    fun conversation(conversationId: String) = "conversation/$conversationId"
}
