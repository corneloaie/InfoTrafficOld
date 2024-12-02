package postDetails.presentation

import androidx.lifecycle.SavedStateHandle
import core.base.BaseViewModel
import kotlinx.coroutines.flow.Flow

class PostDetailsViewModel(
    initialState: PostDetailsState,
    savedStateHandle: SavedStateHandle,
) : BaseViewModel<PostDetailsState, PostDetailsState.PartialState, PostDetailsIntent, PostDetailsEffect>(
    initialState = initialState,
    savedStateHandle = savedStateHandle,
    uiStateClass = PostDetailsState::class,
) {

    init {
//        acceptIntent(CommentsIntent.GetComments)
    }

    override fun mapIntents(intent: PostDetailsIntent): Flow<PostDetailsState.PartialState> {
        TODO("Not yet implemented")
    }

    override fun reduceUiState(
        previousState: PostDetailsState,
        partialState: PostDetailsState.PartialState
    ): PostDetailsState {
        TODO("Not yet implemented")
    }
}
