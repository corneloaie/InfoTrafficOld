package postDetails.presentation

sealed interface PostDetailsEffect {
    data class Error(val message: String) : PostDetailsEffect
}
