package feed.presentation.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ChatBubbleOutline
import androidx.compose.material.icons.filled.Share
import androidx.compose.material.icons.filled.ThumbUpAlt
import androidx.compose.material.icons.filled.ThumbUpOffAlt
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import core.presentation.theme.RoTraficTheme
import feed.domain.model.Post
import feed.presentation.FeedIntent
import org.jetbrains.compose.resources.ExperimentalResourceApi
import org.jetbrains.compose.resources.stringResource
import rotrafic.composeapp.generated.resources.Res
import rotrafic.composeapp.generated.resources.feed_comment_post
import rotrafic.composeapp.generated.resources.feed_likes_post
import rotrafic.composeapp.generated.resources.feed_share_post

@Composable
internal fun PostActions(post: Post, onIntent: (FeedIntent) -> Unit, modifier: Modifier = Modifier) {
    Row(
        modifier = modifier,
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(RoTraficTheme.dimensions.size02)
    ) {
        LikeAction(post = post, onIntent = onIntent, modifier = Modifier.weight(1f))
        CommentAction(post = post, onIntent = onIntent, modifier = Modifier.weight(1f))
        ShareAction(post = post, onIntent = onIntent, modifier = Modifier.weight(1f))
    }
}

@OptIn(ExperimentalResourceApi::class)
@Composable
internal fun ShareAction(post: Post, onIntent: (FeedIntent) -> Unit, modifier: Modifier = Modifier) {
    OutlinedButton(
        modifier = modifier,
        onClick = {
            //TODO implement share
        }
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = Icons.Filled.Share,
                contentDescription = stringResource(Res.string.feed_share_post),
                tint = MaterialTheme.colorScheme.onSurface
            )
        }
    }
}

@OptIn(ExperimentalResourceApi::class)
@Composable
internal fun CommentAction(post: Post, onIntent: (FeedIntent) -> Unit, modifier: Modifier = Modifier) {
    OutlinedButton(
        modifier = modifier,
        onClick = {
            //TODO implement comments
        }
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = Icons.Filled.ChatBubbleOutline,
                contentDescription = stringResource(Res.string.feed_comment_post, post.comments?.size ?: 0),
                tint = MaterialTheme.colorScheme.onSurface
            )

            Spacer(modifier = Modifier.padding(start = RoTraficTheme.dimensions.size01))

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

@OptIn(ExperimentalResourceApi::class)
@Composable
internal fun LikeAction(post: Post, onIntent: (FeedIntent) -> Unit, modifier: Modifier = Modifier) {
    OutlinedButton(
        modifier = modifier,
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
                tint = if (post.isLiked == true) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurface
            )

            Spacer(modifier = Modifier.padding(start = RoTraficTheme.dimensions.size01))

            post.likes?.let {
                Text(
                    text = post.likes.toString(),
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurface
                )
            }
        }
    }
}
