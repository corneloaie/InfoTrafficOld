package splash

import app.cash.turbine.test
import io.mockative.Mock
import io.mockative.classOf
import io.mockative.coEvery
import io.mockative.mock
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.test.runTest
import moe.tlaster.precompose.stateholder.SavedStateHolder
import org.koin.test.KoinTest
import pro.respawn.apiresult.ApiResult
import splash.domain.SplashRepository
import splash.presentation.SplashEffect
import splash.presentation.SplashIntent
import splash.presentation.SplashState
import splash.presentation.SplashViewModel
import kotlin.test.Test
import kotlin.test.assertEquals

class SplashViewModelTest : KoinTest {
    @Mock
    private val repository = mock(classOf<SplashRepository>())

    private val viewModel = SplashViewModel(
        initialState = SplashState(),
        savedStateHolder = SavedStateHolder("root", null),
        splashRepository = repository
    )



    @Test
    fun `when getToken is successful navigate to feed`() = runTest {
        coEvery { repository.getToken() }.returns(ApiResult.Success("token"))

        viewModel.acceptIntent(SplashIntent.DecideNavigation)

        viewModel.effect.test {
            assertEquals(expected = SplashEffect.NavigateToFeed, actual = awaitItem())
            awaitComplete()
        }
    }

    @Test
    fun `when getToken is null navigate to login`() = runTest {
        coEvery { repository.getToken() }.returns(ApiResult.Success(null))

        viewModel.acceptIntent(SplashIntent.DecideNavigation)

        val effect = viewModel.effect.first()
        assertEquals(SplashEffect.NavigateToLogin, effect)
    }

    @Test
    fun `when getToken fails navigate to login`() = runTest {
        coEvery { repository.getToken() }.returns(ApiResult.Error(Exception()))

        viewModel.acceptIntent(SplashIntent.DecideNavigation)

        val effect = viewModel.effect.first()
        assertEquals(SplashEffect.NavigateToLogin, effect)
    }

}
