package feed.presentation.ui

import androidx.compose.foundation.layout.height
import androidx.compose.runtime.Composable
import androidx.compose.runtime.key
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage
import coil3.compose.LocalPlatformContext
import coil3.request.ImageRequest
import core.presentation.util.imageLoader
import feed.domain.model.Post
import infotraffic.composeapp.generated.resources.Res
import infotraffic.composeapp.generated.resources.feed_post_image
import org.jetbrains.compose.resources.stringResource

@Composable
internal fun PostImage(post: Post, modifier: Modifier = Modifier) {
    if (!post.pictureLinks.isNullOrEmpty()) {
        val currentImageUrl = post.pictureLinks.firstOrNull()
        val context = LocalPlatformContext.current
        val imageLoader = remember(context) { imageLoader(context) }

        key(currentImageUrl) {
            AsyncImage(
                modifier = modifier.height(200.dp),
                model = ImageRequest.Builder(context)
                    .data(currentImageUrl)
                    .build(),
                imageLoader = imageLoader,
                contentDescription = stringResource(Res.string.feed_post_image)
            )
        }
    }
}
