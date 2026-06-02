package com.example.clone.navigation
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import com.example.clone.home.PantallaPrincipal
import com.example.clone.login.LoginScreen
import com.example.clone.login.LoginViewModel
import com.example.clone.model.User
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.rememberNavController
import androidx.navigation.compose.composable
import com.example.clone.recharge.RechargeScreen
import com.example.clone.register.RegisterScreen
import com.example.clone.transfer.TransferenciaScreen
import com.example.clone.withdraw.WithdrawScreen


@Composable
fun AppNavigation() {

    val navController = rememberNavController()

    var usuarioActual by remember {
        mutableStateOf<User?>(null)
    }

    val viewModel: LoginViewModel = viewModel()

    NavHost(
        navController = navController,
        startDestination = "login"
    ) {

        composable("login") {

            LoginScreen(
                viewModel = viewModel,

                onLoginSuccess = { user ->

                    usuarioActual = user

                    navController.navigate("home")
                },
                onRegisterClick = {
                    navController.navigate("register")
                }
            )
        }

        composable("register") {
            RegisterScreen()
        }

        composable("retiro") {
            WithdrawScreen(
                user = usuarioActual,
                onRetiroExitoso = {
                    navController.navigate("home") {
                        popUpTo("home") {
                            inclusive = true
                        }
                    }
                }
            )
        }

        composable("recarga") {
            RechargeScreen(
                user = usuarioActual,
                onRecargaExitosa = {
                    navController.navigate("home") {
                        popUpTo ( "home" ) {
                            inclusive = true
                        }
                    }
                }
            )
        }

        composable("home") {

            PantallaPrincipal(

                user = usuarioActual,

                onTransferirClick = {

                    navController.navigate("transferencia")
                },
                onRecargaClick = {
                    navController.navigate("recarga")
                },

                onRetirarClick = {
                    navController.navigate("retiro")
                },

                onActualizarClick = {
                    usuarioActual?.let { user->
                        viewModel.actualizarSaldo(user) {success ->
                            if (success) {
                                navController.navigate("home") {
                                    popUpTo("home") {
                                        inclusive = true
                                    }
                                }
                            }
                        }
                    }
                }
            )
        }

        composable("transferencia") {

            TransferenciaScreen(

                user = usuarioActual,

                onTransferenciaExitosa = {

                    navController.navigate("home") {

                        popUpTo("home") {
                            inclusive = true
                        }
                    }
                }
            )
        }


    }
}