package postDetails.presentation

import androidx.compose.foundation.text.input.TextFieldState
import androidx.compose.foundation.text.input.clearText
import androidx.lifecycle.SavedStateHandle
import androidx.navigation.toRoute
import app.domain.Screen
import core.base.BaseViewModel
import core.pagination.PaginationManager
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
    private val paginationManager: PaginationManager,
) : BaseViewModel<PostDetailsState, PartialState, PostDetailsIntent, PostDetailsEffect>(
    initialState = initialState,
    savedStateHandle = savedStateHandle,
    uiStateClass = PostDetailsState::class,
) {
    val commentState: TextFieldState = TextFieldState()


    init {
        val postId = savedStateHandle.toRoute<Screen.PostDetails>().postId
        acceptIntent(PostDetailsIntent.GetPostDetails(postId))
        acceptIntent(PostDetailsIntent.GetComments(postId))
    }

    override fun mapIntents(intent: PostDetailsIntent): Flow<PartialState> =
        when (intent) {
            is PostDetailsIntent.GetPostDetails -> getPostDetails(intent.postId)
            is PostDetailsIntent.LikePost -> likePost(post = intent.post)
            is PostDetailsIntent.SharePost -> sharePost(post = intent.post)
            is PostDetailsIntent.PostComment -> commentPost(postId = intent.postId)
            is PostDetailsIntent.GetComments -> getComments(postId = intent.postId)
        }

    private fun getComments(postId: String): Flow<PartialState> = flow {
        postDetailsRepository.getComments(postId = postId, pageSize = 0, first = 0)
            .onSuccess {

            }
            .onError {

            }
    }
    private fun commentPost(postId: String): Flow<PartialState> = flow {
        postDetailsRepository.comment(postId = postId, text = commentState.text.toString())
            .also { commentState.clearText() }
            .onSuccess {

            }.onError {
                emit(PartialState.Error)
            }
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

        is PartialState.CommentsLoaded -> previousState.copy(
            isLoading = false,
            isError = false,
            comments = partialState.comments
        )
    }
}
