package feed.presentation.ui

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import feed.domain.model.Post

@Composable
internal fun PostDescription(post: Post, modifier: Modifier = Modifier) {
    post.description?.let {
        Text(
            modifier = modifier,
            text = post.description,
            style = MaterialTheme.typography.bodyMedium
        )
    }
}