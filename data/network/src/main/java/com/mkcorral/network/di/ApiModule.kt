package com.mkcorral.network.di

import com.mkcorral.network.api.UserApi
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import retrofit2.Retrofit
import javax.inject.Singleton

@[Module InstallIn(SingletonComponent::class)]
object ApiModule {
    @[Provides Singleton]
    fun provideApiService(retrofit: Retrofit): UserApi = retrofit.create(UserApi::class.java)
}
