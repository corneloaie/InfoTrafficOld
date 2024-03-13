package onboarding.presentation

import core.base.BaseViewModel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import moe.tlaster.precompose.stateholder.SavedStateHolder
import onboarding.domain.OnboardingRepository
import onboarding.presentation.OnboardingIntent.DenyLocationPermission
import onboarding.presentation.OnboardingIntent.RequestLocationPermission
import onboarding.presentation.OnboardingState.PartialState

class OnboardingViewModel(
    initialState: OnboardingState,
    savedStateHolder: SavedStateHolder,
    private val onboardingRepository: OnboardingRepository
) :
    BaseViewModel<OnboardingState, PartialState, OnboardingIntent, OnboardingEffect>(
        initialState,
        savedStateHolder
    ) {

    override fun mapIntents(intent: OnboardingIntent): Flow<PartialState> =
        when (intent) {
            DenyLocationPermission -> TODO()
            RequestLocationPermission -> requestLocationPermission()
        }


    override fun reduceUiState(
        previousState: OnboardingState,
        partialState: PartialState
    ): OnboardingState = when (partialState) {
        PartialState.LocationPermissionDenied -> TODO()
    }


    private fun requestLocationPermission(): Flow<PartialState> = flow {
        onboardingRepository.requestLocationPermission()
    }

}