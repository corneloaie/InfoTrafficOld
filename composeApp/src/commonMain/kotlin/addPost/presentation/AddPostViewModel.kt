package addPost.presentation

import addPost.domain.AddPostRepository
import addPost.domain.model.AddPost
import addPost.presentation.AddPostState.PartialState
import addPost.presentation.AddPostState.PartialState.*
import core.base.BaseViewModel
import core.permissions.data.model.PermissionState
import io.github.aakira.napier.Napier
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

        is AddPostIntent.SendPost -> sendPost(title = intent.title, body = intent.body)
        is AddPostIntent.BodyChanged -> onBodyTextChanged(intent.body)
        is AddPostIntent.TitleChanged -> onTitleTextChanged(intent.title)
        AddPostIntent.AccessCamera -> accessCamera()
    }

    override fun reduceUiState(previousState: AddPostState, partialState: PartialState): AddPostState =
        when (partialState) {
            SendingPost -> previousState.copy(isLoading = true)
            is BodyChanged -> previousState.copy(
                body = partialState.body,
                isPostButtonEnabled = partialState.body.isNotEmpty() && previousState.title.isNotEmpty()
            )

            is TitleChanged -> previousState.copy(
                title = partialState.title,
                isPostButtonEnabled =
                previousState.body.isNotEmpty() && partialState.title.isNotEmpty()
            )

            SuccessSendingPost -> previousState.copy(isLoading = false)
            ErrorSendingPost -> previousState.copy(isLoading = false)
        }


    private fun accessCamera(): Flow<PartialState> = flow {
        addPostRepository.checkCameraPermission()
            .onSuccess {
                when (it) {
                    PermissionState.NOT_DETERMINED -> addPostRepository.askCameraPermission().collect {

                    }

                    PermissionState.GRANTED -> {
                        // TODO()
                    }

                    PermissionState.DENIED -> {
                        // TODO()
                    }
                }
            }
            .onError {
                //TODO add lokalised text
                sendEffect(AddPostEffect.Error(it.message ?: "Error opening gallery"))
            }
    }

    private fun onTitleTextChanged(title: String): Flow<PartialState> = flowOf(TitleChanged(title = title))

    private fun onBodyTextChanged(body: String): Flow<PartialState> = flowOf(BodyChanged(body = body))

    private fun sendPost(title: String, body: String?): Flow<PartialState> = flow {
        emit(SendingPost)
        addPostRepository.addPost(AddPost(title = title, body = body))
            .onSuccess {
                emit(SuccessSendingPost)
                sendEffect(AddPostEffect.Success)
            }
            .onError {
                //TODO remove hardcoded string
                emit(ErrorSendingPost)
                sendEffect(AddPostEffect.Error(it.message ?: "Error adding post"))
            }
    }
}
