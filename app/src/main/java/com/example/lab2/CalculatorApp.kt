package com.example.lab2

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.lab2.screens.CoalScreen
import com.example.lab2.screens.MazutScreen
import com.example.lab2.screens.GasScreen

@Composable
fun CalculatorApp() {
    var selected by remember { mutableStateOf(0) }
    val tabs = listOf("Вугілля", "Мазут", "Газ")

    Column(modifier = Modifier.fillMaxSize().padding(12.dp)) {
        Text(
            text = "ЛР2 — Калькулятор валових викидів",
            style = MaterialTheme.typography.titleMedium,
            modifier = Modifier.padding(bottom = 10.dp)
        )

        TabRow(selectedTabIndex = selected) {
            tabs.forEachIndexed { i, t ->
                Tab(selected = selected == i, onClick = { selected = i }, text = { Text(t) })
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        when (selected) {
            0 -> CoalScreen()
            1 -> MazutScreen()
            2 -> GasScreen()
        }
    }
}
