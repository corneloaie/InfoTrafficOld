package register.data

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import core.database.USER_TOKEN
import pro.respawn.apiresult.ApiResult
import pro.respawn.apiresult.onSuccess
import register.data.model.RegisterAuthResponse
import register.domain.RegisterRepository
import register.domain.RegisterService

class RegisterRepositoryImpl(
    private val api: RegisterService,
    private val dataStore: DataStore<Preferences>
) : RegisterRepository {
    override suspend fun register(
        email: String,
        password: String
    ): ApiResult<RegisterAuthResponse> =
        api.register(email = email, password = password)
            .onSuccess { authResponse ->
                dataStore.edit {
                    authResponse.token?.let { token ->
                        it[USER_TOKEN] = token
                    }
                }
            }

    override suspend fun validateRegistration(
        email: String,
        code: String
    ): ApiResult<Unit> =
        api.validateRegistration(email = email, code = code)
}