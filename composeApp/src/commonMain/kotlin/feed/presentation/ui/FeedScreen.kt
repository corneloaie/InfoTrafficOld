package feed.presentation.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.pulltorefresh.PullToRefreshBox
import androidx.compose.material3.pulltorefresh.PullToRefreshDefaults
import androidx.compose.material3.pulltorefresh.rememberPullToRefreshState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import app.presentation.AppIntent
import core.presentation.theme.InfoTrafficTheme
import feed.domain.model.Post
import feed.presentation.FeedIntent
import feed.presentation.FeedIntent.GetFeed
import feed.presentation.FeedViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FeedScreen(
    feedViewModel: FeedViewModel,
    paddingValues: PaddingValues,
    onAcceptIntent: (AppIntent) -> Unit
) {
    val state by feedViewModel.uiState.collectAsStateWithLifecycle()
    val pullToRefreshState = rememberPullToRefreshState()

    FeedEffectComposable(feedViewModel = feedViewModel, onAcceptIntent = onAcceptIntent)

    PullToRefreshBox(
        modifier = Modifier.padding(bottom = paddingValues.calculateBottomPadding()),
        isRefreshing = state.isLoading,
        state = pullToRefreshState,
        onRefresh = {
            feedViewModel.acceptIntent(GetFeed)
        },
        indicator = {
            PullToRefreshDefaults.Indicator(
                state = pullToRefreshState,
                isRefreshing = state.isLoading,
                modifier = Modifier.align(Alignment.TopCenter),

                )
        }
    ) {
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(InfoTrafficTheme.dimensions.size05)
        ) {
            itemsIndexed(state.feed, key = { _, item -> item.id }) { index, post ->
                PostItem(
                    post = post,
                    onShareAction = { feedViewModel.acceptIntent(FeedIntent.SharePost(post)) },
                    onCommentAction = { feedViewModel.acceptIntent(FeedIntent.CommentPost(post)) },
                    onLikeAction = { feedViewModel.acceptIntent(FeedIntent.LikePost(post)) }
                )
                if (index < state.feed.lastIndex) {
                    HorizontalDivider(modifier = Modifier.padding(vertical = InfoTrafficTheme.dimensions.size03))
                }
            }
        }
    }
}

@Composable
fun PostItem(
    post: Post, modifier: Modifier = Modifier,
    onShareAction: () -> Unit,
    onCommentAction: () -> Unit,
    onLikeAction: () -> Unit,
) {
    Column(
        modifier = modifier
    ) {
        PostItemHeader(post = post)
        Spacer(modifier = Modifier.height(InfoTrafficTheme.dimensions.size03))
        PostDescription(post)
        PostImage(post)
        Spacer(modifier = Modifier.height(InfoTrafficTheme.dimensions.size02))
        PostActions(
            post = post,
            onShareAction = onShareAction,
            onCommentAction = onCommentAction,
            onLikeAction = onLikeAction,
        )
    }
}
