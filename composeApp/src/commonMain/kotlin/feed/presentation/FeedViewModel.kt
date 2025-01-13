package feed.presentation

import androidx.lifecycle.SavedStateHandle
import core.base.BaseViewModel
import feed.domain.FeedRepository
import feed.domain.model.Post
import feed.presentation.FeedState.PartialState
import infotraffic.composeapp.generated.resources.Res
import infotraffic.composeapp.generated.resources.feed_error
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import org.jetbrains.compose.resources.getString
import pro.respawn.apiresult.onError
import pro.respawn.apiresult.onSuccess

class FeedViewModel(
    initialState: FeedState,
    savedStateHandle: SavedStateHandle,
    private val feedRepository: FeedRepository
) : BaseViewModel<FeedState, PartialState, FeedIntent, FeedEffect>(
    initialState = initialState,
    savedStateHandle = savedStateHandle,
    uiStateClass = FeedState::class,
) {

    init {
        acceptIntent(FeedIntent.GetFeed)
    }

    override fun mapIntents(intent: FeedIntent): Flow<PartialState> =
        when (intent) {
            FeedIntent.GetFeed -> getFeed()
            is FeedIntent.LikePost -> likePost(post = intent.post)
            is FeedIntent.SharePost -> sharePost(post = intent.post)
            is FeedIntent.CommentPost -> commentPost(post = intent.post)
        }

    private fun commentPost(post: Post): Flow<PartialState> = flow {
        sendEffect(FeedEffect.NavigateToDetail(post))
    }

    override fun reduceUiState(previousState: FeedState, partialState: PartialState): FeedState =
        when (partialState) {
            is PartialState.FeedLoaded -> previousState.copy(
                isLoading = false,
                isError = false,
                feed = partialState.posts
            )

            is PartialState.Error -> previousState.copy(
                isLoading = false,
                isError = true,
            )

            PartialState.Loading -> previousState.copy(isLoading = true)
            is PartialState.PostLiked -> previousState.copy(
                feed = previousState.feed.map {
                    if (it.id == partialState.post.id) {
                        partialState.post.copy(
                            isLiked = partialState.post.isLiked?.not(),
                            likes = if (partialState.post.isLiked == true) partialState.post.likes?.minus(
                                1
                            )
                            else partialState.post.likes?.plus(1)
                        )
                    } else {
                        it
                    }
                }
            )
        }

    private fun likePost(post: Post): Flow<PartialState> = flow {
        emit(PartialState.PostLiked(post))
        feedRepository.like(post.id)
            .onSuccess {

            }.onError {

            }
    }

    private fun sharePost(post: Post): Flow<PartialState> = flow {
        feedRepository.sharePost(post.id)
    }

    private fun getFeed(): Flow<PartialState> = flow {
        emit(PartialState.Loading)
        feedRepository.getFeed()
            .onSuccess {
                emit(PartialState.FeedLoaded(it))
            }
            .onError {
                sendEffect(FeedEffect.Error(it.message ?: getString(Res.string.feed_error)))
                emit(PartialState.Error)
            }
    }
}
