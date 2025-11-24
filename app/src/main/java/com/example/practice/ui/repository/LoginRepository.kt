package com.example.practice.ui.repository

import android.util.Log
import com.example.practice.network.ApiInterface
import com.example.practice.ui.model.LoginResponse
import com.example.practice.utils.ApiResponseCallback
import com.example.practice.utils.getServerError
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOn
import retrofit2.HttpException
import javax.inject.Inject

class LoginRepository @Inject constructor(private val apiInterface: ApiInterface) {
    fun callLoginApi(): Flow<ApiResponseCallback<LoginResponse>> =
        flow {
//            Log.d("Anchal", "callLoginApi: Repository " + hashMap)
            emit(ApiResponseCallback.Loading())
            emit(
                ApiResponseCallback.success(
                    apiInterface.callLoginAPI(

                    )
                )
            )
        }.catch { e ->
            val errorMessage = when (e) {
                is HttpException -> {
                    getServerError(e.code(), e.response()?.errorBody())
                }

                else -> "Failed: ${e.message}"
            }
            emit(ApiResponseCallback.failed(errorMessage.toString()))

        }.flowOn(Dispatchers.IO)

}