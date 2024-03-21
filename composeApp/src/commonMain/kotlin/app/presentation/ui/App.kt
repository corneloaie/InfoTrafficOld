package app.presentation.ui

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

@OptIn(ExperimentalResourceApi::class)
@Composable
fun App() {
    PreComposeApp {
        InfoTrafficTheme {
            val snackbarHostState = remember { SnackbarHostState() }
            val navigator = rememberNavigator()
            val appViewModel = koinViewModel(vmClass = AppViewModel::class)
            val state by appViewModel.uiState.collectAsStateWithLifecycle()

            AppEffect(appViewModel, snackbarHostState, navigator)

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
                            appViewModel.acceptIntent(AppIntent.ShowAddEventBottomSheet)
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
            }
        }
    }
}
