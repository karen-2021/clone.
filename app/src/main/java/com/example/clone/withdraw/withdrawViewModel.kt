package com.example.clone.withdraw
import androidx.lifecycle.ViewModel
import com.example.clone.model.User
import com.google.firebase.database.FirebaseDatabase

class WithdrawViewModel : ViewModel() {

    private val database =
        FirebaseDatabase.getInstance()
            .getReference("users")

    fun retirar(
        user: User?,
        monto: Int,
        onResult: (Boolean, String) -> Unit
    ) {

        if (user == null) {
            onResult(false, "Usuario inválido")
            return
        }

        if (monto <= 0) {
            onResult(false, "Monto inválido")
            return
        }

        if (user.saldo < monto) {
            onResult(false, "Saldo insuficiente")
            return
        }

        database.get().addOnSuccessListener { snapshot ->

            snapshot.children.forEach { userSnapshot ->

                val username =
                    userSnapshot.child("username")
                        .value.toString()

                if (username == user.username) {

                    val nuevoSaldo =
                        user.saldo - monto

                    userSnapshot.ref
                        .child("saldo")
                        .setValue(nuevoSaldo)

                    // Actualizar objeto local
                    user.saldo = nuevoSaldo

                    onResult(
                        true,
                        "Has retirado $$monto"
                    )

                    return@addOnSuccessListener
                }
            }

            onResult(false, "Usuario no encontrado")
        }
    }
}