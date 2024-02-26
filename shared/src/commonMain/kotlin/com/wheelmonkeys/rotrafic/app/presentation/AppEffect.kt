package com.wheelmonkeys.rotrafic.app.presentation

import com.wheelmonkeys.rotrafic.app.domain.AppRoutes
import com.wheelmonkeys.rotrafic.app.presentation.model.SnackbarUiModel

sealed interface AppEffect {

    data class ShowSnackbar(val snackbarUiModel: SnackbarUiModel) : AppEffect

    //TODO change to accept String + resources in order for one feature to not know about the other
    data class NavigateToScreen(val route: AppRoutes) : AppEffect
}