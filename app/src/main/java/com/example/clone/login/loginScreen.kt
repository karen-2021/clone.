package com.example.clone.login

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.text.font.FontWeight
import com.example.clone.model.User
import androidx.navigation.NavController
import androidx.lifecycle.viewmodel.compose.viewModel
@Composable
fun LoginScreen(

    viewModel: LoginViewModel = viewModel(),
    onLoginSuccess: (User?) -> Unit,
    onRegisterClick: () -> Unit
) {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.Center
    ) {

        Text("Login", fontSize = 26.sp, fontWeight = FontWeight.Bold)

        Spacer(modifier = Modifier.height(20.dp))

        TextField(
            value = viewModel.usuario.value,
            onValueChange = { viewModel.usuario.value = it },
            label = { Text("Usuario") }
        )

        TextField(
            value = viewModel.password.value,
            onValueChange = { viewModel.password.value = it },
            label = { Text("Contraseña") }
        )

        Spacer(modifier = Modifier.height(20.dp))

        Button(
            onClick = {
                viewModel.onLoginClick { success, user ->
                    if (success) {

                        onLoginSuccess(user)
                    } else {
                        ""
                    }
                }
            }
        ) {
            Text("Ingresar")
        }

        Spacer(modifier = Modifier.height(12.dp))

        TextButton(
            onClick = {
                onRegisterClick()
            }
        ) {
            Text("No tienes cuenta? Registrate")
        }
    }
}