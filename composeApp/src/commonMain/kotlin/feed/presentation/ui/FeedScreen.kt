package feed.presentation.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.HorizontalDivider
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import app.presentation.AppIntent
import core.presentation.theme.InfoTrafficTheme
import feed.domain.model.Post
import feed.presentation.FeedIntent
import feed.presentation.FeedViewModel
import moe.tlaster.precompose.flow.collectAsStateWithLifecycle

@Composable
fun FeedScreen(feedViewModel: FeedViewModel, onAcceptIntent: (AppIntent) -> Unit) {
    val state by feedViewModel.uiState.collectAsStateWithLifecycle()

    FeedEffectComposable(feedViewModel = feedViewModel, onAcceptIntent = onAcceptIntent)

    LazyColumn(
        contentPadding = PaddingValues(InfoTrafficTheme.dimensions.size05)
    ) {
        itemsIndexed(state.feed) { index, post ->
            PostItem(post = post, onIntent = feedViewModel::acceptIntent)
            if (index < state.feed.lastIndex) {
                HorizontalDivider(modifier = Modifier.padding(vertical = InfoTrafficTheme.dimensions.size03))
            }

        }
    }

    if (state.isLoading) {
        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.TopCenter) {
            CircularProgressIndicator(
                modifier = Modifier
                    .padding(top = InfoTrafficTheme.dimensions.size06)
                    .width(InfoTrafficTheme.dimensions.size08)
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
