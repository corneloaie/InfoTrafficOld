package com.wheelmonkeys.rotrafic.auth.domain

import com.wheelmonkeys.rotrafic.auth.domain.model.UserCredentials

interface LoginRepository {
    suspend fun loginUser(userCredentials: UserCredentials)
}
