package org.alex.dev.domain.model


data class UserSession(
    val token: String,
    val userId: String
    )
