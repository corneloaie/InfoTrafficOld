package com.wheelmonkeys.rotrafic.feed.presentation

import cafe.adriel.voyager.core.model.screenModelScope
import com.wheelmonkeys.rotrafic.core.base.BaseStateScreenModel
import com.wheelmonkeys.rotrafic.feed.domain.FeedRepository
import com.wheelmonkeys.rotrafic.feed.presentation.FeedState.PartialState
import kotlinx.coroutines.async
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import pro.respawn.apiresult.SuspendResult
import pro.respawn.apiresult.chain
import pro.respawn.apiresult.onSuccess

class FeedScreenModel(initialState: FeedState, private val feedRepository: FeedRepository) :
    BaseStateScreenModel<FeedState, PartialState, FeedIntent, FeedEffect>(initialState) {
    override fun mapIntents(intent: FeedIntent): Flow<PartialState> =
        when (intent) {
            FeedIntent.GetFeed -> getFeed("userId")
        }

    override fun reduceUiState(previousState: FeedState, partialState: PartialState): FeedState {
        TODO("Not yet implemented")
    }


    private fun getFeed(userId: String): Flow<PartialState> = flow {
        feedRepository.getLikes(userId)
            .chain { feedRepository.getPosts() }
            .onSuccess {

            }
        SuspendResult(context = screenModelScope.coroutineContext) {
            val likesResult = async { feedRepository.getLikes(userId) }.await()
            val postsResult = async { feedRepository.getPosts() }.await()
            postsResult.onSuccess { posts ->
                likesResult.onSuccess { likes ->
                    posts.toMutableList().onEach { post ->
                        likes.forEach { postId ->
                            if (post.id == postId) {
                                post.isLiked = true
                            }

                        }
                    }
                    emit(PartialState.FeedLoaded(posts))
                }
            }
        }
    }
}