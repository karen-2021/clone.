package com.example.clone.login

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import com.example.clone.model.User
import com.google.firebase.database.DatabaseReference
import com.google.firebase.database.FirebaseDatabase

class LoginViewModel : ViewModel() {

    var usuario = mutableStateOf("")
    var password = mutableStateOf("")

    private lateinit var database: DatabaseReference

    init {
        database = FirebaseDatabase
            .getInstance()
            .getReference("users")
    }

    fun onLoginClick(
        onResult: (Boolean, User?) -> Unit
    ) {

        if (
            usuario.value.isEmpty() ||
            password.value.isEmpty()
        ) {

            onResult(false, null)
            return
        }

        database.get().addOnSuccessListener { snapshot ->

            var loginExitoso = false

            for (userSnapshot in snapshot.children) {

                val dbUsername =
                    userSnapshot.child("username")
                        .value.toString()

                val dbPassword =
                    userSnapshot.child("password")
                        .value.toString()

                val dbSaldo =
                    userSnapshot.child("saldo")
                        .value.toString()

                if (
                    dbUsername == usuario.value &&
                    dbPassword == password.value
                ) {

                    loginExitoso = true

                    val user = User(
                        username = dbUsername,
                        password = dbPassword,
                        saldo = dbSaldo.toInt()
                    )

                    onResult(true, user)

                    break
                }
            }

            if (!loginExitoso) {
                onResult(false, null)
            }

        }.addOnFailureListener {

            onResult(false, null)
        }
    }
    fun actualizarSaldo(
        user: User,
        onResult: (Boolean) -> Unit
    ) {

        database.get().addOnSuccessListener { snapshot ->

            for (userSnapshot in snapshot.children) {

                val dbUsername =
                    userSnapshot.child("username")
                        .value.toString()

                if (dbUsername == user.username) {

                    val saldoActualizado =
                        userSnapshot.child("saldo")
                            .value.toString()
                            .toInt()

                    // Actualiza el objeto que ya tienes en memoria
                    user.saldo = saldoActualizado

                    onResult(true)

                    return@addOnSuccessListener
                }
            }

            onResult(false)

        }.addOnFailureListener {

            onResult(false)
        }
    }
}