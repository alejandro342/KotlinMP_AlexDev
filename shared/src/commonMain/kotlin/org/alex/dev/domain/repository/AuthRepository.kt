package org.alex.dev.domain.repository

import org.alex.dev.domain.model.LoginRequest
import org.alex.dev.domain.model.LoginResult


/**
 * @Author: Alejandro Ambrosio
 * @Date: 06/01/26
 * @modificationDate: 06/01/26
 * @Description:
 */
interface AuthRepository {
    suspend fun login(request: LoginRequest): LoginResult
}