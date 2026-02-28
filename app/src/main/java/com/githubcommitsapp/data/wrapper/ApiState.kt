package com.githubcommitsapp.data.wrapper

sealed interface ApiState<out T> {
    data object Loading : ApiState<Nothing>
    data class Success<out D>(val data: D) : ApiState<D>
    data class Error(val message: String) : ApiState<Nothing>
}
