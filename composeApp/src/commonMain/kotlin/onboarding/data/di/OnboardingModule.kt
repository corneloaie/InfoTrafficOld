package onboarding.data.di

import onboarding.data.OnboardingRepositoryImpl
import onboarding.domain.OnboardingRepository
import onboarding.presentation.OnboardingState
import onboarding.presentation.OnboardingViewModel
import org.koin.core.module.dsl.bind
import org.koin.core.module.dsl.factoryOf
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

val onboardingModule = module {
    factoryOf(::OnboardingRepositoryImpl) { bind<OnboardingRepository>() }
    viewModelOf(::OnboardingViewModel)
    factory { OnboardingState() }
}
