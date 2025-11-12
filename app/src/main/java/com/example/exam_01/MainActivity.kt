package com.example.exam_01

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.exam_01.ui.theme.BackgroundColor
import com.example.exam_01.ui.theme.Exam_01Theme
import com.example.exam_01.ui.theme.BackgroundColor
import  com.example.exam_01.AuthNavigation

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            Exam_01Theme {
                // Usamos Surface para cubrir toda la pantalla con el color de fondo (blanco)
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = BackgroundColor
                ) {
                    // Llamamos a nuestro sistema de navegación (AuthNavigation),
                    // que maneja el flujo entre Login y Signup.
                    AuthNavigation(modifier = Modifier.fillMaxSize())
                }
            }
        }
    }
}


@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    Exam_01Theme {
        Greeting("Android")
    }
}