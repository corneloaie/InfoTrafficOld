package core.resources

interface ResourcesService {
    fun fetchResource(contentUri: String?): ByteArray?
}