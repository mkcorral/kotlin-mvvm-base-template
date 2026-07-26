package com.mkcorral.repository

import com.mkcorral.network.model.user.User

interface UserRepository {
    suspend fun getUser(id: Int): User
}
