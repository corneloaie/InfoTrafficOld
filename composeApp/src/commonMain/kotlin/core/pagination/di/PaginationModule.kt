package core.pagination.di


import core.pagination.PaginationManager
import core.pagination.PaginationManagerImpl
import org.koin.dsl.module

val paginationModule = module {
    single<PaginationManager> {
        PaginationManagerImpl()
    }
}