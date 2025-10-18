package com.example.tugas6revisi

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.tugas6revisi.ui.theme.Tugas6RevisiTheme
import java.net.URLDecoder
import java.nio.charset.StandardCharsets

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            Tugas6RevisiTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    AppNavigation()
                }
            }
        }
    }
}

@Composable
fun AppNavigation() {
    val navController: NavHostController = rememberNavController()
    val authViewModel: AuthViewModel = viewModel()

    NavHost(
        navController = navController,
        startDestination = Screen.Login.route
    ) {
        composable(Screen.Login.route) {
            LoginScreen(
                viewModel = authViewModel,
                onLoginClick = {
                    authViewModel.handleLogin { email ->
                        navController.navigate(
                            Screen.Detail.createRouteFromLogin(email)
                        )
                    }
                },
                onRegisterClick = {
                    navController.navigate(Screen.Register.route)
                }
            )
        }

        composable(Screen.Register.route) {
            RegisterScreen(
                viewModel = authViewModel,
                onSaveClick = {
                    authViewModel.handleRegister { nim, nama, email, alamat ->
                        navController.navigate(
                            Screen.Detail.createRouteFromRegister(nim, nama, email, alamat)
                        ) {
                            popUpTo(Screen.Login.route) { inclusive = true }
                        }
                    }
                },
                onLoginClick = {
                    navController.navigate(Screen.Login.route) {
                        popUpTo(Screen.Login.route) { inclusive = true }
                    }
                }
            )
        }

        composable(
            route = "${Screen.Detail.route}?email={email}&nim={nim}&nama={nama}&alamat={alamat}",
            arguments = listOf(
                navArgument("email") {
                    type = NavType.StringType
                    nullable = true
                },
                navArgument("nim") {
                    type = NavType.StringType
                    nullable = true
                },
                navArgument("nama") {
                    type = NavType.StringType
                    nullable = true
                },
                navArgument("alamat") {
                    type = NavType.StringType
                    nullable = true
                }
            )
        ) { backStackEntry ->
            val email = backStackEntry.arguments?.getString("email")
            val nim = backStackEntry.arguments?.getString("nim")
            val nama = backStackEntry.arguments?.getString("nama")
            val alamat = backStackEntry.arguments?.getString("alamat")
            fun decode(value: String?) = value?.let {
                URLDecoder.decode(it, StandardCharsets.UTF_8.name())
            }

            DetailScreen(
                email = decode(email),
                nim = decode(nim),
                nama = decode(nama),
                alamat = decode(value = alamat),
                onRegisterClick = {
                    navController.navigate(Screen.Register.route)
                }
            )
        }
    }
}