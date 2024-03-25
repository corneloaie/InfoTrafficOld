package addPost.data.di

import addPost.presentation.AddPostViewModel
import addPost.presentation.ui.AddPostScreen
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import app.domain.AppRoutes
import app.presentation.AppIntent
import moe.tlaster.precompose.koin.koinViewModel
import moe.tlaster.precompose.navigation.RouteBuilder

@Composable
fun provideAddPostScene(onAcceptIntent: (AppIntent) -> Unit) {
    val addPostViewModel = koinViewModel(vmClass = AddPostViewModel::class)
    AddPostScreen(addPostViewModel) { appIntent ->
        onAcceptIntent(appIntent)
    }

}
