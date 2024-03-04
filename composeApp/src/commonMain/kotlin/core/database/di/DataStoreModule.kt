package core.database.di

import core.database.DataStorePreferencesProvider
import core.database.DataStorePreferencesProviderImpl
import org.koin.dsl.module

val dataStoreModule = module {

    single<DataStorePreferencesProvider> {
        DataStorePreferencesProviderImpl()
    }

    single { get<DataStorePreferencesProvider>().provideDataStore() }
}
