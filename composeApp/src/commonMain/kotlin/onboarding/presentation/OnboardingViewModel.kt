package onboarding.presentation

import androidx.lifecycle.SavedStateHandle
import core.base.BaseViewModel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import onboarding.domain.OnboardingRepository
import onboarding.presentation.OnboardingEffect.NavigateToLocationOnboardingStep
import onboarding.presentation.OnboardingIntent.*
import onboarding.presentation.OnboardingState.PartialState
import pro.respawn.apiresult.onError
import pro.respawn.apiresult.onLoading
import pro.respawn.apiresult.onSuccess

class OnboardingViewModel(
    initialState: OnboardingState,
    savedStateHandle: SavedStateHandle,
    private val onboardingRepository: OnboardingRepository
) : BaseViewModel<OnboardingState, PartialState, OnboardingIntent, OnboardingEffect>(
    initialState = initialState = initialState,
    savedStateHandle = savedStateHandle,
    uiStateClass = OnboardingState::class,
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
                it.onSuccess { sendEffect(OnboardingEffect.ExitOnboarding) }
                    .onError { sendEffect(OnboardingEffect.ExitOnboarding) }
                    .onLoading { /* Do nothing */ }
            }
    }

    private fun requestPushNotificationsPermission(): Flow<PartialState> = flow {
        onboardingRepository.askPushNotificationsPermission()
            .collect {
                it.onSuccess { sendEffect(NavigateToLocationOnboardingStep) }
                    .onError { sendEffect(NavigateToLocationOnboardingStep) }
                    .onLoading { /* Do nothing */ }
            }
    }
}
