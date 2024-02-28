package com.wheelmonkeys.rotrafic.splash.data

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import com.wheelmonkeys.rotrafic.core.database.USER_TOKEN
import com.wheelmonkeys.rotrafic.splash.domain.SplashRepository
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map
import pro.respawn.apiresult.ApiResult

class SplashRepositoryImpl(private val dataStore: DataStore<Preferences>) : SplashRepository {
    override suspend fun getToken(): ApiResult<String?> = ApiResult {
        dataStore.data.map { preferences ->
            preferences[USER_TOKEN]
        }.first()
    }
}