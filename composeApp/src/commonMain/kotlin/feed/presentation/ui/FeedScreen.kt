package feed.presentation.ui

import androidx.compose.animation.core.LinearOutSlowInEasing
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.pulltorefresh.PullToRefreshContainer
import androidx.compose.material3.pulltorefresh.rememberPullToRefreshState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.input.nestedscroll.nestedScroll
import app.presentation.AppIntent
import core.presentation.theme.InfoTrafficTheme
import feed.domain.model.Post
import feed.presentation.FeedIntent
import feed.presentation.FeedIntent.GetFeed
import feed.presentation.FeedViewModel
import moe.tlaster.precompose.flow.collectAsStateWithLifecycle

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FeedScreen(feedViewModel: FeedViewModel, onAcceptIntent: (AppIntent) -> Unit) {
    val state by feedViewModel.uiState.collectAsStateWithLifecycle()
    val pullToRefreshState = rememberPullToRefreshState()

    FeedEffectComposable(feedViewModel = feedViewModel, onAcceptIntent = onAcceptIntent)

    Box(Modifier.nestedScroll(pullToRefreshState.nestedScrollConnection)) {
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(InfoTrafficTheme.dimensions.size05)
        ) {
            pullToRefreshState.endRefresh()
            itemsIndexed(state.feed) { index, post ->
                PostItem(post = post, onIntent = feedViewModel::acceptIntent)
                if (index < state.feed.lastIndex) {
                    HorizontalDivider(modifier = Modifier.padding(vertical = InfoTrafficTheme.dimensions.size03))
                }
            }
        }
        val scaleFraction = if (pullToRefreshState.isRefreshing) 1f else
            LinearOutSlowInEasing.transform(pullToRefreshState.progress).coerceIn(0f, 1f)

        PullToRefreshContainer(
            modifier = Modifier.padding(InfoTrafficTheme.dimensions.size11).align(Alignment.TopCenter)
                .graphicsLayer(scaleFraction),
            state = pullToRefreshState
        )
    }

    if (pullToRefreshState.isRefreshing) {
        feedViewModel.acceptIntent(GetFeed)
    }

    if (state.isLoading) {
        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.TopCenter) {
            CircularProgressIndicator(
                modifier = Modifier
                    .padding(top = InfoTrafficTheme.dimensions.size06)
                    .width(InfoTrafficTheme.dimensions.size06)
            )
        }
    }
}

@Composable
fun PostItem(post: Post, modifier: Modifier = Modifier, onIntent: (FeedIntent) -> Unit) {
    Column(
        modifier = modifier
    ) {
        PostItemHeader(post = post)
        Spacer(modifier = Modifier.height(InfoTrafficTheme.dimensions.size03))
        PostDescription(post)
        PostImage(post)
        Spacer(modifier = Modifier.height(InfoTrafficTheme.dimensions.size02))
        PostActions(post = post, onIntent = onIntent)
    }
}
