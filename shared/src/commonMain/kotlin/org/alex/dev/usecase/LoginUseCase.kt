package org.alex.dev.usecase

import org.alex.dev.domain.model.LoginRequest
import org.alex.dev.domain.model.LoginResult
import org.alex.dev.domain.repository.AuthRepository

/**
 * @Author: Alejandro Ambrosio
 * @Date: 06/01/26
 * @modificationDate: 06/01/26
 * @Description:
 */
class LoginUseCase(private val repository: AuthRepository) {

    suspend operator fun invoke(
        email: String,
        password: String
    ): LoginResult {

        if (email.isBlank() || password.isBlank()) {
            return LoginResult.Error("Campos vacíos")
        }

        return repository.login(
            LoginRequest(email, password)
        )
    }
}