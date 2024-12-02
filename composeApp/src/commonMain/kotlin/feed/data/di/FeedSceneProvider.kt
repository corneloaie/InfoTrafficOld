package feed.data.di

import androidx.compose.foundation.layout.PaddingValues
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import app.domain.Screen
import app.presentation.AppIntent
import feed.presentation.FeedViewModel
import feed.presentation.ui.FeedScreen
import org.koin.compose.viewmodel.koinViewModel

/**
 * This function `provideFeedScene` extends the `RouteBuilder` class to configure a scene dedicated
 * for displaying a feed. It
 * takes a higher-order function `onAcceptIntent` as input which is a generic callback fired upon
 * app-wide intents.
 *
 * The function starts by calling `onAcceptIntent`, passing in an object of `AppIntent.ShowBottomNavigationAndFloatingAb`. This call signifies the
 * visibility state of bottom navigation and floating action button set to `true`.
 *
 * Then, it retrieves an instance of `FeedViewModel` class using `koinViewModel`, which is used for
 * managing and preparing data for the `FeedScreen`.
 *
 * Lastly, `FeedScreen` is constructed and rendered with its view-model set to `feedViewModel` and
 * a callback function which triggers `onAcceptIntent` when a particular `appIntent` occurs.
 */
fun NavGraphBuilder.provideFeedScene(
    onAcceptIntent: (AppIntent) -> Unit,
    paddingValues: PaddingValues
) {
    composable<Screen.Feed> {
        onAcceptIntent(
            AppIntent.ShowBottomNavigationAndFloatingAb(
                true
            )
        )
        val feedViewModel = koinViewModel<FeedViewModel>()
        FeedScreen(feedViewModel, paddingValues) { appIntent ->
            onAcceptIntent(appIntent)
        }
    }
}
