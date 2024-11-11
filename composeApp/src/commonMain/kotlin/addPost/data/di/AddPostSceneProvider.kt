package addPost.data.di

import addPost.presentation.AddPostViewModel
import addPost.presentation.ui.AddPostScreen
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import app.domain.AppRoutes
import app.presentation.AppIntent
import org.koin.compose.viewmodel.koinViewModel

fun NavGraphBuilder.provideAddPostScene(onAcceptIntent: (AppIntent) -> Unit) {
    composable(
        route = AppRoutes.AddPost.value,
        enterTransition = {
            slideInVertically(initialOffsetY = { it })
        },
        exitTransition = { slideOutVertically { it } }

    ) {
        onAcceptIntent(
            AppIntent.ShowBottomNavigationAndFloatingAb(
                false
            )
        )
        val addPostViewModel = koinViewModel<AddPostViewModel>()
        AddPostScreen(addPostViewModel = addPostViewModel, onAcceptIntent = onAcceptIntent)
    }
}
