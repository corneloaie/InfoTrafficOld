package core.share

import platform.UIKit.UIActivityViewController
import platform.UIKit.UIApplication
import pro.respawn.apiresult.ApiResult

internal class ShareServiceImpl : ShareService {
    override suspend fun sharePost(postId: String): ApiResult<Unit> {
        val activityItems = listOf("RoTraffic Share Post")
        val activityViewController = UIActivityViewController(activityItems, null)

        val application = UIApplication.sharedApplication
        application.keyWindow?.rootViewController?.presentViewController(
            activityViewController,
            animated = true,
            completion = null
        )

        return ApiResult.Success(Unit)
    }
}
