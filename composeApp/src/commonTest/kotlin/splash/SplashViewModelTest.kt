package splash

import androidx.lifecycle.SavedStateHandle
import app.cash.turbine.test
import dev.mokkery.answering.returns
import dev.mokkery.everySuspend
import dev.mokkery.mock
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.test.UnconfinedTestDispatcher
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import pro.respawn.apiresult.ApiResult
import splash.domain.SplashRepository
import splash.presentation.SplashEffect
import splash.presentation.SplashIntent
import splash.presentation.SplashState
import splash.presentation.SplashViewModel
import kotlin.test.AfterTest
import kotlin.test.BeforeTest
import kotlin.test.Test
import kotlin.test.assertEquals

@OptIn(ExperimentalCoroutinesApi::class)
class SplashViewModelTest {

    private val repository by lazy { mock<SplashRepository>() }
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
    fun `when getToken is successful navigate to feed`() = runTest {
        everySuspend { repository.getToken() } returns ApiResult.Success("token")


        val viewModel = initViewModel()

        viewModel.acceptIntent(SplashIntent.DecideNavigation)

        viewModel.effect.test {
            assertEquals(expected = SplashEffect.NavigateToFeed, actual = awaitItem())
        }
    }

    @Test
    fun `when getToken is null navigate to login`() = runTest {
        everySuspend { repository.getToken() } returns ApiResult.Success(null)

        val viewModel = initViewModel()

        viewModel.acceptIntent(SplashIntent.DecideNavigation)

        val effect = viewModel.effect.first()
        assertEquals(SplashEffect.NavigateToLogin, effect)
    }

    @Test
    fun `when getToken fails navigate to login`() = runTest {
        everySuspend { repository.getToken() } returns ApiResult.Error(Exception())

        val viewModel = initViewModel()

        viewModel.acceptIntent(SplashIntent.DecideNavigation)

        val effect = viewModel.effect.first()
        assertEquals(SplashEffect.NavigateToLogin, effect)
    }

    private fun initViewModel() = SplashViewModel(
        initialState = SplashState(),
        savedStateHandle = savedStateHandle,
        splashRepository = repository
    )
}
