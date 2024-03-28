package addPost.presentation

sealed interface AddPostEffect {
    data class Error(val message: String) : AddPostEffect

    data object Success : AddPostEffect
}