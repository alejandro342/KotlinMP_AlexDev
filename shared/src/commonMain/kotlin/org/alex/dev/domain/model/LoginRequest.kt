package org.alex.dev.domain.model

data class LoginRequest(
    val email: String,
    val password: String
)