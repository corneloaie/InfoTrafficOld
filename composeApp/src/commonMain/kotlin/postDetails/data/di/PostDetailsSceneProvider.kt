package postDetails.data.di

import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import app.domain.Screen
import app.presentation.AppIntent
import org.koin.compose.viewmodel.koinViewModel
import postDetails.presentation.PostDetailsViewModel
import postDetails.presentation.ui.PostDetailsScreen

fun NavGraphBuilder.providePostDetailsScene(onAcceptIntent: (AppIntent) -> Unit) {
    composable<Screen.PostDetails> {

        onAcceptIntent(
            AppIntent.ShowFloatingActionButton(
                false,
            )
        )
        val postDetailsViewModel = koinViewModel<PostDetailsViewModel>()
        PostDetailsScreen(postDetailsViewModel = postDetailsViewModel) { appIntent ->
            onAcceptIntent(appIntent)
        }
    }
}