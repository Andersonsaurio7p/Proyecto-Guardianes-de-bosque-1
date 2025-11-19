package com.example.guardianesbosquev1.ui.home

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    onReportarClick: () -> Unit,
    onVerReportesClick: () -> Unit,
    onAprenderClick: () -> Unit
) {
    Scaffold(
        topBar = {
            TopAppBar(title = { Text("Guardianes del Bosque") })
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .padding(paddingValues)
                .padding(32.dp)
                .fillMaxSize(),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Botón 1: Reportar Tala
            Button(onClick = onReportarClick, modifier = Modifier.fillMaxWidth().height(60.dp)) {
                Text("Reportar Tala", style = MaterialTheme.typography.titleLarge)
            }

            Spacer(Modifier.height(24.dp))

            // Botón 2: Ver Reportes
            Button(onClick = onVerReportesClick, modifier = Modifier.fillMaxWidth().height(60.dp)) {
                Text("Ver Reportes", style = MaterialTheme.typography.titleLarge)
            }

            Spacer(Modifier.height(24.dp))

            // Botón 3: Aprender
            Button(onClick = onAprenderClick, modifier = Modifier.fillMaxWidth().height(60.dp)) {
                Text("Aprender", style = MaterialTheme.typography.titleLarge)
            }
        }
    }
}