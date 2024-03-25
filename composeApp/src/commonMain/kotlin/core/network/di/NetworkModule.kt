package core.network.di

import io.github.aakira.napier.Napier
import io.ktor.client.HttpClient
import io.ktor.client.plugins.cache.HttpCache
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.plugins.logging.LogLevel
import io.ktor.client.plugins.logging.Logger
import io.ktor.client.plugins.logging.Logging
import io.ktor.serialization.kotlinx.json.json
import kotlinx.serialization.json.Json
import org.koin.dsl.module

/**
 * Object 'networkModule' is a Koin module, which provides a singleton instance of HttpClient.
 *
 * HttpClient has three main plugins installed: ContentNegotiation, HttpCache and Logging.
 *
 * ContentNegotiation is used for converting HTTP bodies between various formats such as JSON.
 * In this case, it is configured to handle JSON with specific settings: pretty printing of JSON is enabled,
 * keys that are present in the JSON but not in the Kotlin data class will be ignored, and the parser will
 * be more forgiving of unusual JSON inputs.
 *
 * HttpCache provides cache control support.
 *
 * Logging plugin allows the traffic logging. The logger used here is an object of Logger interface,
 * which uses 'Napier' as its logging library and logs all log levels.
 */

val networkModule = module {
    single {
        HttpClient {
            install(ContentNegotiation) {
                json(
                    json = Json {
                        prettyPrint = true
                        ignoreUnknownKeys = true
                        isLenient = true
                    }
                )
            }

            install(HttpCache)

            install(Logging) {
                logger = object : Logger {
                    override fun log(message: String) {
                        Napier.d(message = message)
                    }
                }
                level = LogLevel.ALL
            }
        }
    }
}
