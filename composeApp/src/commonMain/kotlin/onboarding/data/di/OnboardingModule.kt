package onboarding.data.di

import onboarding.data.OnboardingRepositoryImpl
import onboarding.domain.OnboardingRepository
import onboarding.presentation.OnboardingState
import onboarding.presentation.OnboardingViewModel
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

val onboardingModule = module {
    factory<OnboardingRepository> { OnboardingRepositoryImpl(get()) }
    viewModelOf(::OnboardingViewModel)
    factory { OnboardingState() }
}
