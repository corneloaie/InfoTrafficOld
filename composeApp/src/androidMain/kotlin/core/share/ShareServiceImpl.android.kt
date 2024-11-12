package core.share

import android.content.Intent
import android.content.Intent.FLAG_ACTIVITY_NEW_TASK
import androidx.activity.ComponentActivity
import pro.respawn.apiresult.ApiResult

internal class ShareServiceImpl(private val activity: Lazy<ComponentActivity>) : ShareService {
    override suspend fun sharePost(postId: String): ApiResult<Unit> {
        val shareIntent: Intent = Intent.createChooser(
            Intent().apply {
                action = Intent.ACTION_SEND
                putExtra(Intent.EXTRA_TEXT, "RoTraffic Share Post")
                type = "text/plain"

                // (Optional) Here you're setting the title of the content
                putExtra(Intent.EXTRA_TITLE, "Introducing content previews")

                addFlags(FLAG_ACTIVITY_NEW_TASK)

                // (Optional) Here you're passing a content URI to an image to be displayed
            }, null
        )
        activity.value.startActivity(shareIntent)

        return ApiResult.Success(Unit)
    }

}
