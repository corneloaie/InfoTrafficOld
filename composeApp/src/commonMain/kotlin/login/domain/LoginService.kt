package login.domain

import login.data.model.LoginAuthResponse
import login.domain.model.LoginUserCredentials
import pro.respawn.apiresult.ApiResult

interface LoginService {
    suspend fun loginUser(loginUserCredentials: LoginUserCredentials): ApiResult<LoginAuthResponse>
}
