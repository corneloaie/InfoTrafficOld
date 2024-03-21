package app.presentation

import app.domain.AppRoutes
import app.presentation.model.SnackbarUiModel

sealed interface AppIntent {
    data class ShowSnackbar(val snackbarUiModel: SnackbarUiModel) : AppIntent
    data class NavigateToScreen(val route: AppRoutes) : AppIntent
    data object ShowAddEventBottomSheet : AppIntent
    data class ShowBottomNavigation(val value: Boolean = false) : AppIntent
    data class ShowFloatingActionButton(val value: Boolean = false) : AppIntent
    data class ShowBottomNavigationAndFloatingAb(val value: Boolean = false) : AppIntent
}