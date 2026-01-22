package login.data

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import core.database.USER_TOKEN
import login.domain.LoginRepository
import login.domain.LoginService
import login.data.model.LoginAuthResponse
import login.domain.model.LoginUserCredentials
import pro.respawn.apiresult.ApiResult
import pro.respawn.apiresult.onSuccess

class LoginRepositoryImpl(
    private val api: LoginService,
    private val dataStore: DataStore<Preferences>
) : LoginRepository {

    override suspend fun loginUser(loginUserCredentials: LoginUserCredentials): ApiResult<LoginAuthResponse> =
        api.loginUser(loginUserCredentials)
            .onSuccess { authResponse ->
                dataStore.edit {
                    authResponse.token?.let { token ->
                        it[USER_TOKEN] = token
                    }
                }
            }
}
