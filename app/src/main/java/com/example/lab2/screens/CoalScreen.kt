package com.example.lab2.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.lab2.components.NumberField
import com.example.lab2.logic.EmissionFormulas
import com.example.lab2.logic.ControlExamples

@Composable
fun CoalScreen() {
    var B by remember { mutableStateOf("") }
    var Qr by remember { mutableStateOf("") }
    var Ar by remember { mutableStateOf("") }
    var aVin by remember { mutableStateOf("") }
    var etaZu by remember { mutableStateOf("") }
    var kOverride by remember { mutableStateOf("") }

    var result by remember { mutableStateOf("") }
    val scroll = rememberScrollState()

    Column(
        modifier = Modifier.fillMaxSize().verticalScroll(scroll).padding(8.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        Text("Вугілля — дані (за період)", style = MaterialTheme.typography.bodyLarge)

        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            NumberField("B (т)", B, { B = it }, modifier = Modifier.weight(1f))
            NumberField("Qᵣ (МДж/кг)", Qr, { Qr = it }, modifier = Modifier.weight(1f))
        }
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            NumberField("Aᵣ (%)", Ar, { Ar = it }, modifier = Modifier.weight(1f))
            NumberField("a_він (доля)", aVin, { aVin = it }, modifier = Modifier.weight(1f))
        }
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            NumberField("η_зу (доля)", etaZu, { etaZu = it }, modifier = Modifier.weight(1f))
            NumberField("k (г/ГДж) — (опційно)", kOverride, { kOverride = it }, modifier = Modifier.weight(1f))
        }

        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            Button(onClick = {
                val ex = ControlExamples.coalExample()
                B = ex.B.toString()
                Qr = ex.Qr.toString()
                Ar = ex.Ar.toString()
                aVin = ex.aVin.toString()
                etaZu = ex.etaZu.toString()
                kOverride = ex.kOverride?.toString() ?: ""
            }, modifier = Modifier.weight(1f)) { Text("Підставити приклад") }

            Button(onClick = {
                val b = B.toDoubleOrNull() ?: 0.0
                val qr = Qr.toDoubleOrNull() ?: 0.0
                val ar = Ar.toDoubleOrNull() ?: 0.0
                val a_v = aVin.toDoubleOrNull() ?: 0.0
                val eta = etaZu.toDoubleOrNull() ?: 0.0
                val kUser = kOverride.toDoubleOrNull()

                val k = kUser ?: EmissionFormulas.computeEstimatedKtvCoal(arPercent = ar, aVin = a_v, etaZu = eta, Qr = qr)
                val E = EmissionFormulas.computeGrossEmission(k_g_per_GJ = k, B_tonnes = b, Qr_MJkg = qr)

                result = buildString {
                    appendLine("Оцінка для вугілля:")
                    appendLine("kₜᵥ (г/ГДж) = ${"%.4f".format(k)}")
                    appendLine("E (т) = ${"%.4f".format(E)}")
                }
            }, modifier = Modifier.weight(1f)) { Text("Розрахувати") }
        }

        Card(modifier = Modifier.fillMaxWidth()) {
            Column(modifier = Modifier.padding(12.dp)) {
                Text(text = if (result.isEmpty()) "Результат зʼявиться тут" else result)
            }
        }
    }
}
