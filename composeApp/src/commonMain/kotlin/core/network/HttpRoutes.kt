package core.network

import core.network.HttpRoutes.ADD_POST
import core.network.HttpRoutes.FEED
import core.network.HttpRoutes.LIKE
import core.network.HttpRoutes.LIKES
import core.network.HttpRoutes.LOGIN


/**
 * An object which defines HTTP Routes for the core networking capabilities.
 * It contains the definition of URLs such as login, feed, like, likes, addPost.
 * All URLs are based off a constant BASE_URL.
 *
 * @property LOGIN The Http route for authentication.
 * @property FEED The Http route for fetching events.
 * @property LIKE The Http route for liking a particular post (specified by postId).
 * @property LIKES The Http route for retrieving the likes of a particular user (specified by userId).
 * @property ADD_POST The Http route for adding a new event.
 */

object HttpRoutes {
    private const val BASE_URL = "https://api.rotrafic.online/api/v1"

    const val LOGIN = "${BASE_URL}/auth"
    const val REGISTER = "${BASE_URL}/accounts"
    const val VALIDATE_REGISTRATION = "${BASE_URL}/accounts/activate"
    const val FEED = "${BASE_URL}/events"
    const val POST = "${BASE_URL}/events/{postId}"
    const val LIKE = "${BASE_URL}/events/{postId}/likes"
    const val LIKES = "${BASE_URL}/accounts/{userId}/likes"
    const val ADD_POST = "${BASE_URL}/events"
    const val COMMENT = "${BASE_URL}/events/{postId}/comments"
    const val COMMENTS = "${BASE_URL}/events/{postId}/comments"

}
