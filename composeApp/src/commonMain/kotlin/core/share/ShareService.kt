package core.share

import pro.respawn.apiresult.ApiResult

interface ShareService {
    suspend fun sharePost(postId: String): ApiResult<Unit>
}
