// AuthComponents.kt

package com.example.exam_01

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.exam_01.ui.theme.* // Importar los colores


// ----------------------------------------------------
// 1. UTILIDAD: Validación de Email
// ----------------------------------------------------
fun isValidEmail(email: String): Boolean = android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()

// ----------------------------------------------------
// 2. INPUT DE TEXTO CON VALIDACIÓN Y ESTILO
// ----------------------------------------------------
@Composable
fun ValidatedTextField(
    label: String, // Etiqueta superior ("Email", "Password")
    placeholder: String = "Escribe aquí...",
    value: String,
    onValueChange: (String) -> Unit,
    isPassword: Boolean = false,
    errorMessage: String? = null,
    modifier: Modifier = Modifier
) {
    // Estado para la visibilidad de la contraseña
    var passwordVisible by remember { mutableStateOf(false) }

    // El campo tiene un error si el mensaje no es nulo/vacío
    val isError = !errorMessage.isNullOrEmpty()

    Column(modifier = modifier) {
        // Etiqueta del campo (simula el diseño: SOLO se muestra si se le pasa una etiqueta)
        if (label.isNotEmpty()) {
            Text(
                text = label,
                fontSize = 14.sp,
                color = TextColor,
                modifier = Modifier.padding(bottom = 4.dp)
            )
        }

        OutlinedTextField(
            value = value,
            onValueChange = onValueChange,
            isError = isError,
            placeholder = { Text(text = placeholder, color = PlaceholderColor) },
            shape = RoundedCornerShape(8.dp),
            modifier = Modifier.fillMaxWidth().heightIn(min = 52.dp), // Ajuste de altura

            // Transformación visual para la contraseña
            visualTransformation = if (isPassword && !passwordVisible) {
                PasswordVisualTransformation()
            } else {
                VisualTransformation.None
            },

            // Ícono final para alternar visibilidad (solo si es password)
            trailingIcon = if (isPassword) {
                {
                    val image = if (passwordVisible)
                        Icons.Filled.Visibility
                    else
                        Icons.Filled.VisibilityOff

                    IconButton(onClick = { passwordVisible = !passwordVisible }) {
                        Icon(imageVector = image, contentDescription = "Toggle password visibility", tint = PlaceholderColor)
                    }
                }
            } else null,

            colors = OutlinedTextFieldDefaults.colors(
                // Aplicación de color de error o color primario/borde
                focusedBorderColor = if (isError) ErrorRed else PrimaryBlue,
                unfocusedBorderColor = if (isError) ErrorRed else BorderColor,
                errorBorderColor = ErrorRed,
                cursorColor = PrimaryBlue,
                unfocusedPlaceholderColor = PlaceholderColor,
                focusedPlaceholderColor = PlaceholderColor,
                focusedLabelColor = PrimaryBlue,
            )
        )

        // Mensaje de Error (Color #D32F2F - CRÍTICO)
        if (isError) {
            Text(
                text = errorMessage!!,
                color = ErrorRed,
                fontSize = 12.sp,
                // Alineación a la derecha como en la imagen de error
                modifier = Modifier.fillMaxWidth().padding(top = 4.dp, end = 4.dp)
            )
        }
    }
}

// ----------------------------------------------------
// 3. BOTÓN DE REDES SOCIALES
// ----------------------------------------------------
// ----------------------------------------------------
// 3. BOTÓN DE REDES SOCIALES (Corregido)
// ----------------------------------------------------
@Composable
fun SocialButton(
    text: String,
    // Nota: Reemplaza estos IDs con los que obtengas al importar los íconos PNG/SVG
    // a res/drawable, o usa composables de íconos si los tienes.
    iconResId: Int? = null,
    onClick: () -> Unit
) {
    OutlinedButton(
        onClick = onClick,
        shape = RoundedCornerShape(8.dp),
        colors = ButtonDefaults.outlinedButtonColors(contentColor = TextColor),

        // --- ESTA ES LA LÍNEA CORREGIDA ---
        // Ya no usamos 'ButtonDefaults.outlinedButtonBorder.copy()'.
        // Ahora pasamos un BorderStroke directamente.
        border = BorderStroke(1.dp, BorderColor), // <-- ¡Aquí está la corrección!

        modifier = Modifier.fillMaxWidth().height(52.dp)
    ) {
        if (iconResId != null) {
            // En un proyecto real de Android, necesitarías tener los drawables de Facebook y Google
            // Descomenta la siguiente línea y asegúrate que R.drawable.xxx existe
            // Image(painter = painterResource(id = iconResId), contentDescription = null, modifier = Modifier.size(24.dp))
        }
        Spacer(modifier = Modifier.width(16.dp))
        Text(text = text, fontSize = 16.sp, fontWeight = androidx.compose.ui.text.font.FontWeight.Medium)
    }
}