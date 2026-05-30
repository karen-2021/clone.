package com.example.clone.transfer

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.text.font.FontWeight
import androidx.lifecycle.viewmodel.compose.viewModel
import android.widget.Toast
import androidx.compose.ui.platform.LocalContext

import com.example.clone.model.User

@Composable
fun TransferenciaScreen(

    user: User?,


    viewModel: TransferViewModel = viewModel(),

    onTransferenciaExitosa: () -> Unit

) {
    val context = LocalContext.current

    var usuarioDestino by remember {
        mutableStateOf("")
    }

    var monto by remember {
        mutableStateOf("")
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),

        verticalArrangement = Arrangement.Center
    ) {

        Text(
            text = "Transferencia",
            fontSize = 26.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(20.dp))

        Text(
            text = "Saldo actual: $ ${user?.saldo}"
        )

        Spacer(modifier = Modifier.height(20.dp))

        TextField(
            value = usuarioDestino,

            onValueChange = {
                usuarioDestino = it
            },

            label = {
                Text("Usuario destino")
            }
        )

        Spacer(modifier = Modifier.height(12.dp))

        TextField(
            value = monto,

            onValueChange = {
                monto = it
            },

            label = {
                Text("Monto")
            }
        )

        Spacer(modifier = Modifier.height(20.dp))

        Button(

            onClick = {

                if (
                    user != null &&
                    monto.isNotEmpty()
                ) {

                    viewModel.transferir(

                        emisor = user,

                        receptorUsername = usuarioDestino,

                        monto = monto.toInt(),

                        onResult = { success ->

                            if(success){
                                Toast.makeText(
                                    context,
                                    "Transferencia exitosa",
                                    Toast.LENGTH_SHORT
                                ).show()

                                onTransferenciaExitosa()
                            } else {
                                Toast.makeText(
                                    context,
                                    "Error en la transferencia",
                                    Toast.LENGTH_SHORT
                                ).show()
                            }
                        }
                    )
                }
            }

        ) {

            Text("Transferir")
        }
    }
}