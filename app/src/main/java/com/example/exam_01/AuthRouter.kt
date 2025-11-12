// AuthRouter.kt

package com.example.exam_01

import androidx.compose.runtime.*
import androidx.compose.ui.Modifier

// 1. Definimos los posibles destinos de la navegación
sealed class Screen(val route: String) {
    object Login : Screen("login")
    object Signup : Screen("signup")
}

@Composable
fun AuthNavigation(modifier: Modifier = Modifier) {
    // 2. Estado que controla la pantalla actual, inicia en Login
    var currentScreen by remember { mutableStateOf<Screen>(Screen.Login) }

    when (currentScreen) {
        is Screen.Login -> {
            // Mostramos la pantalla de Login (la crearemos luego)
            LoginScreen(
                // La acción de navegar cambia el estado
                onNavigateToSignup = { currentScreen = Screen.Signup },
                modifier = modifier
            )
        }
        is Screen.Signup -> {
            // Mostramos la pantalla de Signup (la crearemos luego)
            SignupScreen(
                // La acción de regresar o ir a login cambia el estado
                onNavigateToLogin = { currentScreen = Screen.Login },
                modifier = modifier
            )
        }
    }
}