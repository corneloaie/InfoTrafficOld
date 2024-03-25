package core.database.di


import core.database.DataStorePreferences
import core.database.DataStorePreferencesImpl
import core.database.dataStorePathModule
import org.koin.dsl.module

/**
 * A Koin module named 'dataStoreModule'.
 *
 * This module is responsible for providing the necessary dependencies related to the DataStore functionality in the application
 * The dependencies are provided as single instances (i.e., singleton objects).
 *
 * The module includes:
 * 1. The 'dataStorePathModule', another module that provides the path for the DataStore.
 * 2. An implementation of the 'DataStorePreferences' interface, 'DataStorePreferencesImpl', provided as a single instance.
 *    The 'path' parameter for this instance is retrieved from the previously gotten 'dataStorePathModule'.
 * 3. The DataStore itself, which is provided by calling the 'provideDataStore()' method from 'DataStorePreferencesImpl' single instance.
 *
 * Uses the 'get' function to resolve the required dependencies.
 */
val dataStoreModule = module {
    includes(dataStorePathModule)

    single<DataStorePreferences> {
        DataStorePreferencesImpl(path = get())
    }

    single { get<DataStorePreferences>().provideDataStore() }
}
