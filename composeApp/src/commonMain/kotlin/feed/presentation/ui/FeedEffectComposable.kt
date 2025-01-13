package feed.presentation.ui

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import app.domain.Screen
import app.presentation.AppIntent
import app.presentation.model.SnackbarUiModel
import feed.presentation.FeedEffect
import feed.presentation.FeedViewModel

/**
 * A Composable function `FeedEffectComposable` which is responsible for dealing with feed effects. This function takes
 * two parameters: a `FeedViewModel` and a function `onAcceptIntent` which is triggered when an `AppIntent` action occurs.
 * This function launches a side effect via LaunchedEffect associated with the `FeedViewModel`, where it collects these effects
 * and have a feed effect which triggers the `onAcceptIntent` function passing an AppIntent showing a Snackbar UI model with the
 * message from the effect error.
 *
 * @param feedViewModel A `FeedViewModel` object providing access to feed data.
 * @param onAcceptIntent A function indicating what actions to take on accepting intent.
 */
@Composable
fun FeedEffectComposable(
    feedViewModel: FeedViewModel,
    onAcceptIntent: (AppIntent) -> Unit
) {
    LaunchedEffect(feedViewModel) {
        feedViewModel.effect.collect {
            when (it) {
                is FeedEffect.Error -> {
                    onAcceptIntent(
                        AppIntent.ShowSnackbar(
                            SnackbarUiModel(
                                message = it.message,
                            )
                        )
                    )
                }

                is FeedEffect.NavigateToDetail -> {
                    onAcceptIntent(AppIntent.NavigateToScreen(Screen.PostDetails(it.post.id)))
                }
            }
        }
    }
}
