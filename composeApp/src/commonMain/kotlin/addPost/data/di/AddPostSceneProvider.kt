package addPost.data.di

import addPost.presentation.AddPostViewModel
import addPost.presentation.ui.AddPostScreen
import androidx.compose.animation.expandVertically
import androidx.compose.animation.shrinkVertically
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import app.domain.AppRoutes
import app.presentation.AppIntent
import moe.tlaster.precompose.koin.koinViewModel
import moe.tlaster.precompose.navigation.RouteBuilder
import moe.tlaster.precompose.navigation.transition.NavTransition

fun RouteBuilder.provideAddPostScene(onAcceptIntent: (AppIntent) -> Unit) {
    scene(
        route = AppRoutes.AddPost.value,
        navTransition = NavTransition(
            createTransition = slideInVertically { it / 4 },
            resumeTransition = slideInVertically { it / 2 },
            pauseTransition = slideOutVertically { it / 4 },
            destroyTransition = slideOutVertically { it / 2 }
        )
    ) {
        onAcceptIntent(
            AppIntent.ShowBottomNavigationAndFloatingAb(
                false
            )
        )
        val addPostViewModel = koinViewModel(vmClass = AddPostViewModel::class)
        AddPostScreen(addPostViewModel) { appIntent ->
            onAcceptIntent(appIntent)
        }
    }

}
