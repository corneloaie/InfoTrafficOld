package login.data.di

import login.data.LoginRepositoryImpl
import login.data.LoginServiceImpl
import login.domain.LoginRepository
import login.domain.LoginService
import login.presentation.LoginState
import login.presentation.LoginViewModel
import org.koin.core.module.dsl.bind
import org.koin.core.module.dsl.factoryOf
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

/**
 * This object called LoginModule is a DI module, an abstract unit of the system, used for providing dependencies to classes.
 * Defined in the Koin DSL, it uses the keyword 'module' to denote a container for the dependencies.
 *
 * The loginModule consists of several factories:
 *
 * @factory LoginService: Represents the service for Login management. It takes 'LoginServiceImpl' instance as a dependency.
 *
 * @factory LoginRepository: Service used for Login data management. 'LoginRepositoryImpl' instance, which takes two yet unspecified dependencies, is provided.
 *
 * @factory LoginViewModel: It is a factory for the ViewModel associated with Login actions. The ViewModel is leveraging three unspecified dependencies.
 *
 * @factory LoginState: A factory which provides a state for the Login functionality.
 */
val loginModule = module {
    factoryOf(::LoginServiceImpl) { bind<LoginService>() }
    factoryOf(::LoginRepositoryImpl) { bind<LoginRepository>() }
    viewModelOf(::LoginViewModel)
    factory { LoginState() }
}
