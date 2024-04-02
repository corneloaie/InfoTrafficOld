package addPost.presentation

sealed interface AddPostIntent {
    data class SendPost(val title: String, val body: String? = null) : AddPostIntent
    data class TitleChanged(val title: String) : AddPostIntent
    data class BodyChanged(val body: String) : AddPostIntent
    data object AccessCamera : AddPostIntent
}
