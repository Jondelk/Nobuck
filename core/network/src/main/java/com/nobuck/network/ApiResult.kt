package com.nobuck.network

sealed interface ApiResult<out T> {
    data class Ok<T>(val value: T) : ApiResult<T>
    data class Failure(val code: Int, val message: String) : ApiResult<Nothing>
}
