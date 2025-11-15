package com.example.lab11_maps

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.lab11_maps.ui.MapScreen
import com.example.lab11_maps.ui.theme.Lab11_MapsTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Lab11_MapsTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    // Mostramos el MapScreen dentro de la Scaffold
                    MapScreen()
                }
            }
        }
    }
}

/* --- Mantengo una función Greeting solo para la preview (opcional) --- */
@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    // No la usamos en runtime, solo en preview
}

/* --- Preview: muestro el MapScreen en la preview si quieres verlo ahí --- */
@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    Lab11_MapsTheme {
        MapScreen()
    }
}
