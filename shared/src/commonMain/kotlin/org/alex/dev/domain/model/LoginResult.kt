package org.alex.dev.domain.model


sealed class LoginResult {
    data class Success(val session: UserSession) : LoginResult()
    data class Error(val message: String) : LoginResult()
}
