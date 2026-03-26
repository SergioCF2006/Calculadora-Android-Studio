package com.example.calculadoracompose

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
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

    var numeroActual by remember { mutableStateOf("") }
    var numero1 by remember { mutableStateOf(0.0) }
    var operador by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.Bottom
    ) {

        // Pantalla
        Text(
            text = if (numeroActual.isEmpty()) "0" else numeroActual,
            fontSize = 40.sp,
            modifier = Modifier
                .fillMaxWidth()
                .padding(20.dp),
            textAlign = androidx.compose.ui.text.style.TextAlign.End
        )

        val botones = listOf(
            "7","8","9","÷",
            "4","5","6","×",
            "1","2","3","-",
            "0","C","=","+"
        )

        LazyVerticalGrid(
            columns = GridCells.Fixed(4),
            modifier = Modifier.fillMaxWidth()
        ) {
            items(botones) { texto ->

                Button(
                    onClick = {

                        when (texto) {

                            "C" -> {
                                numeroActual = ""
                                numero1 = 0.0
                                operador = ""
                            }

                            "+", "-", "×", "÷" -> {
                                operador = texto
                                numero1 = numeroActual.toDoubleOrNull() ?: 0.0
                                numeroActual = ""
                            }

                            "=" -> {
                                val numero2 = numeroActual.toDoubleOrNull() ?: 0.0
                                val resultado = when (operador) {
                                    "+" -> numero1 + numero2
                                    "-" -> numero1 - numero2
                                    "×" -> numero1 * numero2
                                    "÷" -> numero1 / numero2
                                    else -> 0.0
                                }
                                numeroActual = resultado.toString()
                            }

                            else -> {
                                numeroActual += texto
                            }
                        }

                    },
                    modifier = Modifier
                        .padding(8.dp)
                        .fillMaxWidth()
                ) {
                    Text(texto, fontSize = 20.sp)
                }
            }
        }
    }
}