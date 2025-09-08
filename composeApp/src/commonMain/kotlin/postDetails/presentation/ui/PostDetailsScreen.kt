package postDetails.presentation.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.text.input.TextFieldLineLimits
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.sp
import app.presentation.AppIntent
import coil3.compose.AsyncImage
import coil3.compose.LocalPlatformContext
import core.presentation.composables.InfoTrafficProgressIndicator
import core.presentation.theme.InfoTrafficTheme
import core.presentation.util.imageLoader
import feed.presentation.ui.PostItem
import infotraffic.composeapp.generated.resources.Res
import infotraffic.composeapp.generated.resources.ic_profile
import org.jetbrains.compose.resources.painterResource
import postDetails.presentation.PostDetailsIntent
import postDetails.presentation.PostDetailsViewModel

@Composable
fun PostDetailsScreen(
    modifier: Modifier = Modifier,
    postDetailsViewModel: PostDetailsViewModel,
    onAcceptIntent: (AppIntent) -> Unit
) {

    val state by postDetailsViewModel.uiState.collectAsState()

    Column(
        modifier = modifier.background(color = MaterialTheme.colorScheme.background)
    ) {
        LazyColumn(modifier = Modifier.weight(1f)) {

            state.post?.let { post ->
                item {
                    PostItem(
                        post = post,
                        onShareAction = {
                            postDetailsViewModel.acceptIntent(
                                PostDetailsIntent.SharePost(
                                    post
                                )
                            )
                        },
                        onCommentAction = { },
                        onLikeAction = {
                            postDetailsViewModel.acceptIntent(
                                PostDetailsIntent.LikePost(
                                    post
                                )
                            )
                        }
                    )
                }

                item { Spacer(modifier = Modifier.height(InfoTrafficTheme.dimensions.size02)) }

                item { HorizontalDivider() }

                post.comments?.let { comments ->
                    item {
                        Row {
                            Text(
                                text = "Comments",
                                style = MaterialTheme.typography.titleMedium,
                            )
                        }
                    }

                    items(comments, key = { it.id }) { comment ->
                        CommentRow(comment = comment)
                    }

                } ?: item {

                    Spacer(modifier = Modifier.height(InfoTrafficTheme.dimensions.size07))
                    Text(
                        modifier = Modifier.fillMaxWidth(),
                        text = "No comments",
                        style = MaterialTheme.typography.titleLarge,
                        textAlign = TextAlign.Center,
                    )


                }
            }
        }
        if (state.isLoading) {
            InfoTrafficProgressIndicator()
        }

        state.post?.let { post ->

            val context = LocalPlatformContext.current
            val imageLoader = remember(context) { imageLoader(context) }

            Row(
                modifier = Modifier.padding(InfoTrafficTheme.dimensions.size01),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                AsyncImage(
                    modifier = Modifier.clip(CircleShape)
                        .height(InfoTrafficTheme.dimensions.size06)
                        .width(InfoTrafficTheme.dimensions.size06),
                    model = "https://picsum.photos/id/237/200/300",
                    imageLoader = imageLoader,
                    contentScale = ContentScale.Crop,
                    contentDescription = "Profile picture",
                    placeholder = painterResource(Res.drawable.ic_profile)
                )

                Spacer(modifier = Modifier.width(InfoTrafficTheme.dimensions.size02))


                OutlinedTextField(
                    state = postDetailsViewModel.commentState,
                    modifier = Modifier.fillMaxWidth()
                        .height(InfoTrafficTheme.dimensions.size06),
                    placeholder = {
                        Text(
                            text = "Scrie ceva aici",
                            style = MaterialTheme.typography.bodySmall
                        )
                    },
                    textStyle = MaterialTheme.typography.bodySmall.copy(fontSize = 12.sp),
                    contentPadding = PaddingValues(InfoTrafficTheme.dimensions.size01),
                    keyboardOptions = KeyboardOptions(imeAction = ImeAction.Send),
                    onKeyboardAction = {
                        postDetailsViewModel.acceptIntent(
                            PostDetailsIntent.PostComment(
                                post.id
                            )
                        )
                    },
                    lineLimits = TextFieldLineLimits.SingleLine
                )
            }
        }
    }
}