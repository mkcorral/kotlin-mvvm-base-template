package com.mkcorral.network.model.user

data class User(
    val id: Int,
    val displayName: String,
    val email: String,
)

fun UserResponse.toDomainModel(): User =
    User(
        id = this.id,
        displayName = this.name,
        email = this.email,
    )
