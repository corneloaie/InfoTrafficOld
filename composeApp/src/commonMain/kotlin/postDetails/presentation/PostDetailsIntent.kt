package postDetails.presentation

import feed.domain.model.Comment
import feed.domain.model.Post

sealed interface PostDetailsIntent {
    data class GetPostDetails(val postId: String) : PostDetailsIntent
    data class PostComment(val postId: String): PostDetailsIntent
    data class LikePost(val post: Post) : PostDetailsIntent
    data class SharePost(val post: Post) : PostDetailsIntent
    data class GetComments(val postId: String) : PostDetailsIntent
}
