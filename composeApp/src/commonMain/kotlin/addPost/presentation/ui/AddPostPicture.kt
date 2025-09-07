package addPost.presentation.ui

import addPost.presentation.AddPostState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import coil3.compose.AsyncImage
import coil3.compose.LocalPlatformContext
import core.presentation.util.imageLoader
import infotraffic.composeapp.generated.resources.Res
import infotraffic.composeapp.generated.resources.feed_post_image
import org.jetbrains.compose.resources.ExperimentalResourceApi
import org.jetbrains.compose.resources.stringResource

@OptIn(ExperimentalResourceApi::class)
@Composable
fun AddPostPicture(
    state: AddPostState,
    modifier: Modifier = Modifier
) {
    val context = LocalPlatformContext.current
    val imageLoader = remember(context) { imageLoader(context) }

    state.pictureUri?.let { pictureUri ->
        AsyncImage(
            modifier = modifier,
            model = pictureUri,
            imageLoader = imageLoader,
            contentScale = ContentScale.FillWidth,
            contentDescription = stringResource(Res.string.feed_post_image) //TODO change to add_post_image a11y
        )
    }
}
