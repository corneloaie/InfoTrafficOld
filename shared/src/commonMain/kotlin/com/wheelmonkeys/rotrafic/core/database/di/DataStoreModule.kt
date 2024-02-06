package com.wheelmonkeys.rotrafic.core.database.di

import com.wheelmonkeys.rotrafic.core.database.DataStorePreferencesProvider
import com.wheelmonkeys.rotrafic.core.database.DataStorePreferencesProviderImpl
import com.wheelmonkeys.rotrafic.core.database.dataStorePathModule
import org.koin.dsl.module

val dataStoreModule = module {
    includes(dataStorePathModule)

    single<DataStorePreferencesProvider> {
        DataStorePreferencesProviderImpl(path = get())
    }

    single { get<DataStorePreferencesProvider>().provideDataStore() }
}
