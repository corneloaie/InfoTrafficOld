package com.wheelmonkeys.rotrafic.auth.domain

import com.wheelmonkeys.rotrafic.auth.domain.model.UserCredentials
import com.wheelmonkeys.rotrafic.auth.domain.model.UserToken
import pro.respawn.apiresult.ApiResult

interface AuthService {
    suspend fun loginUser(userCredentials: UserCredentials): ApiResult<UserToken?>
}
