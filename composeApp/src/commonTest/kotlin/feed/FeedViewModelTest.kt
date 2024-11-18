package feed

import androidx.lifecycle.SavedStateHandle
import dev.mokkery.answering.returns
import dev.mokkery.everySuspend
import dev.mokkery.mock
import feed.domain.FeedRepository
import feed.domain.model.Comment
import feed.domain.model.Post
import feed.presentation.FeedIntent
import feed.presentation.FeedState
import feed.presentation.FeedViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.UnconfinedTestDispatcher
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.koin.test.KoinTest
import pro.respawn.apiresult.ApiResult
import kotlin.test.AfterTest
import kotlin.test.BeforeTest
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertTrue

@OptIn(ExperimentalCoroutinesApi::class)
class FeedViewModelTest : KoinTest {

    private val repository by lazy { mock<FeedRepository>() }
    private val savedStateHandle by lazy { mock<SavedStateHandle>() }

    @BeforeTest
    fun setUp() {
        Dispatchers.setMain(UnconfinedTestDispatcher())
    }

    @AfterTest
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun `when GetFeed intent is accepted then feed is loaded successfully`() = runTest {
        val posts = listOf<Post>()
        everySuspend { repository.getFeed() }.returns(ApiResult.Success(posts))

        val viewModel = initViewModel()

        viewModel.acceptIntent(FeedIntent.GetFeed)

        val state = viewModel.uiState.value
        assertEquals(posts, state.feed)
        assertFalse(state.isLoading)
        assertFalse(state.isError)
    }

    @Test
    fun `when GetFeed intent is accepted and feed loading fails then error state is set`() =
        runTest {
            everySuspend { repository.getFeed() }.returns(ApiResult.Error(Exception()))

            val viewModel = initViewModel()

            viewModel.acceptIntent(FeedIntent.GetFeed)

            val state = viewModel.uiState.value
            assertTrue(state.isError)
            assertFalse(state.isLoading)
        }

    @Test
    fun `when LikePost intent is accepted then post is liked successfully`() = runTest {
        val post = createTestPost()
        everySuspend { repository.like(post.id) }.returns(ApiResult.Success(Unit))
        val viewModel = initViewModel()

        viewModel.acceptIntent(FeedIntent.LikePost(post))

        val state = viewModel.uiState.value
        val likedPost = state.feed.find { it.id == post.id }
        assertTrue(likedPost?.isLiked == true)
        assertEquals(1, likedPost?.likes)
    }

    @Test
    fun `when LikePost intent is accepted and liking post fails then post is not liked`() =
        runTest {
            val post = createTestPost()
            everySuspend { repository.like(post.id) }.returns(ApiResult.Error(Exception()))

            val viewModel = initViewModel()

            viewModel.acceptIntent(FeedIntent.LikePost(post))

            val state = viewModel.uiState.value
            val likedPost = state.feed.find { it.id == post.id }
            assertFalse(likedPost?.isLiked == true)
            assertEquals(0, likedPost?.likes)
        }

    private fun initViewModel() = FeedViewModel(
        initialState = FeedState(),
        savedStateHandle = savedStateHandle,
        feedRepository = repository
    )

    private fun createTestPost(
        id: String = "1",
        authorId: String? = "author1",
        comments: List<Comment>? = null,
        createdAt: Long? = null,
        description: String? = "Test description",
        lastUpdated: String? = null,
        likes: Int? = 0,
        name: String? = "Test post",
        pictureLinks: List<String>? = null,
        reports: Int? = 0,
        verifications: Int? = 0,
        verified: Boolean? = false,
        isLiked: Boolean? = false,
        createAtDisplay: String? = null
    ): Post {
        return Post(
            id = id,
            authorId = authorId,
            comments = comments,
            createdAt = createdAt,
            description = description,
            lastUpdated = lastUpdated,
            likes = likes,
            name = name,
            pictureLinks = pictureLinks,
            reports = reports,
            verifications = verifications,
            verified = verified,
            isLiked = isLiked,
            createAtDisplay = createAtDisplay
        )
    }
}
