// SignupScreen.kt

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
import com.example.exam_01.ui.theme.* // Importar colores y temas

@Composable
fun SignupScreen(
    onNavigateToLogin: () -> Unit,
    modifier: Modifier = Modifier
) {
    // 1. ESTADOS DEL FORMULARIO
    var name by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var confirmPassword by remember { mutableStateOf("") }
    var submitted by remember { mutableStateOf(false) }

    // 2. VALIDACIONES DINÁMICAS (MENSAJES DE ERROR en color #D32F2F)

    val nameError: String? = when {
        !submitted -> null
        name.isEmpty() -> "El nombre es requerido."
        else -> null
    }

    val emailError: String? = when {
        !submitted -> null
        email.isEmpty() -> "El email es requerido."
        !isValidEmail(email) -> "Formato de correo inválido."
        else -> null
    }

    val passwordError: String? = when {
        !submitted -> null
        password.isEmpty() -> "La contraseña es requerida."
        password.length < 6 -> "Debe tener al menos 6 caracteres." // Validación de longitud
        else -> null
    }

    val confirmPasswordError: String? = when {
        !submitted -> null
        confirmPassword.isEmpty() -> "La confirmación es requerida."
        // Comprobar que coincidan SOLO si la primera contraseña es válida o al menos no está vacía
        password != confirmPassword && password.isNotEmpty() && passwordError == null -> "Las contraseñas no coinciden."
        else -> null
    }

    // 3. VALIDEZ GENERAL
    val isFormValid = nameError == null && emailError == null && passwordError == null && confirmPasswordError == null &&
            name.isNotEmpty() && email.isNotEmpty() && password.isNotEmpty() && confirmPassword.isNotEmpty()

    // 4. ACCIÓN DE SIGNUP
    val onSignupClick: () -> Unit = {
        submitted = true // Habilitar la visualización de errores
        if (isFormValid) {
            // Lógica de registro exitoso.
            println("Registro Exitoso: Nombre=$name, Email=$email")
            // TODO: Redirigir al Login o a la pantalla principal
        } else {
            println("Error de Validación en Registro.")
        }
    }

    // 5. DISEÑO DE LA PANTALLA (Ajustado a la imagen)
    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 24.dp, vertical = 40.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Encabezado con "← Regresar"
        Row(
            modifier = Modifier.fillMaxWidth().clickable { onNavigateToLogin() }.padding(bottom = 24.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(text = "←", fontSize = 24.sp, fontWeight = FontWeight.Bold, color = TextColor)
            Spacer(modifier = Modifier.width(8.dp))
            Text(text = "Regresar", fontSize = 16.sp, fontWeight = FontWeight.Medium, color = TextColor)
        }

        // Títulos principales
        Text(
            text = "Create your account",
            fontSize = 32.sp,
            fontWeight = FontWeight.ExtraBold,
            color = TextColor,
            modifier = Modifier.fillMaxWidth()
        )
        Text(
            text = "Signup",
            fontSize = 20.sp,
            color = PlaceholderColor,
            modifier = Modifier.fillMaxWidth().padding(bottom = 32.dp)
        )

        // Campos del formulario
        ValidatedTextField(label = "Name", value = name, onValueChange = { name = it }, errorMessage = nameError, modifier = Modifier.padding(bottom = 16.dp))
        ValidatedTextField(label = "Email", value = email, onValueChange = { email = it }, errorMessage = emailError, modifier = Modifier.padding(bottom = 16.dp))
        ValidatedTextField(label = "Password", value = password, onValueChange = { password = it }, isPassword = true, errorMessage = passwordError, modifier = Modifier.padding(bottom = 16.dp))
        ValidatedTextField(label = "Confirm Password", value = confirmPassword, onValueChange = { confirmPassword = it }, isPassword = true, errorMessage = confirmPasswordError, modifier = Modifier.padding(bottom = 32.dp))

        // Botón principal de Signup
        Button(
            onClick = onSignupClick,
            enabled = isFormValid || !submitted,
            shape = RoundedCornerShape(8.dp),
            colors = ButtonDefaults.buttonColors(containerColor = PrimaryBlue),
            modifier = Modifier.fillMaxWidth().height(52.dp)
        ) {
            Text("Signup", fontSize = 16.sp, fontWeight = FontWeight.Bold)
        }

        // Separador "Or"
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