package com.wheelmonkeys.rotrafic.splash.domain

import pro.respawn.apiresult.ApiResult

interface SplashRepository {
    suspend fun getToken(): ApiResult<String?>
}