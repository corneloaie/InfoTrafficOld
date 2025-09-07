package core.resources

import android.content.Context
import androidx.core.net.toUri

class ResourcesServiceImpl(val context: Context) : ResourcesService {
    override fun fetchResource(contentUri: String?): ByteArray? =
        contentUri?.toUri()?.let {
            context.contentResolver.openInputStream(it)?.readBytes()
        }
}