package com.wheelmonkeys.rotrafic.app.presentation.ui

import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.SnackbarResult
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import cafe.adriel.voyager.koin.getNavigatorScreenModel
import cafe.adriel.voyager.navigator.CurrentScreen
import cafe.adriel.voyager.navigator.Navigator
import com.wheelmonkeys.rotrafic.app.presentation.AppEffect
import com.wheelmonkeys.rotrafic.app.presentation.AppEffect.ShowSnackbar
import com.wheelmonkeys.rotrafic.app.presentation.AppScreenModel
import com.wheelmonkeys.rotrafic.core.presentation.theme.RoTraficTheme
import com.wheelmonkeys.rotrafic.login.presentation.ui.LoginScreen


@Composable
fun App() {
    RoTraficTheme {
        val snackbarHostState = remember { SnackbarHostState() }
        Navigator(LoginScreen) { navigator ->
            val appScreenModel = navigator.getNavigatorScreenModel<AppScreenModel>()

            LaunchedEffect(appScreenModel) {
                appScreenModel.init()
            }

            LaunchedEffect(appScreenModel) {
                appScreenModel.effect.collect {
                    when (it) {
                        is ShowSnackbar -> {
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
                            navigator.replace(it.screen)
                        }
                    }
                }
            }
            Scaffold(
                snackbarHost = { SnackbarHost(snackbarHostState) },
            ) {
                CurrentScreen()
            }
        }
    }
}
