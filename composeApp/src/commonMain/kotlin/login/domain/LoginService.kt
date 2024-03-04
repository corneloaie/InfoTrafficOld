package login.domain

import login.domain.model.AuthResponse
import login.domain.model.UserCredentials
import pro.respawn.apiresult.ApiResult

interface LoginService {
    suspend fun loginUser(userCredentials: UserCredentials): ApiResult<AuthResponse>
}
