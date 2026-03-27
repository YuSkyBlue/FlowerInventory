package com.flower.inventory.core.network

import io.ktor.client.call.body
import io.ktor.client.plugins.ClientRequestException
import io.ktor.client.plugins.ServerResponseException
import io.ktor.client.request.get
import io.ktor.client.request.header
import io.ktor.client.request.parameter
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import io.ktor.http.ContentType
import io.ktor.http.HttpHeaders
import kotlinx.serialization.json.Json

class FlowerApiClient(
    initialBaseUrl: String = PlatformBaseUrl.defaultBaseUrl,
) {
    private val json = Json {
        ignoreUnknownKeys = true
        explicitNulls = false
        prettyPrint = false
        encodeDefaults = true
    }

    @PublishedApi internal val client = createPlatformHttpClient(json)

    var baseUrl: String = initialBaseUrl
        private set

    fun updateBaseUrl(newBaseUrl: String) {
        baseUrl = newBaseUrl.trim().removeSuffix("/")
    }

    suspend inline fun <reified T> get(
        path: String,
        query: Map<String, String?> = emptyMap(),
    ): NetworkResult<T> = safeCall {
        client.get(url(path)) {
            query.forEach { (key, value) ->
                if (!value.isNullOrBlank()) parameter(key, value)
            }
        }.body<T>()
    }

    suspend inline fun <reified T, reified B> post(
        path: String,
        body: B,
    ): NetworkResult<T> = safeCall {
        client.post(url(path)) {
            header(HttpHeaders.ContentType, ContentType.Application.Json.toString())
            setBody(body)
        }.body<T>()
    }

    suspend inline fun <reified B> postUnit(path: String, body: B): NetworkResult<Unit> = safeCall {
        client.post(url(path)) {
            header(HttpHeaders.ContentType, ContentType.Application.Json.toString())
            setBody(body)
        }
    }

    @PublishedApi internal fun url(path: String): String = "$baseUrl${path.ensureLeadingSlash()}"

    private fun String.ensureLeadingSlash(): String = if (startsWith('/')) this else "/$this"

    @PublishedApi internal suspend inline fun <reified T> safeCall(block: suspend () -> T): NetworkResult<T> = try {
        NetworkResult.Success(block())
    } catch (e: ClientRequestException) {
        NetworkResult.Failure(
            message = e.message,
            statusCode = e.response.status.value,
        )
    } catch (e: ServerResponseException) {
        NetworkResult.Failure(
            message = e.message,
            statusCode = e.response.status.value,
        )
    } catch (e: Throwable) {
        val status = (e as? io.ktor.client.plugins.ResponseException)?.response?.status?.value
        NetworkResult.Failure(message = e.message ?: "Unknown network error", statusCode = status)
    }
}
