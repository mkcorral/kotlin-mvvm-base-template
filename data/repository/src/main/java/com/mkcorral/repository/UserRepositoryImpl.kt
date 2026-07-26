package com.mkcorral.repository

import com.mkcorral.network.api.UserApi
import com.mkcorral.network.model.user.User
import com.mkcorral.network.model.user.toDomainModel
import javax.inject.Inject

class UserRepositoryImpl
    @Inject
    constructor(
        private val apiService: UserApi,
    ) : UserRepository {
        override suspend fun getUser(id: Int): User = apiService.getUser(id).toDomainModel()
    }
