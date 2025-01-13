package postDetails.data.di

import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import androidx.navigation.toRoute
import app.domain.Screen
import app.presentation.AppIntent
import feed.domain.model.Post
import feed.domain.model.serializableType
import org.koin.compose.viewmodel.koinViewModel
import postDetails.presentation.PostDetailsViewModel
import postDetails.presentation.ui.PostDetailsScreen
import kotlin.reflect.typeOf

fun NavGraphBuilder.providePostDetailsScene(onAcceptIntent: (AppIntent) -> Unit) {
    composable<Screen.PostDetails> {

        onAcceptIntent(
            AppIntent.ShowBottomNavigationAndFloatingAb(
                true
            )
        )
        val postDetailsViewModel = koinViewModel<PostDetailsViewModel>()
        PostDetailsScreen(postDetailsViewModel) { appIntent ->
            onAcceptIntent(appIntent)
        }
    }
}