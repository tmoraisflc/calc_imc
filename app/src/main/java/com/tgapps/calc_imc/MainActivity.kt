package com.tgapps.calc_imc

import android.annotation.SuppressLint
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.intl.Locale
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Scaffold {paddingValues ->
                ImcScreen(paddingValues)
            }
        }
    }
}

@SuppressLint("DefaultLocale")
@Composable
fun ImcScreen(paddingValues: PaddingValues){
    var pesoText by remember { mutableStateOf("") }
    var alturaText by remember { mutableStateOf("") }
    var resultadoText by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .padding(paddingValues)
            .padding(all = 42.dp)
            .fillMaxWidth()
    ){
        Text(
            text = "Calculadora de IMC",
            fontSize = 30.sp
        )

        OutlinedTextField(
            value = pesoText,
            onValueChange = { pesoText = it },
            label = { Text("Peso(Kg)") },
            modifier = Modifier.fillMaxWidth(),
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            singleLine = true
        )

        OutlinedTextField(
            value = alturaText,
            onValueChange = { alturaText = it },
            label = { Text("Altura (m)") },
            modifier = Modifier.fillMaxWidth(),
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            singleLine = true
        )

        Button(
            onClick = {val peso = pesoText.replace(",", ".").toDoubleOrNull()
                val altura = alturaText.replace(",",".").toDoubleOrNull()

                resultadoText = when {
                    peso == null || altura == null -> "Preencha peso e altura com números válidos."
                    altura <= 0.0 -> "Altura deve ser maior que zero."
                    else -> {
                        val imc = peso / (altura*altura)
                       "IMC: ${String.format("%.2f", imc)}"
                    }
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Calcular")
        }
        Text(text = resultadoText)
    }
}