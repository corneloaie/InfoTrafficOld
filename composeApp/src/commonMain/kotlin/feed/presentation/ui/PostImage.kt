package feed.presentation.ui

import androidx.compose.foundation.layout.height
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage
import coil3.compose.LocalPlatformContext
import core.presentation.util.imageLoader
import feed.domain.model.Post
import infotraffic.composeapp.generated.resources.Res
import infotraffic.composeapp.generated.resources.feed_post_image
import org.jetbrains.compose.resources.ExperimentalResourceApi
import org.jetbrains.compose.resources.stringResource

@OptIn(ExperimentalResourceApi::class)
@Composable
internal fun PostImage(post: Post, modifier: Modifier = Modifier) {
    if (!post.pictureLinks.isNullOrEmpty()) {
        val context = LocalPlatformContext.current
        AsyncImage(
            modifier = modifier.height(200.dp),
            model = post.pictureLinks.firstOrNull(),
            imageLoader = imageLoader(context),
            contentDescription = stringResource(Res.string.feed_post_image)
        )
    }
}
