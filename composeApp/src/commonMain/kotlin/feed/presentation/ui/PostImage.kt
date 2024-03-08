package feed.presentation.ui

import androidx.compose.foundation.layout.height
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import coil3.ImageLoader
import coil3.compose.AsyncImage
import coil3.compose.LocalPlatformContext
import coil3.memory.MemoryCache
import coil3.request.crossfade
import feed.domain.model.Post
import org.jetbrains.compose.resources.ExperimentalResourceApi
import org.jetbrains.compose.resources.stringResource
import infotraffic.composeapp.generated.resources.Res
import infotraffic.composeapp.generated.resources.feed_post_image

@OptIn(ExperimentalResourceApi::class)
@Composable
internal fun PostImage(post: Post, modifier: Modifier = Modifier) {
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
            contentDescription = stringResource(Res.string.feed_post_image)
        )
    }
}
