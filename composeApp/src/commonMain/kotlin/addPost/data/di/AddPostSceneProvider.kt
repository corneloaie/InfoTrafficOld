package addPost.data.di

import addPost.presentation.AddPostViewModel
import addPost.presentation.ui.AddPostScreen
import androidx.compose.animation.core.*
import androidx.compose.animation.expandVertically
import androidx.compose.animation.shrinkVertically
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.unit.IntOffset
import app.domain.AppRoutes
import app.presentation.AppIntent
import moe.tlaster.precompose.koin.koinViewModel
import moe.tlaster.precompose.navigation.RouteBuilder
import moe.tlaster.precompose.navigation.transition.NavTransition

fun RouteBuilder.provideAddPostScene(onAcceptIntent: (AppIntent) -> Unit) {
    scene(
        route = AppRoutes.AddPost.value,
        navTransition = NavTransition(
            createTransition = slideInVertically(
                animationSpec = tween()
            ) { it },
            destroyTransition = slideOutVertically(
                animationSpec = tween()
            ) { it },
            enterTargetContentZIndex = 1f,
            exitTargetContentZIndex = 1f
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
