package postDetails.presentation.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import coil3.compose.AsyncImage
import coil3.compose.LocalPlatformContext
import core.presentation.util.imageLoader
import feed.domain.model.Comment
import org.jetbrains.compose.ui.tooling.preview.Preview

@Composable
fun CommentRow(comment: Comment) {
    val context = LocalPlatformContext.current
    val imageLoader = remember(context) { imageLoader(context) }

    Row {
        AsyncImage(
            modifier = Modifier.clip(CircleShape),
            model = "https://picsum.photos/id/237/200/300",
            imageLoader = imageLoader,
            contentScale = ContentScale.Crop,
            contentDescription = "Profile picture" //TODO add to strings
        )

        Column {
            Column(modifier = Modifier.background(color = MaterialTheme.colorScheme.surfaceVariant)) {
                Text("Profile name")

                comment.content?.let {
                    Text(it)
                }
            }

            Row {
                Text("Like")
                Text("•")
                Text("Reply")
                Text("•")
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun CommentRowPreview() {
    MaterialTheme {
        CommentRow(
            comment = Comment(
                authorId = "user123",
                id = "comment456",
                likes = 5,
                content = "This is a sample comment to show how the comment row looks in the app. It can be multiple lines long to test the layout."
            )
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun CommentRowEmptyContentPreview() {
    MaterialTheme {
        CommentRow(
            comment = Comment(
                authorId = "user789",
                id = "comment101",
                likes = 0,
                content = null
            )
        )
    }
}

