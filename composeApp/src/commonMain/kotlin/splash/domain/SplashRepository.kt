package splash.domain

import core.base.annotations.Mockable
import pro.respawn.apiresult.ApiResult

@Mockable
interface SplashRepository {
    suspend fun getToken(): ApiResult<String?>
}
