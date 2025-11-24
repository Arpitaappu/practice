package com.example.practice.di

import com.example.practice.network.ApiInterface
import com.google.gson.GsonBuilder
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import java.util.concurrent.TimeUnit

@Module
@InstallIn(SingletonComponent::class)
object RetrofitModule {
    // @Provides
    // fun provideBaseUrl() = "https://qfxdr1xxqi.execute-api.us-east-1.amazonaws.com/"
    // "https://2pc0ql7qqi.execute-api.us-east-1.amazonaws.com/Prod/login"
    private val loggingInterceptor = HttpLoggingInterceptor().apply {
      level = HttpLoggingInterceptor.Level.BODY
    }

    var client: OkHttpClient = OkHttpClient.Builder().addInterceptor(loggingInterceptor)
        .connectTimeout(60, TimeUnit.SECONDS).writeTimeout(60, TimeUnit.SECONDS)
        .readTimeout(60, TimeUnit.SECONDS).build()

    var gson = GsonBuilder()
        .setLenient()
        .create()


    @Provides
    fun provideApiService(): ApiInterface =
        Retrofit.Builder().baseUrl("https://dummyjson.com/").client(client)
            .addConverterFactory(GsonConverterFactory.create(gson)).build()
            .create(ApiInterface::class.java)

}
