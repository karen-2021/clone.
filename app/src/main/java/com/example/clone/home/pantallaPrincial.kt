package com.example.clone.home

import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.clone.login.LoginViewModel
import com.example.clone.model.User
import com.example.clone.ui.theme.Background
import com.example.clone.ui.theme.PurplePrimary
import com.example.clone.ui.theme.Surface
import com.example.clone.ui.theme.TextOnPrimary
import com.example.clone.ui.theme.TextPrimary
import com.example.clone.ui.theme.TextSecondary

@Composable
fun PantallaPrincipal(

    user: User?,
    viewModel: LoginViewModel = viewModel(),

    onTransferirClick: () -> Unit,
    onRecargaClick: () -> Unit,
    onRetirarClick: () -> Unit,
    onActualizarClick: () -> Unit

) {
    val context = LocalContext.current

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Background)
            .padding(20.dp)
    ) {

        // HEADER
        Text(
            text = "Hola ${user?.username}",
            style = MaterialTheme.typography.headlineMedium,
            color = TextPrimary
        )

        Text(
            text = "Bienvenido a tu Nequi Clone",
            style = MaterialTheme.typography.bodyMedium,
            color = TextSecondary
        )

        Spacer(modifier = Modifier.height(20.dp))

        // SALDO
        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(
                containerColor = PurplePrimary
            ),
            shape = RoundedCornerShape(24.dp),
            elevation = CardDefaults.cardElevation(
                defaultElevation = 8.dp
            )
        ) {

            Column(
                modifier = Modifier.padding(24.dp)
            ) {

                Text(
                    text = "Saldo disponible",
                    style = MaterialTheme.typography.bodyMedium,
                    color = TextOnPrimary
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = "$ ${user?.saldo}",
                    style = MaterialTheme.typography.headlineLarge,
                    color = TextOnPrimary
                )
                Button(
                    onClick = {

                        onActualizarClick()

                    }
                ) {

                    Text("Actualizar saldo")
                }
            }
        }

        Spacer(modifier = Modifier.height(30.dp))

        // ACCIONES
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {

            BotonAccion(

                texto = "Enviar",

                onClick = {

                    onTransferirClick()
                }
            )

            BotonAccion(

                texto = "Recargar",

                onClick = {
                    onRecargaClick()
                }
            )

            BotonAccion(

                texto = "Retirar",

                onClick = {
                    onRetirarClick()

                }
            )
        }

        Spacer(modifier = Modifier.height(30.dp))

        // OPCIONES
        Text(
            text = "Otras opciones",
            style = MaterialTheme.typography.titleLarge,
            color = TextPrimary
        )

        Spacer(modifier = Modifier.height(12.dp))

        OpcionItem("Ver movimientos")
        OpcionItem("Pagar servicios")
        OpcionItem("Transferencias")
    }
}

@Composable
fun BotonAccion(

    texto: String,

    onClick: () -> Unit

) {

    Card(

        onClick = {

            onClick()
        },

        shape = RoundedCornerShape(16.dp),

        colors = CardDefaults.cardColors(
            containerColor = Surface
        ),

        elevation = CardDefaults.cardElevation(4.dp),

        modifier = Modifier.size(90.dp)
    ) {

        Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier.fillMaxSize()
        ) {

            Text(
                text = texto,
                style = MaterialTheme.typography.labelLarge,
                color = PurplePrimary
            )
        }
    }
}

@Composable
fun OpcionItem(texto: String) {

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 6.dp),

        shape = RoundedCornerShape(16.dp),

        colors = CardDefaults.cardColors(
            containerColor = Surface
        ),

        elevation = CardDefaults.cardElevation(2.dp)
    ) {

        Text(
            text = texto,

            modifier = Modifier.padding(16.dp),

            style = MaterialTheme.typography.bodyLarge,

            color = TextPrimary
        )
    }
}