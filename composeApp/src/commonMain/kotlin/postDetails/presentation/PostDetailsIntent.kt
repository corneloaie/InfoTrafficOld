package postDetails.presentation

import feed.domain.model.Comment

sealed interface PostDetailsIntent {

    data object GetPostDetails : PostDetailsIntent
    data class PostComment(val comment: Comment)
}
