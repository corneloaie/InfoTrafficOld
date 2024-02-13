package com.wheelmonkeys.rotrafic.login.domain

import com.wheelmonkeys.rotrafic.login.domain.model.AuthResponse
import com.wheelmonkeys.rotrafic.login.domain.model.UserCredentials
import pro.respawn.apiresult.ApiResult

interface LoginRepository {
    suspend fun loginUser(userCredentials: UserCredentials) : ApiResult<AuthResponse>
}
