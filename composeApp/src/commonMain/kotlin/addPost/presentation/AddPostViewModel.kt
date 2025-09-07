package addPost.presentation

import addPost.domain.AddPostRepository
import addPost.domain.model.AddPost
import addPost.presentation.AddPostIntent.*
import addPost.presentation.AddPostState.PartialState
import addPost.presentation.AddPostState.PartialState.*
import addPost.presentation.AddPostState.PartialState.BodyChanged
import addPost.presentation.AddPostState.PartialState.TitleChanged
import androidx.lifecycle.SavedStateHandle
import core.base.BaseViewModel
import core.permissions.data.model.PermissionState
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOf
import pro.respawn.apiresult.onError
import pro.respawn.apiresult.onSuccess

class AddPostViewModel(
    initialState: AddPostState,
    savedStateHandle: SavedStateHandle,
    private val addPostRepository: AddPostRepository
) : BaseViewModel<AddPostState, PartialState, AddPostIntent, AddPostEffect>(
    initialState = initialState,
    savedStateHandle = savedStateHandle,
    uiStateClass = AddPostState::class
) {
    override fun mapIntents(intent: AddPostIntent): Flow<PartialState> = when (intent) {
        is SendPost -> sendPost(
            title = intent.title,
            body = intent.body,
            pictureUri = intent.pictureUri
        )

        is AddPostIntent.BodyChanged -> onBodyTextChanged(intent.body)
        is AddPostIntent.TitleChanged -> onTitleTextChanged(intent.title)
        AccessCamera -> accessCamera()
        AccessGallery -> accessGallery()
    }

    override fun reduceUiState(
        previousState: AddPostState,
        partialState: PartialState
    ): AddPostState =
        when (partialState) {
            SendingPost -> previousState.copy(isLoading = true)
            is BodyChanged -> previousState.copy(
                body = partialState.body,
                isPostButtonEnabled = partialState.body.isNotEmpty() && previousState.title.isNotEmpty()
            )

            is TitleChanged -> previousState.copy(
                title = partialState.title,
                isPostButtonEnabled =
                    (previousState.body.isNotEmpty() || previousState.pictureUri?.isNotEmpty() == true) && partialState.title.isNotEmpty()
            )

            SuccessSendingPost -> previousState.copy(isLoading = false)
            ErrorSendingPost -> previousState.copy(isLoading = false)
            is ResourceAdded -> previousState.copy(
                pictureUri = partialState.pictureUri,
                isPostButtonEnabled =
                    (previousState.body.isNotEmpty() || partialState.pictureUri?.isNotEmpty() == true) && previousState.title.isNotEmpty()
            )
        }


    private fun accessGallery(): Flow<PartialState> = flow {
        addPostRepository.checkGalleryPermission()
            .onSuccess { permissionState ->
                when (permissionState) {
                    PermissionState.NOT_DETERMINED -> addPostRepository.askGalleryPermission()
                        .collect { permissionResult ->
                            permissionResult.onSuccess {
                                addPostRepository.openGallery()
                                    .collect { galleryPictureResult ->
                                        galleryPictureResult.onSuccess {
                                            emit(ResourceAdded(it))
                                        }.onError {
                                            sendEffect(
                                                AddPostEffect.Error(
                                                    it.message ?: "No resource selected"
                                                )
                                            )
                                        }
                                    }
                            }.onError {
                                sendEffect(
                                    AddPostEffect.Error(
                                        it.message ?: "Permission not given for gallery"
                                    )
                                )
                            }
                        }

                    PermissionState.GRANTED -> {
                        addPostRepository.openGallery().collect { galleryPictureResult ->
                            galleryPictureResult.onSuccess {
                                emit(ResourceAdded(it))
                            }.onError {
                                sendEffect(
                                    AddPostEffect.Error(
                                        it.message ?: "No resource selected"
                                    )
                                )
                            }
                        }
                    }

                    PermissionState.DENIED -> {
                        TODO()
                    }
                }
            }
    }

    private fun accessCamera(): Flow<PartialState> = flow {
        addPostRepository.checkCameraPermission()
            .onSuccess { permissionState ->
                when (permissionState) {
                    PermissionState.NOT_DETERMINED -> addPostRepository.askCameraPermission()
                        .collect { permissionResult ->
                            permissionResult.onSuccess {
                                addPostRepository.takePhoto()
                                    .collect { cameraPictureResult ->
                                        cameraPictureResult.onSuccess {
                                            emit(ResourceAdded(it))
                                        }.onError {
                                            sendEffect(
                                                AddPostEffect.Error(
                                                    it.message ?: "No picture taken"
                                                )
                                            )
                                        }
                                    }
                            }.onError {
                                sendEffect(
                                    AddPostEffect.Error(
                                        it.message ?: "Permission not given for camera"
                                    )
                                )
                            }
                        }

                    PermissionState.GRANTED -> {
                        addPostRepository.takePhoto()
                            .collect { cameraPictureResult ->
                                cameraPictureResult.onSuccess {
                                    emit(ResourceAdded(it))
                                }.onError {
                                    sendEffect(
                                        AddPostEffect.Error(
                                            it.message ?: "No picture taken"
                                        )
                                    )
                                }
                            }
                    }

                    PermissionState.DENIED -> {
                        // TODO()
                    }
                }
            }
            .onError {
                //TODO add lokalised text
                sendEffect(AddPostEffect.Error(it.message ?: "Error opening camera"))
            }
    }

    private fun onTitleTextChanged(title: String): Flow<PartialState> =
        flowOf(TitleChanged(title = title))

    private fun onBodyTextChanged(body: String): Flow<PartialState> =
        flowOf(BodyChanged(body = body))

    private fun sendPost(title: String, body: String, pictureUri: String?): Flow<PartialState> =
        flow {
            emit(SendingPost)
            addPostRepository.addPost(AddPost(title = title, body = body, pictureUri = pictureUri))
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
