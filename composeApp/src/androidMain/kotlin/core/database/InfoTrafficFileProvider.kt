package core.database

import android.content.Context
import android.net.Uri
import androidx.core.content.FileProvider
import java.io.File

class InfoTrafficFileProvider : FileProvider() {

    companion object {
        fun getUriForFile(context: Context): Uri {
            val tempFile = File.createTempFile("tmp_image_file_", ".png", context.cacheDir).apply {
                createNewFile()
                deleteOnExit()
            }
            val authority = "${context.packageName}.provider"

            return getUriForFile(context, authority, tempFile)
        }
    }
}

