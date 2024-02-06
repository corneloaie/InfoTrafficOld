package com.wheelmonkeys.rotrafic.auth.domain

import com.wheelmonkeys.rotrafic.auth.domain.model.AuthResponse
import com.wheelmonkeys.rotrafic.auth.domain.model.UserCredentials
import pro.respawn.apiresult.ApiResult

interface AuthService {
    suspend fun loginUser(userCredentials: UserCredentials): ApiResult<AuthResponse>
}
