package core.network

object HttpRoutes {
    private const val BASE_URL = "https://rotrafic-api-test.azurewebsites.net/api"

    const val LOGIN = "${BASE_URL}/auth"
    const val FEED = "${BASE_URL}/events"
    const val LIKE = "${BASE_URL}/events/{postId}/likes"
    const val LIKES = "${BASE_URL}/accounts/{userId}/likes"
    const val ADD_POST = "${BASE_URL}/events"

}
