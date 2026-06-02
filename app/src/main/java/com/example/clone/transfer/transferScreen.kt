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
import androidx.compose.foundation.background
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.ui.Alignment
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext

import com.example.clone.model.User
import com.example.clone.ui.theme.PurplePrimary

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

    val campoColors = OutlinedTextFieldDefaults.colors(
        focusedTextColor = Color.White,
        unfocusedTextColor = Color.White
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF0F172A))
            .padding(24.dp),

        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

        Text(
            text = "Transferir dinero",
            fontSize = 30.sp,
            fontWeight = FontWeight.Bold,
            color = Color.White
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = "Envía dinero a otro usuario",
            fontSize = 16.sp,
            color = Color.LightGray
        )

        Spacer(modifier = Modifier.height(30.dp))

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(
                containerColor = PurplePrimary
            )
        ) {

            Column(
                modifier = Modifier.padding(20.dp)
            ) {

                Text(
                    text = "Saldo disponible",
                    fontSize = 14.sp
                )

                Spacer(modifier = Modifier.height(4.dp))

                Text(
                    text = "$ ${user?.saldo}",
                    fontSize = 28.sp,
                    fontWeight = FontWeight.Bold
                )
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        OutlinedTextField(
            value = usuarioDestino,

            onValueChange = {
                usuarioDestino = it
            },

            label = {
                Text("Usuario destino")
            },

            colors = campoColors,

            modifier = Modifier.fillMaxWidth(),

            shape = RoundedCornerShape(16.dp)
        )

        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            value = monto,

            onValueChange = {
                monto = it
            },

            label = {
                Text("Monto a transferir")
            },

            colors = campoColors,

            modifier = Modifier.fillMaxWidth(),

            shape = RoundedCornerShape(16.dp)
        )

        Spacer(modifier = Modifier.height(30.dp))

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
            },

            modifier = Modifier
                .fillMaxWidth()
                .height(55.dp),

            shape = RoundedCornerShape(16.dp)

        ) {

            Text(
                text = "Transferir",
                fontSize = 18.sp
            )
        }
    }
}