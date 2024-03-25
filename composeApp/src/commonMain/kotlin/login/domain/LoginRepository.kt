package login.domain

import login.data.model.AuthResponse
import login.domain.model.UserCredentials
import pro.respawn.apiresult.ApiResult

interface LoginRepository {
    suspend fun loginUser(userCredentials: UserCredentials): ApiResult<AuthResponse>
}
