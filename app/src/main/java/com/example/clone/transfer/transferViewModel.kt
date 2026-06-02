package com.example.clone.transfer
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import com.example.clone.model.User
import com.google.firebase.database.DatabaseReference
import com.google.firebase.database.FirebaseDatabase
import kotlin.text.get


class TransferViewModel : ViewModel() {
    private lateinit var database: DatabaseReference

    init {
        database = FirebaseDatabase
            .getInstance()
            .getReference("users")
    }
    fun transferir(
        emisor: User,
        receptorUsername: String,
        monto: Int,
        onResult: (Boolean) -> Unit
    ) {

        if (monto <= 0) {
            onResult(false)
            return
        }

        if (emisor.saldo < monto) {
            onResult(false)
            return
        }

        if (
            receptorUsername.equals(
                emisor.username,
                ignoreCase = true
            )
        ) {

            onResult(false)
            return
        }



        database.get().addOnSuccessListener { snapshot ->

            var receptorKey: String? = null
            var saldoReceptor = 0

            for(userSnapshot in snapshot.children){

                val username =
                    userSnapshot.child("username")
                        .value.toString()

                if(username == receptorUsername){

                    receptorKey = userSnapshot.key

                    saldoReceptor =
                        userSnapshot.child("saldo")
                            .value.toString()
                            .toInt()
                }
            }

            if(receptorKey != null){

                val nuevoSaldoEmisor =
                    emisor.saldo - monto

                val nuevoSaldoReceptor =
                    saldoReceptor + monto

                // Actualizar objeto local
                emisor.saldo = nuevoSaldoEmisor

                // actualizar emisor en Firebase
                snapshot.children.forEach { userSnapshot ->

                    val username =
                        userSnapshot.child("username")
                            .value.toString()

                    if(username == emisor.username){

                        userSnapshot.ref
                            .child("saldo")
                            .setValue(nuevoSaldoEmisor)
                    }
                }

                // actualizar receptor en Firebase
                database.child(receptorKey)
                    .child("saldo")
                    .setValue(nuevoSaldoReceptor)

                onResult(true)

            } else {

                onResult(false)
            }
        }
    }
}
