package core.resources.di

import core.resources.ResourcesService
import kotlinx.cinterop.ExperimentalForeignApi
import kotlinx.cinterop.refTo
import platform.Foundation.NSData
import platform.Foundation.NSURL
import platform.Foundation.dataWithContentsOfURL
import platform.posix.memcpy

class ResourcesServicesImpl : ResourcesService {
    @OptIn(ExperimentalForeignApi::class)
    override fun fetchResource(contentUri: String?): ByteArray? {
        val url = contentUri?.let { NSURL.URLWithString(it) }
            ?: throw Exception("Invalid URL: $contentUri")
        val data = NSData.dataWithContentsOfURL(url) ?: throw Exception("Cannot read data from URL")

        val bytes = ByteArray(data.length.toInt())
        memcpy(bytes.refTo(0), data.bytes, data.length)
        return bytes
    }
}