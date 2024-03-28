package app.domain

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.Chat
import androidx.compose.material.icons.rounded.Home
import androidx.compose.material.icons.rounded.Person
import androidx.compose.material.icons.rounded.Public
import kotlinx.serialization.Serializable

/**
 * An enumeration class that defines various routes in the application. Each enumeration is associated with a specific string value
 * that represents the corresponding route. The routes include Login, Feed, Profile, Notifications, Chat, Onboarding,
 * OnboardingLocation, OnboardingPushNotifications, AddPost and Splash. This class is tagged with @Serializable, which means its instances
 * can be serialized to a string using Kotlin's built-in serialization mechanism.
 */
@Serializable
enum class AppRoutes(val value: String) {
    Login("/login"),
    Feed("/feed"),
    Profile("/profile"),
    Notifications("/notifications"),
    Chat("/chat"),
    Onboarding("/onboarding"),
    OnboardingLocation("/onboarding/location"),
    OnboardingPushNotifications("/onboarding/push-notifications"),
    Splash("/splash"),
    AddPost("/addPost")
}

/**
 * `bottomNavItems` is a list of Triple objects which is used to define the items present in the bottom navigation bar of the application.
 * Each Trio represents a bottom navigation item composed of:
 * - The value of the application route (belongs to AppRoutes enumerator), which determines the navigation endpoint.
 * - A string representing the display name of the item
 * - An Icon object, determining the visual representation of the item in the navigation bar.
 */
val bottomNavItems = listOf(
    Triple(AppRoutes.Feed.value, "Feed", Icons.Rounded.Home),
    Triple(AppRoutes.Profile.value, "Profile", Icons.Rounded.Person),
    Triple(AppRoutes.Notifications.value, "News", Icons.Rounded.Public),
    Triple(AppRoutes.Chat.value, "Chat", Icons.AutoMirrored.Rounded.Chat),
)