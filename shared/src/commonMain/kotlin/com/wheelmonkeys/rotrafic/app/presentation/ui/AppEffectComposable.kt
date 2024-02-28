package com.wheelmonkeys.rotrafic.app.presentation.ui

import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.SnackbarResult
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import com.wheelmonkeys.rotrafic.app.presentation.AppEffect
import com.wheelmonkeys.rotrafic.app.presentation.AppViewModel
import moe.tlaster.precompose.navigation.NavOptions
import moe.tlaster.precompose.navigation.Navigator
import moe.tlaster.precompose.navigation.PopUpTo

@Composable
fun AppEffect(
    appViewModel: AppViewModel,
    snackbarHostState: SnackbarHostState,
    navigator: Navigator
) {
    LaunchedEffect(Unit) {
        appViewModel.effect.collect {
            when (it) {
                is AppEffect.ShowSnackbar -> {
                    val snackbarResult =
                        snackbarHostState.showSnackbar(message = it.snackbarUiModel.message)
                    when (snackbarResult) {
                        SnackbarResult.Dismissed -> {
                            //TODO()
                        }

                        SnackbarResult.ActionPerformed -> {
                            //TODO()
                        }
                    }
                }

                is AppEffect.NavigateToScreen -> {
                    navigator.navigate(
                        it.route.value, options = NavOptions(
                            popUpTo = PopUpTo.First(),
                            launchSingleTop = true,
                        )
                    )
                }
            }
        }
    }
}