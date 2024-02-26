package com.wheelmonkeys.rotrafic.app.presentation.ui

import androidx.compose.animation.EnterTransition
import androidx.compose.animation.ExitTransition
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.SnackbarResult
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.rememberVectorPainter
import com.wheelmonkeys.rotrafic.app.domain.AppRoutes
import com.wheelmonkeys.rotrafic.app.domain.bottomNavItems
import com.wheelmonkeys.rotrafic.app.presentation.AppEffect
import com.wheelmonkeys.rotrafic.app.presentation.AppIntent
import com.wheelmonkeys.rotrafic.app.presentation.AppViewModel
import com.wheelmonkeys.rotrafic.core.presentation.theme.RoTraficTheme
import com.wheelmonkeys.rotrafic.feed.presentation.FeedViewModel
import com.wheelmonkeys.rotrafic.feed.presentation.ui.FeedScreen
import com.wheelmonkeys.rotrafic.login.presentation.LoginViewModel
import com.wheelmonkeys.rotrafic.login.presentation.ui.LoginScreen
import moe.tlaster.precompose.PreComposeApp
import moe.tlaster.precompose.flow.collectAsStateWithLifecycle
import moe.tlaster.precompose.koin.koinViewModel
import moe.tlaster.precompose.navigation.NavHost
import moe.tlaster.precompose.navigation.NavOptions
import moe.tlaster.precompose.navigation.PopUpTo
import moe.tlaster.precompose.navigation.rememberNavigator
import moe.tlaster.precompose.navigation.transition.NavTransition

@Composable
fun App() {
    PreComposeApp {
        RoTraficTheme {
            val snackbarHostState = remember { SnackbarHostState() }
            val navigator = rememberNavigator()
            val appViewModel = koinViewModel(vmClass = AppViewModel::class)
            val state by appViewModel.uiState.collectAsStateWithLifecycle()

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
                            navigator.navigate(it.route.value, options = NavOptions(
                                popUpTo = PopUpTo.First(),
                                launchSingleTop = true,
                            ))
                        }
                    }
                }
            }

            val currentEntry = navigator.currentEntry.collectAsState(null)
            val currentRoute = currentEntry.value?.route?.route ?: ""

            Scaffold(
                snackbarHost = { SnackbarHost(snackbarHostState) },
                bottomBar = {

                    if (state.showBottomNavigation) {
                        NavigationBar {
                            bottomNavItems.forEach { navItem ->
                                NavigationBarItem(
                                    icon = {
                                        Icon(
                                            painter = rememberVectorPainter(navItem.third),
                                            contentDescription = navItem.second
                                        )
                                    },
                                    label = { Text(navItem.second) },
                                    selected = currentRoute == navItem.first,
                                    onClick = {
                                        navigator.navigate(
                                            route = navItem.first, options = NavOptions(
                                                popUpTo = PopUpTo.First(inclusive = true),
                                                launchSingleTop = true,
                                            )
                                        )
                                    }
                                )
                            }
                        }
                    }
                },
                floatingActionButton = {
                    if (state.showFloatingActionButton) {
                        FloatingActionButton(onClick = { /*TODO*/ }) {
                            Icon(
                                imageVector = Icons.Rounded.Add,
                                contentDescription = "Add Post"
                            )
                        }
                    }
                }
            ) {
                NavHost(
                    navigator = navigator,
                    initialRoute = AppRoutes.Login.value,
                    modifier = Modifier.padding(it),
                    navTransition = NavTransition(
                        createTransition = EnterTransition.None,
                        destroyTransition = ExitTransition.None,
                        pauseTransition = ExitTransition.None,
                        resumeTransition = EnterTransition.None,
                    )
                ) {
                    scene(AppRoutes.Login.value) {
                        appViewModel.acceptIntent(AppIntent.ShowBottomNavigationAndFloatingAb(false))
                        val loginViewModel = koinViewModel(vmClass = LoginViewModel::class)
                        LoginScreen(loginViewModel) { appIntent ->
                            appViewModel.acceptIntent(appIntent)
                        }
                    }

                    scene(AppRoutes.Feed.value) {
                        appViewModel.acceptIntent(
                            AppIntent.ShowBottomNavigationAndFloatingAb(
                                true
                            )
                        )
                        val feedViewModel = koinViewModel(vmClass = FeedViewModel::class)
                        FeedScreen(feedViewModel) { appIntent ->
                            appViewModel.acceptIntent(appIntent)
                        }
                    }
                    scene(AppRoutes.Chat.value) {
                        appViewModel.acceptIntent(
                            AppIntent.ShowBottomNavigationAndFloatingAb(
                                true
                            )
                        )
                        Text(AppRoutes.Chat.value)
                    }
                    scene(AppRoutes.Profile.value) {
                        appViewModel.acceptIntent(
                            AppIntent.ShowBottomNavigationAndFloatingAb(
                                true
                            )
                        )
                        Text(AppRoutes.Profile.value)
                    }
                    scene(AppRoutes.Notifications.value) {
                        appViewModel.acceptIntent(
                            AppIntent.ShowBottomNavigationAndFloatingAb(
                                true
                            )
                        )
                        Text(AppRoutes.Notifications.value)
                    }
                }
            }
        }
    }
}
