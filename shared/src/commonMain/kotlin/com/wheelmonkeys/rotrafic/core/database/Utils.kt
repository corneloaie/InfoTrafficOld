package com.wheelmonkeys.rotrafic.core.database

import com.wheelmonkeys.rotrafic.core.database.model.JWT
import kotlinx.serialization.json.Json
import okio.internal.commonToUtf8String
import kotlin.io.encoding.Base64
import kotlin.io.encoding.ExperimentalEncodingApi

@OptIn(ExperimentalEncodingApi::class)
fun String.extractJWT(): JWT {
    val decodedPayload = Base64.decode(split(".")[1]).commonToUtf8String()
    val jwt = Json.decodeFromString<JWT>(decodedPayload)
    return jwt
}
