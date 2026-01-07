package org.alex.dev.feature.login

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

/**
 * @Author: Alejandro Ambrosio
 * @Date: 06/01/26
 * @modificationDate: 06/01/26
 * @Description:
 */

@Composable
fun LoginScreen(onLoginOk: () -> Unit) {
    val vm = remember { LoginViewModel(LoginModule().loginUseCase()) }
    val state by vm.state.collectAsState()

    var email by remember { mutableStateOf("test@test.com") }
    var pass by remember { mutableStateOf("1234") }

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,
        modifier = Modifier.padding(16.dp)
    ) {
        OutlinedTextField(email, { email = it }, label = { Text("Email") })
        OutlinedTextField(pass, { pass = it }, label = { Text("Password") })

        Button(onClick = {
            CoroutineScope(Dispatchers.Main).launch {
                vm.login(email, pass)
            }
        }) { Text("Entrar") }

        when (state) {
            LoginUiState.Idle -> {}
            LoginUiState.Loading -> CircularProgressIndicator()
            is LoginUiState.Error -> Text("❌ ${(state as LoginUiState.Error).message}")
            LoginUiState.Success -> {
                LaunchedEffect(Unit) { onLoginOk() }
                Text("✅ Autenticado")
            }
        }
    }
}