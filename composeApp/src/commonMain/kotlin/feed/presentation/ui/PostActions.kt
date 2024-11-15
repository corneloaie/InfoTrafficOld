package feed.presentation.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ChatBubbleOutline
import androidx.compose.material.icons.filled.Share
import androidx.compose.material.icons.filled.ThumbUpAlt
import androidx.compose.material.icons.filled.ThumbUpOffAlt
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import core.presentation.theme.InfoTrafficTheme
import feed.domain.model.Post
import feed.presentation.FeedIntent
import infotraffic.composeapp.generated.resources.Res
import infotraffic.composeapp.generated.resources.feed_comment_post
import infotraffic.composeapp.generated.resources.feed_likes_post
import infotraffic.composeapp.generated.resources.feed_share_post
import org.jetbrains.compose.resources.stringResource

@Composable
internal fun PostActions(
    post: Post,
    onIntent: (FeedIntent) -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier,
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(InfoTrafficTheme.dimensions.size02)
    ) {
        LikeAction(post = post, onIntent = onIntent, modifier = Modifier.weight(1f))
        CommentAction(post = post, onIntent = onIntent, modifier = Modifier.weight(1f))
        ShareAction(post = post, onIntent = onIntent, modifier = Modifier.weight(1f))
    }
}

@Composable
internal fun ShareAction(
    post: Post,
    onIntent: (FeedIntent) -> Unit,
    modifier: Modifier = Modifier,
) {
    TextButton(
        modifier = modifier
            .clip(MaterialTheme.shapes.extraLarge)
            .background(color = MaterialTheme.colorScheme.surfaceVariant)
            .height(InfoTrafficTheme.dimensions.size07),
        onClick = {
            onIntent(FeedIntent.SharePost(post))
        }
    ) {
        Icon(
            imageVector = Icons.Filled.Share,
            contentDescription = stringResource(Res.string.feed_share_post),
            tint = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}

@Composable
internal fun CommentAction(
    post: Post,
    onIntent: (FeedIntent) -> Unit,
    modifier: Modifier = Modifier
) {
    TextButton(
        modifier = modifier
            .clip(MaterialTheme.shapes.extraLarge)
            .background(color = MaterialTheme.colorScheme.surfaceVariant)
            .height(InfoTrafficTheme.dimensions.size07),
        onClick = {
            //TODO implement comments
        }
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = Icons.Filled.ChatBubbleOutline,
                contentDescription = stringResource(
                    Res.string.feed_comment_post,
                    post.comments?.size ?: 0
                ),
                tint = MaterialTheme.colorScheme.onSurfaceVariant
            )

            Spacer(modifier = Modifier.width(InfoTrafficTheme.dimensions.size01))

            post.comments?.let {
                Text(
                    text = it.size.toString(),
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurface
                )
            }
        }
    }
}

@Composable
internal fun LikeAction(post: Post, onIntent: (FeedIntent) -> Unit, modifier: Modifier = Modifier) {
    TextButton(
        modifier = modifier
            .clip(MaterialTheme.shapes.extraLarge)
            .background(color = MaterialTheme.colorScheme.surfaceVariant)
            .height(InfoTrafficTheme.dimensions.size07),
        onClick = {
            onIntent(FeedIntent.LikePost(post))
        }
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = if (post.isLiked == true) Icons.Filled.ThumbUpAlt else Icons.Filled.ThumbUpOffAlt,
                contentDescription = stringResource(Res.string.feed_likes_post, post.likes ?: 0),
                tint = if (post.isLiked == true) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurfaceVariant
            )

            Spacer(modifier = Modifier.width(InfoTrafficTheme.dimensions.size01))

            post.likes?.let {
                Text(
                    text = post.likes.toString(),
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}
