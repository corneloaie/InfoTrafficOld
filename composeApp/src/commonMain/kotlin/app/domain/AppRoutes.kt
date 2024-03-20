package app.domain

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.Chat
import androidx.compose.material.icons.rounded.Home
import androidx.compose.material.icons.rounded.Person
import androidx.compose.material.icons.rounded.Public
import kotlinx.serialization.Serializable

@Serializable
enum class AppRoutes(val value: String) {
    Login("/login"),
    Feed("/feed"),
    Profile("/profile"),
    Main("/main"),
    Notifications("/notifications"),
    Chat("/chat"),
    Onboarding("/onboarding"),
    OnboardingLocation("/onboarding/location"),
    OnboardingPushNotifications("/onboarding/push-notifications"),
    Splash("/splash"),
}

val bottomNavItems = listOf(
    Triple(AppRoutes.Feed.value, "Feed", Icons.Rounded.Home),
    Triple(AppRoutes.Profile.value, "Profile", Icons.Rounded.Person),
    Triple(AppRoutes.Notifications.value, "News", Icons.Rounded.Public),
    Triple(AppRoutes.Chat.value, "Chat", Icons.AutoMirrored.Rounded.Chat),
)