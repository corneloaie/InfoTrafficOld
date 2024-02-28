package com.wheelmonkeys.rotrafic.feed.presentation.ui

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Divider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import coil3.ImageLoader
import coil3.compose.AsyncImage
import coil3.compose.LocalPlatformContext
import coil3.memory.MemoryCache
import coil3.request.crossfade
import com.wheelmonkeys.rotrafic.app.presentation.AppIntent
import com.wheelmonkeys.rotrafic.core.presentation.theme.RoTraficTheme
import com.wheelmonkeys.rotrafic.core.presentation.util.computeTimeElapsed
import com.wheelmonkeys.rotrafic.feed.domain.model.Post
import com.wheelmonkeys.rotrafic.feed.presentation.FeedViewModel
import kotlinx.datetime.Clock
import moe.tlaster.precompose.flow.collectAsStateWithLifecycle

@Composable
fun FeedScreen(feedScreenModel: FeedViewModel, onAcceptIntent: (AppIntent) -> Unit) {
    val state by feedScreenModel.uiState.collectAsStateWithLifecycle()

    LazyColumn(
        contentPadding = PaddingValues(RoTraficTheme.dimensions.size05)
    ) {
        itemsIndexed(state.feed) { index, post ->
            PostItem(post = post)
            if (index < state.feed.lastIndex) {
                Divider(modifier = Modifier.padding(vertical = RoTraficTheme.dimensions.size03))
            }

        }
    }

    if (state.isLoading) {
        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.TopCenter) {
            CircularProgressIndicator(
                modifier = Modifier
                    .padding(top = RoTraficTheme.dimensions.size06)
                    .width(RoTraficTheme.dimensions.size08)
            )
        }
    }
}

@Composable
fun PostItem(post: Post, modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
    ) {
        PostItemHeader(post)
        Spacer(modifier = Modifier.padding(RoTraficTheme.dimensions.size03))
        PostDescription(post)
        PostImage(post)
        Spacer(modifier = Modifier.padding(RoTraficTheme.dimensions.size02))
        PostActions(post)
    }
}

@Composable
fun PostImage(post: Post, modifier: Modifier = Modifier) {
    if (!post.pictureLinks.isNullOrEmpty()) {
        val context = LocalPlatformContext.current
        AsyncImage(
            modifier = modifier.height(200.dp),
            model = post.pictureLinks.firstOrNull(),
            imageLoader = ImageLoader.Builder(context) //TODO extract to koin?
                .memoryCache {
                    MemoryCache.Builder()
                        .maxSizePercent(context)
                        .build()
                }
                .crossfade(true)
                .build(),
            contentDescription = null //TODO content description
        )
    }
}

@Composable
private fun PostActions(post: Post, modifier: Modifier = Modifier) {
    Row(
        modifier = modifier,
    ) {
        Text(
            text = "Like",
            style = MaterialTheme.typography.bodySmall
        )

        Spacer(modifier = Modifier.weight(1f))

        Text(
            text = "Comment",
            style = MaterialTheme.typography.bodySmall
        )
    }
}


@Composable
private fun PostDescription(post: Post, modifier: Modifier = Modifier) {
    post.description?.let {
        Text(
            modifier = modifier,
            text = post.description,
            style = MaterialTheme.typography.bodyMedium
        )
    }
}

@Composable
private fun PostItemHeader(post: Post, modifier: Modifier = Modifier) {
    Row(
        modifier = modifier,
        verticalAlignment = Alignment.CenterVertically,
    ) {
        post.name?.let {
            Text(
                text = it,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Normal
            )
        }

        Spacer(modifier = Modifier.weight(1f))

        post.createdAt?.let {
            Text(
                text = computeTimeElapsed(
                    Clock.System.now().toEpochMilliseconds(),
                    it
                ),
                style = MaterialTheme.typography.bodySmall
            )
        }
    }
}
