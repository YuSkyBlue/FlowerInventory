package com.flower.inventory.core.network

import io.ktor.client.HttpClient
import kotlinx.serialization.json.Json

expect fun createPlatformHttpClient(json: Json): HttpClient
