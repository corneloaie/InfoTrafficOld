package addPost.presentation

import addPost.domain.AddPostRepository
import addPost.domain.model.AddPost
import addPost.presentation.AddPostState.PartialState
import addPost.presentation.AddPostState.PartialState.*
import core.base.BaseViewModel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import moe.tlaster.precompose.stateholder.SavedStateHolder
import pro.respawn.apiresult.onError
import pro.respawn.apiresult.onSuccess

class AddPostViewModel(
    initialState: AddPostState,
    savedStateHolder: SavedStateHolder,
    private val addPostRepository: AddPostRepository
) :
    BaseViewModel<AddPostState, PartialState, AddPostIntent, AddPostEffect>(initialState, savedStateHolder) {
    override fun mapIntents(intent: AddPostIntent): Flow<PartialState> = when (intent) {

        is AddPostIntent.SendPost -> sendPost(title = intent.title, description = intent.description)
    }

    override fun reduceUiState(previousState: AddPostState, partialState: PartialState): AddPostState =
        when (partialState) {

            SendingPost -> TODO()
        }

    private fun sendPost(title: String, description: String?): Flow<PartialState> = flow {
        emit(SendingPost)
        addPostRepository.addPost(AddPost(title = title, description = description))
            .onSuccess { }
            .onError { }
    }

}
