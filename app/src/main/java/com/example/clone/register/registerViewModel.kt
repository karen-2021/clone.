package com.example.clone.register

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import com.example.clone.model.User
import com.google.firebase.database.DatabaseReference
import com.google.firebase.database.FirebaseDatabase

class RegisterViewModel : ViewModel() {

    var usuario = mutableStateOf("")
    var password = mutableStateOf("")

    private lateinit var database: DatabaseReference

    fun registrarUsuario(
        onResult: (Boolean) -> Unit
    ) {

        if (
            usuario.value.isBlank() ||
            password.value.isBlank()
        ) {
            onResult(false)
            return
        }

        database = FirebaseDatabase
            .getInstance()
            .getReference("users")

        database.get().addOnSuccessListener { snapshot ->

            var usuarioExiste = false

            for (userSnapshot in snapshot.children) {

                val usernameDB =
                    userSnapshot.child("username")
                        .value.toString()

                if (
                    usernameDB.equals(
                        usuario.value,
                        ignoreCase = true
                    )
                ) {

                    usuarioExiste = true
                    break
                }
            }

            if (usuarioExiste) {

                onResult(false)

            } else {

                val userId = database.push().key!!

                val nuevoUsuario = User(
                    username = usuario.value,
                    password = password.value,
                    saldo = 0
                )

                database.child(userId)
                    .setValue(nuevoUsuario)
                    .addOnSuccessListener {
                        onResult(true)
                    }
                    .addOnFailureListener {
                        onResult(false)
                    }
            }
        }.addOnFailureListener {

            onResult(false)
        }
    }
}