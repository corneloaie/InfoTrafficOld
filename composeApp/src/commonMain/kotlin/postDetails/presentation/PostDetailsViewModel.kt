package postDetails.presentation

import androidx.lifecycle.SavedStateHandle
import androidx.navigation.toRoute
import app.domain.Screen
import core.base.BaseViewModel
import feed.domain.model.Post
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import postDetails.domain.PostDetailsRepository
import postDetails.presentation.PostDetailsState.PartialState
import pro.respawn.apiresult.onError
import pro.respawn.apiresult.onSuccess

class PostDetailsViewModel(
    initialState: PostDetailsState,
    savedStateHandle: SavedStateHandle,
    private val postDetailsRepository: PostDetailsRepository,
) : BaseViewModel<PostDetailsState, PartialState, PostDetailsIntent, PostDetailsEffect>(
    initialState = initialState,
    savedStateHandle = savedStateHandle,
    uiStateClass = PostDetailsState::class,
) {

    init {
        val postId = savedStateHandle.toRoute<Screen.PostDetails>().postId
        acceptIntent(PostDetailsIntent.GetPostDetails(postId))
    }

    override fun mapIntents(intent: PostDetailsIntent): Flow<PartialState> =
        when (intent) {
            is PostDetailsIntent.GetPostDetails -> getPostDetails(intent.postId)
            is PostDetailsIntent.LikePost -> likePost(post = intent.post)
            is PostDetailsIntent.SharePost -> sharePost(post = intent.post)
        }

    private fun getPostDetails(postId: String): Flow<PartialState> = flow {
        emit(PartialState.Loading)
        postDetailsRepository.getPost(postId = postId).onSuccess {
            emit(PartialState.PostDetailsLoaded(it))
        }.onError {
            emit(PartialState.Error)
        }
    }

    private fun likePost(post: Post): Flow<PartialState> = flow {
        emit(PartialState.LikedPost(post))
        postDetailsRepository.like(post.id)
            .onSuccess {

            }.onError {

            }
    }

    private fun sharePost(post: Post): Flow<PartialState> = flow {
        postDetailsRepository.sharePost(post.id)
    }

    override fun reduceUiState(
        previousState: PostDetailsState,
        partialState: PartialState
    ): PostDetailsState = when (partialState) {
        PartialState.Error -> previousState.copy(isError = true)
        PartialState.Loading -> previousState.copy(isLoading = true)
        is PartialState.LikedPost -> previousState.copy(
            post = previousState.post?.let {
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

        is PartialState.PostDetailsLoaded -> previousState.copy(
            isLoading = false,
            isError = false,
            post = partialState.post
        )
    }
}
