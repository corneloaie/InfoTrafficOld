package com.wheelmonkeys.rotrafic.app.presentation.ui

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.SnackbarResult
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import com.wheelmonkeys.rotrafic.app.presentation.AppEffect
import com.wheelmonkeys.rotrafic.app.presentation.AppViewModel
import com.wheelmonkeys.rotrafic.core.presentation.theme.RoTraficTheme
import com.wheelmonkeys.rotrafic.login.presentation.LoginViewModel
import com.wheelmonkeys.rotrafic.login.presentation.ui.LoginScreen
import moe.tlaster.precompose.PreComposeApp
import moe.tlaster.precompose.koin.koinViewModel
import moe.tlaster.precompose.navigation.NavHost
import moe.tlaster.precompose.navigation.rememberNavigator
import tech.annexflow.precompose.navigation.typesafe.ExperimentalTypeSafeApi
import tech.annexflow.precompose.navigation.typesafe.navigate


@OptIn(ExperimentalTypeSafeApi::class)
@Composable
fun App() {
    PreComposeApp {
        RoTraficTheme {
            val snackbarHostState = remember { SnackbarHostState() }
            val showBottomBarNav = remember { mutableStateOf(false) }
            val showFloatingActionButton = remember { mutableStateOf(false) }
            val navigator = rememberNavigator()

            val appViewModel = koinViewModel(vmClass = AppViewModel::class)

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
                            navigator.navigate(it.route)
                        }
                    }
                }
            }

            Scaffold(
                snackbarHost = { SnackbarHost(snackbarHostState) },
                bottomBar = {
                    if (showBottomBarNav.value) {
                        //TODO()
                    }
                },
                floatingActionButton = {
                    if (showFloatingActionButton.value) {
                        //TODO()
                    }
                }
            ) {
                NavHost(
                    navigator = navigator,
                    initialRoute = "Login",
                    modifier = Modifier.padding(it)
                ) {
                    scene("Login") {
                        val loginViewModel = koinViewModel(vmClass = LoginViewModel::class)
                        LoginScreen(loginViewModel) { appIntent ->
                            appViewModel.acceptIntent(appIntent)
                        }
                    }
                }
            }
        }
    }
}
