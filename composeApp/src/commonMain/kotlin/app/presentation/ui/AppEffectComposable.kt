package app.presentation.ui

import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.SheetState
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.SnackbarResult
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.MutableState
import app.domain.AppRoutes
import app.presentation.AppEffect
import app.presentation.AppViewModel
import moe.tlaster.precompose.navigation.NavOptions
import moe.tlaster.precompose.navigation.Navigator
import moe.tlaster.precompose.navigation.PopUpTo

/**
 * `AppEffect` is a composable function that renders UI based on the state changes emitted by `appViewModel.effect`.
 * It displays snackbar when the app effect is `ShowSnackbar` and calls navigation operations when the effect is `NavigateToScreen`.
 *
 * @param appViewModel     The ViewModel that exposes the state changes to be consumed by the UI.
 * @param snackbarHostState The HostState used to present Snackbar to the user.
 * @param navigator        Used for carrying out navigation in the application.
 */

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AppEffect(
    appViewModel: AppViewModel,
    snackbarHostState: SnackbarHostState,
    bottomSheetState: SheetState,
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
                        route = it.route.value, options = NavOptions(
                            popUpTo = PopUpTo.First(),
                            launchSingleTop = true,
                        )
                    )
                }

                is AppEffect.ShowAddPostBottomSheet -> {
                    if (it.value) {
                        navigator.navigate(
                            route = AppRoutes.AddPost.value,
                        )
                    } else {
                        navigator.popBackStack()
                    }


                }
            }
        }
    }
}
