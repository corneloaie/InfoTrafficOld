package app.presentation.ui

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import app.presentation.AppIntent
import app.presentation.AppViewModel
import core.presentation.theme.InfoTrafficTheme
import infotraffic.composeapp.generated.resources.Res
import infotraffic.composeapp.generated.resources.add_post
import moe.tlaster.precompose.PreComposeApp
import moe.tlaster.precompose.navigation.rememberNavigator
import org.jetbrains.compose.resources.stringResource
import org.koin.compose.KoinContext
import org.koin.compose.viewmodel.koinViewModel

/**
 * The `App` function is the main composable within the application.
 * It is annotated with `OptIn` and `Composable` indicating that experimental APIs are used and that it is a piece of UI.
 *
 * Functionality:
 *     - It initializes the application within `PreComposeApp`.
 *     - It includes functionality of the InfoTraffic Theme, which is defined within `InfoTrafficTheme`.
 *     - It initializes various application elements like SnackbarHostState, Navigator and AppViewModel.
 *     - Utilizes the `AppEffect` function which takes AppViewModel, SnackbarHostState, and Navigator as parameters,
 *       and facilitates side effects within the app.
 *     - Determines the current route for the navigation flow.
 *     - Defines the visual design and behavior of major sections of the application,
 *       such as the bottom navigation, Snackbar, and FloatingActionButton via `Scaffold`.
 *     - Defines the navigation host for the application via `AppNavHost`, responsible for switching destinations.
 *
 * Note: Optimization features such as 'remember' and 'collectAsStateWithLifecycle' are used throughout,
 * significantly improving performance for the application.
 */
@Composable
fun App() {
    KoinContext {
        PreComposeApp {
            InfoTrafficTheme {
                val snackbarHostState = remember { SnackbarHostState() }
                val navigator = rememberNavigator()
                val appViewModel = koinViewModel<AppViewModel>()
                val state by appViewModel.uiState.collectAsStateWithLifecycle()

                AppEffect(
                    appViewModel = appViewModel,
                    snackbarHostState = snackbarHostState,
                    navigator = navigator
                )

                val currentEntry = navigator.currentEntry.collectAsState(null)
                val currentRoute = currentEntry.value?.route?.route ?: ""

                Scaffold(
                    snackbarHost = { SnackbarHost(snackbarHostState) },
                    bottomBar = {
                        if (state.showBottomNavigation) {
                            AppBottomBar(currentRoute, navigator)
                        }
                    },
                    floatingActionButton = {
                        if (state.showFloatingActionButton) {
                            FloatingActionButton(onClick = {
                                appViewModel.acceptIntent(AppIntent.ShowBottomActionSheet(true))
                            }) {
                                Icon(
                                    imageVector = Icons.Rounded.Add,
                                    contentDescription = stringResource(Res.string.add_post)
                                )
                            }
                        }
                    }
                ) {
                    AppNavHost(navigator, appViewModel)

                    if (state.showBottomActionSheet) {
                        AppBottomActionSheet(appViewModel)
                    }
                }
            }
        }
    }
}
