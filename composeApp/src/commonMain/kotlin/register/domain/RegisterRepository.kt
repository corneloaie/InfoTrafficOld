package register.domain

import pro.respawn.apiresult.ApiResult
import register.data.model.RegisterAuthResponse

interface RegisterRepository {
    suspend fun register(email: String, password: String): ApiResult<RegisterAuthResponse>

    suspend fun validateRegistration(email: String, code: String) : ApiResult<Unit>
}