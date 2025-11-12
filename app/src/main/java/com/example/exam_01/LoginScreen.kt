// LoginScreen.kt

package com.example.exam_01

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.exam_01.ui.theme.* @Composable
fun LoginScreen(
    onNavigateToSignup: () -> Unit,
    modifier: Modifier = Modifier
) {
    // ESTADOS Y VALIDACIONES (Mantenemos la lógica intacta)
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var submitted by remember { mutableStateOf(false) }

    val emailError: String? = when {
        !submitted -> null
        email.isEmpty() -> "El correo electrónico es requerido."
        !isValidEmail(email) -> "Formato de correo inválido."
        else -> null
    }

    val passwordError: String? = when {
        !submitted -> null
        password.isEmpty() -> "La contraseña es requerida."
        else -> null
    }

    val isFormValid = emailError == null && passwordError == null && email.isNotEmpty() && password.isNotEmpty()

    val onLoginClick: () -> Unit = {
        submitted = true
        if (isFormValid) {
            println("Login Exitoso: Email=$email")
        } else {
            println("Error de Validación en Login")
        }
    }

    // DISEÑO DE LA PANTALLA (Ajustes para centrar y usar placeholders)
    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 24.dp, vertical = 40.dp),
        horizontalAlignment = Alignment.CenterHorizontally // ¡Centra el contenido principal!
    ) {
        // Títulos principales - Centrados
        Text(
            text = "Login",
            fontSize = 32.sp,
            fontWeight = FontWeight.ExtraBold,
            color = TextColor,
            modifier = Modifier.padding(top = 40.dp)
        )
        Text(
            text = "Welcome back!",
            fontSize = 20.sp,
            color = PlaceholderColor,
            modifier = Modifier.padding(bottom = 32.dp)
        )

        // Campo Email - Usando "Email" como placeholder y label superior
        // NOTA: Para replicar el diseño exacto, debemos editar ValidatedTextField para que
        // la etiqueta vaya dentro o simularla como placeholder. Usaremos el label para el texto superior y el placeholder para el texto de ayuda.

        // Etiqueta Email arriba
        Text(text = "Email", fontSize = 14.sp, color = TextColor, modifier = Modifier.fillMaxWidth().padding(bottom = 4.dp))
        ValidatedTextField(
            label = "", // Etiqueta superior ya no se usa, la ponemos vacía aquí
            value = email,
            onValueChange = { email = it },
            errorMessage = emailError,
            placeholder = "tucorreo@ejemplo.com", // Texto de ayuda dentro del campo
            modifier = Modifier.padding(bottom = 16.dp)
        )

        // Etiqueta Password arriba
        Text(text = "Password", fontSize = 14.sp, color = TextColor, modifier = Modifier.fillMaxWidth().padding(bottom = 4.dp))
        ValidatedTextField(
            label = "", // Etiqueta superior ya no se usa, la ponemos vacía aquí
            value = password,
            onValueChange = { password = it },
            isPassword = true,
            errorMessage = passwordError,
            placeholder = "••••••••", // Texto de ayuda dentro del campo
            modifier = Modifier.padding(bottom = 16.dp)
        )

        // Enlace de 'Forgot Password?' - Alineado a la derecha como en el diseño de la imagen
        Text(
            text = "Forgot Password?",
            color = PrimaryBlue,
            fontSize = 14.sp,
            fontWeight = FontWeight.Medium,
            modifier = Modifier.align(Alignment.End).padding(bottom = 32.dp).clickable { /* Lógica de olvidar contraseña */ }
        )

        // Botón principal de Login
        Button(
            onClick = onLoginClick,
            enabled = isFormValid || !submitted,
            shape = RoundedCornerShape(8.dp),
            colors = ButtonDefaults.buttonColors(containerColor = PrimaryBlue),
            modifier = Modifier.fillMaxWidth().height(52.dp)
        ) {
            Text("Login", fontSize = 16.sp, fontWeight = FontWeight.Bold)
        }

        // Enlace a Signup - Centrado con el resto del contenido
        Row(
            modifier = Modifier.padding(top = 24.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(text = "Don't have an account? ", color = PlaceholderColor, fontSize = 14.sp)
            Text(
                text = "Signup",
                color = PrimaryBlue,
                fontSize = 14.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.clickable { onNavigateToSignup() }
            )
        }

        // Separador "Or" - Centrado
        Row(
            modifier = Modifier.fillMaxWidth().padding(vertical = 24.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Divider(color = BorderColor, modifier = Modifier.weight(1f))
            Text(text = " Or ", color = PlaceholderColor, fontSize = 14.sp, modifier = Modifier.padding(horizontal = 16.dp))
            Divider(color = BorderColor, modifier = Modifier.weight(1f))
        }

        // Botones de Redes Sociales
        SocialButton(text = "Login with Facebook", iconResId = null, onClick = { /* Social login */ })
        Spacer(modifier = Modifier.height(16.dp))
        SocialButton(text = "Login with Google", iconResId = null, onClick = { /* Social login */ })

        Spacer(modifier = Modifier.height(40.dp))
    }
}