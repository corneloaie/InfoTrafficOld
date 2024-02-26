package com.wheelmonkeys.rotrafic.feed.presentation

import com.wheelmonkeys.rotrafic.core.base.BaseViewModel
import com.wheelmonkeys.rotrafic.feed.data.FeedStrings
import com.wheelmonkeys.rotrafic.feed.domain.FeedRepository
import com.wheelmonkeys.rotrafic.feed.presentation.FeedState.PartialState
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import moe.tlaster.precompose.stateholder.SavedStateHolder
import pro.respawn.apiresult.onError
import pro.respawn.apiresult.onSuccess

class FeedViewModel(
    initialState: FeedState,
    savedStateHolder: SavedStateHolder,
    private val feedRepository: FeedRepository
) : BaseViewModel<FeedState, PartialState, FeedIntent, FeedEffect>(initialState, savedStateHolder) {

    init {
        acceptIntent(FeedIntent.GetFeed)
    }

    override fun mapIntents(intent: FeedIntent): Flow<PartialState> =
        when (intent) {
            FeedIntent.GetFeed -> getFeed()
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
        }


    private fun getFeed(): Flow<PartialState> = flow {
        emit(PartialState.Loading)
        feedRepository.getFeed()
            .onSuccess {
                emit(PartialState.FeedLoaded(it))
            }
            .onError {
                sendEffect(FeedEffect.Error(it.message ?: FeedStrings.FEED_ERROR.localize()))
                emit(PartialState.Error)
            }
    }
}
