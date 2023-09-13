package com.wheelmonkeys.rotrafic.login.domain

import com.wheelmonkeys.rotrafic.login.domain.model.UserCredentials

interface LoginRepository {
    suspend fun loginUser(userCredentials: UserCredentials)
}