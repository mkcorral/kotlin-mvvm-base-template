package com.mkcorral.network.api

import com.mkcorral.network.model.user.UserResponse
import retrofit2.http.GET
import retrofit2.http.Path

interface UserApi {
    @GET("users/{id}")
    suspend fun getUser(
        @Path("id") id: Int,
    ): UserResponse
}
