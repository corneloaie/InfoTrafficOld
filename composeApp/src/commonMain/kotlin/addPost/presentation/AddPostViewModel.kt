package addPost.presentation

import addPost.domain.AddPostRepository
import addPost.domain.model.AddPost
import addPost.presentation.AddPostState.PartialState
import addPost.presentation.AddPostState.PartialState.*
import core.base.BaseViewModel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOf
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
        is AddPostIntent.BodyChanged -> onBodyTextChanged(intent.body)
        is AddPostIntent.TitleChanged -> onTitleTextChanged(intent.title)
    }

    override fun reduceUiState(previousState: AddPostState, partialState: PartialState): AddPostState =
        when (partialState) {
            SendingPost -> TODO()
            is BodyChanged -> previousState.copy(body = partialState.body)
            is TitleChanged -> previousState.copy(title = partialState.title)
        }

    private fun onTitleTextChanged(title: String): Flow<PartialState> = flowOf(TitleChanged(title = title))

    private fun onBodyTextChanged(body: String): Flow<PartialState> = flowOf(BodyChanged(body = body))

    private fun sendPost(title: String, description: String?): Flow<PartialState> = flow {
        emit(SendingPost)
        addPostRepository.addPost(AddPost(title = title, description = description))
            .onSuccess { }
            .onError { }
    }

}
