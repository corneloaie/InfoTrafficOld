package addPost.presentation

sealed interface AddPostIntent {
    data class SendPost(val title: String, val description: String? = null) : AddPostIntent
}