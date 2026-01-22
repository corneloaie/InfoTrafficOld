package core.pagination.di


import core.pagination.PaginationManager
import core.pagination.PaginationManagerImpl
import org.koin.core.module.dsl.bind
import org.koin.core.module.dsl.factoryOf
import org.koin.dsl.module

val paginationModule = module {
    factoryOf(::PaginationManagerImpl) { bind<PaginationManager>() }
}