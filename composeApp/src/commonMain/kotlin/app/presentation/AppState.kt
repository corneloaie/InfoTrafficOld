package app.presentation

import kotlinx.serialization.Serializable

/**
 * `AppState` is a data class in Kotlin, primarily used to denote the state of the application at any given time.
 *
 * @property loggedIn represents the login status of the user. By default, it is set to `false`.
 * @property showBottomNavigation controls the visibility of the bottom navigation. By default, it is set to `false`.
 * @property showFloatingActionButton indicates the visibility of the floating action button. It is also set to `false` by default.
 *
 * This class also contains a sealed interface `PartialState` which contains different states for
 * login status, bottom navigation visibility, and floating action button visibility.
 * The sealed interface makes it possible to have a limited and known number of `PartialState` instances .
 * The types of PartialState are defined within the interface.
 */
@Serializable
data class AppState(
    val loggedIn: Boolean = false,
    val showBottomNavigation: Boolean = false,
    val showFloatingActionButton: Boolean = false,
    val showBottomActionSheet: Boolean = false,
) {
    sealed interface PartialState {
        data object LoggedIn : PartialState
        data class ShowBottomNavigation(val value: Boolean = false) : PartialState
        data class ShowFloatingActionButton(val value: Boolean = false) : PartialState
        data class ShowBottomNavigationAndFloatingAb(val value: Boolean = false) : PartialState
        data class ShowBottomActionSheet(val value: Boolean = false) : PartialState
    }
}
