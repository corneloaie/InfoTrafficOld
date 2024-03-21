package addPost.presentation

data class AddPostState(
    val isLoading: Boolean = false
) {
    sealed interface PartialState {
        data object SendingPost : PartialState
    }
}