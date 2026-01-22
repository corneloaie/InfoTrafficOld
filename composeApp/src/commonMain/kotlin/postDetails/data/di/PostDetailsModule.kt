package postDetails.data.di

import org.koin.core.module.Module
import org.koin.core.module.dsl.bind
import org.koin.core.module.dsl.factoryOf
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module
import postDetails.data.PostDetailsRepositoryImpl
import postDetails.data.PostDetailsServiceImpl
import postDetails.domain.PostDetailsRepository
import postDetails.domain.PostDetailsService
import postDetails.presentation.PostDetailsState
import postDetails.presentation.PostDetailsViewModel

val postDetailsModule: Module = module {
    viewModelOf(::PostDetailsViewModel)
    factoryOf(::PostDetailsRepositoryImpl) { bind<PostDetailsRepository>() }
    factoryOf(::PostDetailsServiceImpl) { bind<PostDetailsService>() }
    factory { PostDetailsState() }
}
