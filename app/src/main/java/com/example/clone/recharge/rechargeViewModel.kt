package com.example.clone.recharge
import androidx.lifecycle.ViewModel
import com.example.clone.model.User
import com.google.firebase.database.FirebaseDatabase

class RechargeViewModel : ViewModel() {

    private val CODIGO_VALIDO = "123456"

    private val database =
        FirebaseDatabase.getInstance()
            .getReference("users")

    fun recargar(
        user: User?,
        monto: Int,
        codigo: String,
        onResult: (Boolean, String) -> Unit
    ) {

        if(user == null){
            onResult(false, "Usuario inválido")
            return
        }

        if(monto <= 0){
            onResult(false, "Monto inválido")
            return
        }

        if(codigo != CODIGO_VALIDO){
            onResult(false, "Código incorrecto")
            return
        }

        database.get().addOnSuccessListener { snapshot ->

            snapshot.children.forEach { userSnapshot ->

                val username =
                    userSnapshot.child("username")
                        .value.toString()

                if(username == user.username){

                    val nuevoSaldo =
                        user.saldo + monto

                    userSnapshot.ref
                        .child("saldo")
                        .setValue(nuevoSaldo)

                    user.saldo = nuevoSaldo

                    onResult(
                        true,
                        "Recarga exitosa"
                    )

                    return@addOnSuccessListener
                }
            }

            onResult(false, "Usuario no encontrado")
        }
    }
}