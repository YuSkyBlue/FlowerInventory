package com.flower.inventory.core.network

sealed interface NetworkResult<out T> {
    data class Success<T>(val data: T) : NetworkResult<T>
    data class Failure(val message: String, val statusCode: Int? = null) : NetworkResult<Nothing>
}
