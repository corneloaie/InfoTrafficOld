package com.wheelmonkeys.rotrafic.app.presentation

import com.wheelmonkeys.rotrafic.app.domain.AppRoutes
import com.wheelmonkeys.rotrafic.app.presentation.model.SnackbarUiModel

sealed interface AppIntent {
    data class ShowSnackbar(val snackbarUiModel: SnackbarUiModel) : AppIntent
    data class NavigateToScreen(val route: AppRoutes) : AppIntent

    data class ShowBottomNavigation(val value: Boolean = false) : AppIntent
    data class ShowFloatingActionButton(val value: Boolean = false) : AppIntent
    data class ShowBottomNavigationAndFloatingAb(val value: Boolean = false) : AppIntent
}