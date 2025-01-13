package postDetails.presentation.ui

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import app.presentation.AppIntent
import core.presentation.composables.InfoTrafficProgressIndicator
import feed.domain.model.Post
import feed.presentation.ui.PostItem
import postDetails.presentation.PostDetailsIntent
import postDetails.presentation.PostDetailsViewModel

@Composable
fun PostDetailsScreen(postDetailsViewModel: PostDetailsViewModel, onAcceptIntent: (AppIntent) -> Unit) {

    val state by postDetailsViewModel.uiState.collectAsState()

    state.post?.let {
        PostItem(
            post = it,
            onShareAction = { postDetailsViewModel.acceptIntent(PostDetailsIntent.SharePost(it)) },
            onCommentAction = { },
            onLikeAction = { postDetailsViewModel.acceptIntent(PostDetailsIntent.LikePost(it)) }
        )
    }
    

    if (state.isLoading) {
        InfoTrafficProgressIndicator()
    }
}