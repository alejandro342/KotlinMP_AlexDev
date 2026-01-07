package org.alex.dev.data.network

import org.alex.dev.domain.model.UserSession


/**
 * @Author: Alejandro Ambrosio
 * @Date: 06/01/26
 * @modificationDate: 06/01/26
 * @Description:
 */
interface AuthApi {

    suspend fun login(
        email: String,
        password: String
    ): UserSession
}