package onboarding.presentation

import core.base.BaseViewModel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import moe.tlaster.precompose.stateholder.SavedStateHolder
import onboarding.domain.OnboardingRepository
import onboarding.presentation.OnboardingEffect.NavigateToLocationOnboardingStep
import onboarding.presentation.OnboardingIntent.DenyLocationPermission
import onboarding.presentation.OnboardingIntent.DenyPushNotificationsPermission
import onboarding.presentation.OnboardingIntent.RequestLocationPermission
import onboarding.presentation.OnboardingIntent.RequestPushNotificationsPermission
import onboarding.presentation.OnboardingState.PartialState
import pro.respawn.apiresult.ApiResult

class OnboardingViewModel(
    initialState: OnboardingState,
    savedStateHolder: SavedStateHolder,
    private val onboardingRepository: OnboardingRepository
) : BaseViewModel<OnboardingState, PartialState, OnboardingIntent, OnboardingEffect>(
    initialState,
    savedStateHolder
) {

    override fun mapIntents(intent: OnboardingIntent): Flow<PartialState> =
        when (intent) {
            DenyLocationPermission -> exitOnboarding()
            RequestLocationPermission -> requestLocationPermission()
            DenyPushNotificationsPermission -> navigateToLocationOnboardingStep()
            RequestPushNotificationsPermission -> requestPushNotificationsPermission()
        }

    override fun reduceUiState(
        previousState: OnboardingState,
        partialState: PartialState
    ): OnboardingState = when (partialState) {
        PartialState.LocationPermissionDenied -> TODO()
    }


    private fun exitOnboarding(): Flow<PartialState> = flow {
        sendEffect(OnboardingEffect.ExitOnboarding)
    }

    private fun navigateToLocationOnboardingStep(): Flow<PartialState> = flow {
        sendEffect(NavigateToLocationOnboardingStep)
    }

    private fun requestLocationPermission(): Flow<PartialState> = flow {
        onboardingRepository.askLocationPermission()
            .collect {
                when (it) {
                    is ApiResult.Success -> sendEffect(OnboardingEffect.ExitOnboarding)
                    is ApiResult.Error -> sendEffect(OnboardingEffect.ExitOnboarding)
                    is ApiResult.Loading -> {}
                }
            }
    }

    private fun requestPushNotificationsPermission(): Flow<PartialState> = flow {
        onboardingRepository.askPushNotificationsPermission()
            .collect {
                when (it) {
                    is ApiResult.Success -> sendEffect(NavigateToLocationOnboardingStep)
                    is ApiResult.Error -> sendEffect(NavigateToLocationOnboardingStep)
                    is ApiResult.Loading -> {}
                }
            }
    }
}
