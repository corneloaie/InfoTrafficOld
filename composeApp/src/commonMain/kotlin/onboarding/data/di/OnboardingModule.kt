package onboarding.data.di

import onboarding.data.OnboardingRepositoryImpl
import onboarding.domain.OnboardingRepository
import onboarding.presentation.OnboardingState
import onboarding.presentation.OnboardingViewModel
import org.koin.dsl.module

val onboardingModule = module {
    factory <OnboardingRepository> { OnboardingRepositoryImpl(get()) }
    factory { OnboardingViewModel(get(), get(), get()) }
    factory { OnboardingState() }
}
