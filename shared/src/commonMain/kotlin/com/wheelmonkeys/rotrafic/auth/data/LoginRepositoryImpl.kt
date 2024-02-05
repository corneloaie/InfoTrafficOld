package com.wheelmonkeys.rotrafic.auth.data

import com.wheelmonkeys.rotrafic.auth.domain.AuthService
import com.wheelmonkeys.rotrafic.auth.domain.LoginRepository
import com.wheelmonkeys.rotrafic.auth.domain.model.UserCredentials

class LoginRepositoryImpl(private val api: AuthService): LoginRepository {
    override suspend fun loginUser(userCredentials: UserCredentials) {
        api.loginUser(userCredentials)
    }
}
