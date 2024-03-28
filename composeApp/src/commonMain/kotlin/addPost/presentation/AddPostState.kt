package addPost.presentation

data class AddPostState(
    val title: String = "",
    val body: String = "",
    val isLoading: Boolean = false,
    val isPostButtonEnabled: Boolean = false,
) {
    sealed interface PartialState {
        data object SendingPost : PartialState
        data object SuccessSendingPost : PartialState
        data object ErrorSendingPost : PartialState
        data class TitleChanged(val title: String) : PartialState
        data class BodyChanged(val body: String) : PartialState
    }
}