package com.githubcommitsapp.core

import com.githubcommitsapp.data.wrapper.ApiState
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.flow
import retrofit2.Response

interface BaseRepository {

    fun <T> safeApiCall(apiCall: suspend () -> Response<T>): Flow<ApiState<T>> {
        return flow {
            emit(ApiState.Loading)
            val response = apiCall()
            if (response.isSuccessful) {
                response.body()?.let { data ->
                    emit(ApiState.Success(data))
                } ?: emit(ApiState.Error("EmptyResponse"))
            }else {
                val errorBody = response.errorBody()?.string()
                emit(ApiState.Error("Some Api Error"))
            }
        }.catch { t ->
            emit(ApiState.Error("Exception: ${t.message}"))
        }
    }

}