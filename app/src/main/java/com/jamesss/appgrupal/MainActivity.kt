package com.jamesss.appgrupal

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.jamesss.appgrupal.ui.theme.APPGrupalTheme
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            CalculadoraApp()
        }
    }
}

@Composable
fun CalculadoraApp() {
    var number1 by remember { mutableStateOf(TextFieldValue("")) }
    var number2 by remember { mutableStateOf(TextFieldValue("")) }
    var result by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(
            text = "Calculadora Básica",
            fontSize = 24.sp
        )

        // Campo de texto para número 1
        OutlinedTextField(
            value = number1,
            onValueChange = { number1 = it },
            label = { Text("Número 1") },
            modifier = Modifier.fillMaxWidth()
        )

        // Campo de texto para número 2
        OutlinedTextField(
            value = number2,
            onValueChange = { number2 = it },
            label = { Text("Número 2") },
            modifier = Modifier.fillMaxWidth()
        )

        // Botones de operaciones
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            Button(onClick = {
                result = operar(number1.text, number2.text) { a, b -> a + b }
            }) { Text("Sumar") }

            Button(onClick = {
                result = operar(number1.text, number2.text) { a, b -> a - b }
            }) { Text("Restar") }
        }

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            Button(onClick = {
                result = operar(number1.text, number2.text) { a, b -> a * b }
            }) { Text("Multiplicar") }

            Button(onClick = {
                result = operar(number1.text, number2.text) { a, b ->
                    if (b != 0.0) a / b else Double.NaN
                }
            }) { Text("Dividir") }
        }

        // Mostrar resultado
        Text(
            text = "Resultado: $result",
            fontSize = 18.sp
        )
    }
}

// Función auxiliar para manejar operaciones
fun operar(n1: String, n2: String, operacion: (Double, Double) -> Double): String {
    return try {
        val a = n1.toDouble()
        val b = n2.toDouble()
        operacion(a, b).toString()
    } catch (e: Exception) {
        "Error: ingrese números válidos"
    }
}