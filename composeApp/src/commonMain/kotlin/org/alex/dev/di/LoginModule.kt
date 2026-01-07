package org.alex.dev.di

import com.alex.dev.exampleuno.data.network.FakeAuthApi
import com.alex.dev.exampleuno.domain.repository.AuthRepositoryImpl
import com.alex.dev.exampleuno.domain.usecase.LoginUseCase

/**
 * @Author: Alejandro Ambrosio
 * @Date: 06/01/26
 * @modificationDate: 06/01/26
 * @Description:
 */

// shared/commonMain/di/LoginModule.kt
class LoginModule {

    private val api = FakeAuthApi()
    private val repository = AuthRepositoryImpl(api)

    fun loginUseCase(): LoginUseCase {
        return LoginUseCase(repository)
    }
}