package com.example.calculadora20

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.calculadora20.ui.theme.Calculadora20Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            Calculadora20Theme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    CalculadoraIMC()
                }
            }
        }
    }
}

@Composable
fun CalculadoraIMC() {
    var peso by remember { mutableStateOf("") }
    var altura by remember { mutableStateOf("") }
    var resultado by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        OutlinedTextField(
            value = peso,
            onValueChange = { peso = it },
            label = { Text("Peso (kg)") },
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = altura,
            onValueChange = { altura = it },
            label = { Text("Altura (m)") },
            modifier = Modifier.fillMaxWidth()
        )

        Button(
            onClick = {
                val pesoNum = peso.toFloatOrNull()
                val alturaNum = altura.toFloatOrNull()

                if (pesoNum != null && alturaNum != null && alturaNum > 0) {
                    val imc = pesoNum / (alturaNum * alturaNum)
                    resultado = when {
                        imc < 18.5 -> "Tu IMC es %.2f (Bajo peso)".format(imc)
                        imc in 18.5..24.9 -> "Tu IMC es %.2f (Peso normal)".format(imc)
                        imc in 25.0..29.9 -> "Tu IMC es %.2f (Sobrepeso)".format(imc)
                        else -> "Tu IMC es %.2f (Obesidad)".format(imc)
                    }
                } else {
                    resultado = "Por favor ingresa valores válidos"
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Calcular IMC")
        }

        if (resultado.isNotEmpty()) {
            Text(
                text = resultado,
                style = MaterialTheme.typography.titleMedium
            )
        }
    }
}

