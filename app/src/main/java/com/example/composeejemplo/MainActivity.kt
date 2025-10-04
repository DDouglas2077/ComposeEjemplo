package com.example.composeejemplo

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            GreetingApp()
        }
    }
}

@Composable
fun GreetingApp() {
    var text by remember { mutableStateOf("Hola, Ingeniero :D") }

    Column(
        modifier = Modifier.padding(20.dp),
        verticalArrangement = Arrangement.Center
    ) {
        Text(text)
        Spacer(modifier = Modifier.height(10.dp))

        Button(onClick = { text = "Texto cambiado" }) {
            Text("Cambiar texto")
        }

        Spacer(modifier = Modifier.height(10.dp))

        Button(onClick = { text = "Hola, Ingeniero :D" }) {
            Text("Volver al original")
        }
    }
}
