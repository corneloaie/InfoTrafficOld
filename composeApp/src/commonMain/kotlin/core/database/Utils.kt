package core.database

import core.database.model.JWT
import kotlinx.serialization.json.Json
import okio.internal.commonToUtf8String
import kotlin.io.encoding.Base64
import kotlin.io.encoding.ExperimentalEncodingApi

/**
 * This extension function `extractJWT` is defined for the String class. It is used for extracting and decoding JWT (JSON Web Token) from a String.
 *
 * The method is tagged with `@OptIn(ExperimentalEncodingApi::class)` to show that the code uses an experimental feature of the Kotlin language.
 *
 * It first splits the input String by "." and decodes the second part (index 1) from Base64.
 * The Base64 decoded segment is then decoded into UTF-8 format.
 * Finally, the function decodes the UTF-8 String into JWT object using `Json.decodeFromString<JWT>`.
 *
 * @return JWT object decoded from the input String.
 *
 * @throws IllegalArgumentException if the input string does not represent valid JWT.
 */
@OptIn(ExperimentalEncodingApi::class)
fun String.extractJWT(): JWT {
    val decodedPayload =
        Base64.withPadding(Base64.PaddingOption.ABSENT_OPTIONAL).decode(split(".")[1]).commonToUtf8String()
    val jwt = Json.decodeFromString<JWT>(decodedPayload)
    return jwt
}
