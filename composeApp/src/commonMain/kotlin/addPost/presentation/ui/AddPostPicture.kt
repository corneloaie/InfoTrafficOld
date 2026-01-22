package addPost.presentation.ui

import addPost.presentation.AddPostState
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage
import coil3.compose.LocalPlatformContext
import core.presentation.util.imageLoader
import infotraffic.composeapp.generated.resources.Res
import infotraffic.composeapp.generated.resources.feed_post_image
import org.jetbrains.compose.resources.ExperimentalResourceApi
import org.jetbrains.compose.resources.stringResource
import org.jetbrains.compose.ui.tooling.preview.Preview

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

@Preview(showBackground = true)
@Composable
private fun AddPostPictureWithImagePreview() {
    MaterialTheme {
        AddPostPicture(
            state = AddPostState(
                pictureUri = "https://picsum.photos/400/300"
            ),
            modifier = Modifier
                .fillMaxWidth()
                .height(200.dp)
                .padding(16.dp)
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun AddPostPictureEmptyPreview() {
    MaterialTheme {
        Box(modifier = Modifier.height(100.dp)) {
            AddPostPicture(
                state = AddPostState(
                    pictureUri = null
                ),
                modifier = Modifier.fillMaxWidth()
            )
        }
    }
}

