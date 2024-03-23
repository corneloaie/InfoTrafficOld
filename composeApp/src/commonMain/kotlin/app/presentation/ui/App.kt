package app.presentation.ui

import addPost.data.di.provideAddPostScene
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import app.presentation.AppIntent
import app.presentation.AppViewModel
import core.presentation.theme.InfoTrafficTheme
import infotraffic.composeapp.generated.resources.Res
import infotraffic.composeapp.generated.resources.add_post
import moe.tlaster.precompose.PreComposeApp
import moe.tlaster.precompose.flow.collectAsStateWithLifecycle
import moe.tlaster.precompose.koin.koinViewModel
import moe.tlaster.precompose.navigation.rememberNavigator
import org.jetbrains.compose.resources.ExperimentalResourceApi
import org.jetbrains.compose.resources.stringResource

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
@OptIn(ExperimentalResourceApi::class)
@Composable
fun App() {
    PreComposeApp {
        InfoTrafficTheme {
            val snackbarHostState = remember { SnackbarHostState() }
            val bottomSheetState = remember { mutableStateOf(false) }
            val navigator = rememberNavigator()
            val appViewModel = koinViewModel(vmClass = AppViewModel::class)
            val state by appViewModel.uiState.collectAsStateWithLifecycle()

            AppEffect(appViewModel, snackbarHostState, bottomSheetState, navigator)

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
                            appViewModel.acceptIntent(AppIntent.ShowAddEventBottomSheet(true))
                        }) {
                            Icon(
                                imageVector = Icons.Rounded.Add,
                                contentDescription = stringResource(Res.string.add_post)
                            )
                        }
                    }
                }
            ) {
                AppNavHost(navigator, it, appViewModel)

                if (bottomSheetState.value) {
                    provideAddPostScene { appIntent ->
                        appViewModel.acceptIntent(appIntent)
                    }
                }
            }
        }
    }
}
