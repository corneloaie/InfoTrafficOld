package app.domain

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.Chat
import androidx.compose.material.icons.rounded.Home
import androidx.compose.material.icons.rounded.Person
import androidx.compose.material.icons.rounded.Public
import infotraffic.composeapp.generated.resources.Res
import infotraffic.composeapp.generated.resources.chat
import infotraffic.composeapp.generated.resources.feed
import infotraffic.composeapp.generated.resources.notifications
import infotraffic.composeapp.generated.resources.profile
import kotlinx.serialization.Serializable

/**
 * `bottomNavItems` is a list of Triple objects which is used to define the items present in the bottom navigation bar of the application.
 * Each Trio represents a bottom navigation item composed of:
 * - A string representing the display name of the item
 * - An Icon object, determining the visual representation of the item in the navigation bar.
 */
val bottomNavItems = listOf(
    Triple(Screen.Feed, Res.string.feed, Icons.Rounded.Home),
    Triple(Screen.Notifications, Res.string.notifications, Icons.Rounded.Public),
    Triple(Screen.Chat, Res.string.chat, Icons.AutoMirrored.Rounded.Chat),
    Triple(Screen.Profile, Res.string.profile, Icons.Rounded.Person),
)

@Serializable
sealed interface Screen {

    @Serializable
    data object Login : Screen

    @Serializable
    data object Register : Screen

    @Serializable
    data object Main : Screen

    @Serializable
    data object Feed : Screen

    @Serializable
    data object Profile : Screen

    @Serializable
    data object Notifications : Screen

    @Serializable
    data object Chat : Screen

    @Serializable
    data object Onboarding : Screen

    @Serializable
    data object OnboardingLocation : Screen

    @Serializable
    data object OnboardingPushNotifications : Screen

    @Serializable
    data object AddPost : Screen

    @Serializable
    data object Splash : Screen

    @Serializable
    data class PostDetails(val postId: String) : Screen
}
