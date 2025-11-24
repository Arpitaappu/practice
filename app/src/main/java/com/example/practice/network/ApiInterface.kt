package com.example.practice.network

import com.example.practice.ui.model.LoginResponse
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST

interface ApiInterface {

    @GET("todos")
    suspend fun callLoginAPI(
    ): LoginResponse

}