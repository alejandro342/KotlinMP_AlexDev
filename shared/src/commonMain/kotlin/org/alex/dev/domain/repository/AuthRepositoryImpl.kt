package org.alex.dev.domain.repository

import org.alex.dev.data.network.AuthApi
import org.alex.dev.domain.model.LoginRequest
import org.alex.dev.domain.model.LoginResult


/**
 * @Author: Alejandro Ambrosio
 * @Date: 06/01/26
 * @modificationDate: 06/01/26
 * @Description:
 */

// data/repository/AuthRepositoryImpl.kt
class AuthRepositoryImpl(
    private val api: AuthApi
) : AuthRepository {

    override suspend fun login(
        request: LoginRequest
    ): LoginResult {
        return try {
            val session = api.login(
                request.email,
                request.password
            )
            LoginResult.Success(session)
        } catch (e: Exception) {
            LoginResult.Error(
                message = e.message ?: "Error desconocido"
            )
        }
    }
}
