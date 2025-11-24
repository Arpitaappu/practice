package com.example.practice.di

import android.content.Context
import android.content.SharedPreferences
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent


@Module
@InstallIn(SingletonComponent::class)
object SharedPreferenceModule {

    @Provides
    fun provideSharedPrefObj(@ApplicationContext context: Context): SharedPreferences {
        return context.getSharedPreferences("TripWale", Context.MODE_PRIVATE)
    }
}