package com.alex.dev.exampleuno.data.network

import com.alex.dev.exampleuno.domain.model.UserSession

/**
 * @Author: Alejandro Ambrosio
 * @Date: 06/01/26
 * @modificationDate: 06/01/26
 * @Description:
 */

class FakeAuthApi : AuthApi {

    override suspend fun login(
        email: String,
        password: String
    ): UserSession {
        if (email == "test@test.com" && password == "1234") {
            return UserSession(
                token = "fake_token_abc",
                userId = "user_1"
            )
        } else {
            throw Exception("Credenciales inválidas")
        }
    }
}
