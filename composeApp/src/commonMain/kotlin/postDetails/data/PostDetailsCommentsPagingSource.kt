package postDetails.data

import androidx.paging.PagingSource
import androidx.paging.PagingState
import feed.domain.model.Comment
import postDetails.domain.PostDetailsService
import pro.respawn.apiresult.onError
import pro.respawn.apiresult.onSuccess

const val DEFAULT_PAGE_SIZE = 30

class PostDetailsCommentsPagingSource(
    private val postId: String,
    private val api: PostDetailsService,
) : PagingSource<Int, Comment>() {
    override fun getRefreshKey(state: PagingState<Int, Comment>): Int? =
        state.anchorPosition

    override suspend fun load(params: LoadParams<Int>): LoadResult<Int, Comment> {
        return try {

            val currentPage = (params.key ?: 0) * DEFAULT_PAGE_SIZE
            val comments =
                api.getComments(postId = postId, pageSize = DEFAULT_PAGE_SIZE, first = currentPage)

            comments.onSuccess {
                return@onSuccess LoadResult.Page(
                    data = listOf(),
                    prevKey = if (currentPage == 0) null else currentPage - 1,
                    nextKey = if (it.size < DEFAULT_PAGE_SIZE) null else currentPage + 1
                )
            }.onError {
                return LoadResult.Error(it)
            }


        } catch (exception: Exception) {
            return LoadResult.Error(exception)
        }
    }
}