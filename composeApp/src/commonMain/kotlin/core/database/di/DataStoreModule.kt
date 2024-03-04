package core.database.di

import core.database.DataStorePreferencesProvider
import core.database.DataStorePreferencesProviderImpl
import core.database.dataStorePathModule
import org.koin.dsl.module

val dataStoreModule = module {
    includes(dataStorePathModule)

    single<DataStorePreferencesProvider> {
        DataStorePreferencesProviderImpl(path = get())
    }

    single { get<DataStorePreferencesProvider>().provideDataStore() }
}
