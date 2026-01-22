package feed.presentation

import androidx.lifecycle.SavedStateHandle
import core.base.BaseViewModel
import core.pagination.DEFAULT_PAGE_SIZE
import core.pagination.PaginationManager
import core.presentation.util.computeTimeElapsed
import feed.domain.FeedRepository
import feed.domain.model.Post
import feed.presentation.FeedState.PartialState
import infotraffic.composeapp.generated.resources.Res
import infotraffic.composeapp.generated.resources.feed_error
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import org.jetbrains.compose.resources.getString
import pro.respawn.apiresult.flatMap
import pro.respawn.apiresult.map
import pro.respawn.apiresult.onError
import pro.respawn.apiresult.onSuccess
import kotlin.time.Clock
import kotlin.time.ExperimentalTime

class FeedViewModel(
    initialState: FeedState,
    savedStateHandle: SavedStateHandle,
    private val feedRepository: FeedRepository,
    private val paginationManager: PaginationManager,
) : BaseViewModel<FeedState, PartialState, FeedIntent, FeedEffect>(
    initialState = initialState,
    savedStateHandle = savedStateHandle,
    uiStateClass = FeedState::class,
) {

    init {
        if (paginationManager.isFirstPage) {
            acceptIntent(FeedIntent.GetFeed)
        }
    }

    override fun mapIntents(intent: FeedIntent): Flow<PartialState> =
        when (intent) {
            FeedIntent.GetFeed -> getFeed()
            is FeedIntent.LikePost -> likePost(post = intent.post)
            is FeedIntent.SharePost -> sharePost(post = intent.post)
            is FeedIntent.CommentPost -> commentPost(post = intent.post)
            FeedIntent.LoadMore -> loadMore()
            FeedIntent.RefreshFeed -> refreshFeed()
        }

    private fun commentPost(post: Post): Flow<PartialState> = flow {
        sendEffect(FeedEffect.NavigateToDetail(post))
    }

    override fun reduceUiState(previousState: FeedState, partialState: PartialState): FeedState =
        when (partialState) {
            is PartialState.FeedLoaded -> previousState.copy(
                isLoading = false,
                isError = false,
                feed = partialState.posts,
                isLoadingMore = false
            )

            is PartialState.Error -> previousState.copy(
                isLoading = false,
                isError = true,
                isLoadingMore = false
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

            PartialState.LoadMore -> previousState.copy(isLoadingMore = true)
            is PartialState.LikesLoaded -> previousState.copy()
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

    @OptIn(ExperimentalTime::class)
    private fun getFeed(): Flow<PartialState> = flow {
        emit(PartialState.Loading)
        if (uiState.value.likes != null) {
            feedRepository.getPosts(
                pageNumber = paginationManager.currentPage,
                pageSize = DEFAULT_PAGE_SIZE
            ).map { posts ->
                posts.map { post ->
                    post.copy(
                        isLiked = uiState.value.likes?.contains(post.id),
                        createAtDisplay = post.createdAt?.let {
                            computeTimeElapsed(
                                Clock.System.now().toEpochMilliseconds(),
                                it
                            )
                        })
                }
            }
        } else {
            val likesResult = feedRepository.getLikes()
            feedRepository.getPosts(
                pageNumber = paginationManager.currentPage,
                pageSize = DEFAULT_PAGE_SIZE
            ).flatMap { posts ->
                likesResult.map { likes ->
                    emit(PartialState.LikesLoaded(likes))
                    posts.map { post ->
                        post.copy(
                            isLiked = likes.contains(post.id),
                            createAtDisplay = post.createdAt?.let {
                                computeTimeElapsed(
                                    Clock.System.now().toEpochMilliseconds(),
                                    it
                                )
                            })
                    }
                }
            }
        }
            .onSuccess {
                paginationManager.currentPage = paginationManager.currentPage.plus(1)
                emit(PartialState.FeedLoaded(uiState.value.feed + it))
            }
            .onError {
                sendEffect(FeedEffect.Error(it.message ?: getString(Res.string.feed_error)))
                emit(PartialState.Error)
            }
    }

    private fun refreshFeed(): Flow<PartialState> = flow {
        paginationManager.reset()
        acceptIntent(FeedIntent.GetFeed)
    }

    private fun loadMore(): Flow<PartialState> = flow {
        emit(PartialState.LoadMore)
        acceptIntent(FeedIntent.GetFeed)
    }
}
