package postDetails.data.di

import postDetails.presentation.PostDetailsState
import org.koin.core.module.Module
import org.koin.core.module.dsl.bind
import org.koin.core.module.dsl.factoryOf
import org.koin.core.module.dsl.singleOf
import org.koin.dsl.module
import postDetails.presentation.PostDetailsViewModel
import org.koin.core.module.dsl.viewModelOf
import postDetails.data.PostDetailsCommentsPagingSource
import postDetails.data.PostDetailsRepositoryImpl
import postDetails.data.PostDetailsServiceImpl
import postDetails.domain.PostDetailsRepository
import postDetails.domain.PostDetailsService

val postDetailsModule: Module = module {
    viewModelOf(::PostDetailsViewModel)
    factoryOf(::PostDetailsRepositoryImpl) { bind<PostDetailsRepository>() }
    factoryOf(::PostDetailsServiceImpl) { bind<PostDetailsService>() }
    factory { PostDetailsState() }
    factory { PostDetailsCommentsPagingSource(get()) }
}
