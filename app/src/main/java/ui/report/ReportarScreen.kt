package com.example.guardianesbosquev1.ui.report

// Importaciones cruciales para el diseño y Material 3
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.CameraAlt
import androidx.compose.material3.Scaffold
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.Text
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.* import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ReportarScreen(
    onBack: () -> Unit,
    onGuardarReporte: (descripcion: String, barrio: String) -> Unit
) {
    var descripcion by remember { mutableStateOf("") }
    var barrio by remember { mutableStateOf("") }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Reportar Tala") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Atrás")
                    }
                }
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .padding(paddingValues)
                .padding(16.dp)
                .fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            OutlinedTextField(
                value = descripcion,
                onValueChange = { descripcion = it },
                label = { Text("Descripción (¿Qué pasó?)") },
                singleLine = false,
                modifier = Modifier.fillMaxWidth().height(150.dp)
            )

            Spacer(modifier = Modifier.height(16.dp))

            OutlinedTextField(
                value = barrio,
                onValueChange = { barrio = it },
                label = { Text("Barrio o Ubicación Aproximada") },
                singleLine = true,
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(24.dp))

            Button(
                onClick = { /* Lógica para abrir la cámara/galería */ },
                modifier = Modifier.fillMaxWidth().height(50.dp),
                colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.tertiary)
            ) {
                Icon(Icons.Default.CameraAlt, contentDescription = "Subir Foto", modifier = Modifier.size(20.dp))
                Spacer(modifier = Modifier.width(8.dp))
                Text("Subir Foto (Opcional)")
            }

            Spacer(modifier = Modifier.weight(1f))

            Button(
                enabled = descripcion.isNotBlank() && barrio.isNotBlank(),
                onClick = {
                    onGuardarReporte(descripcion, barrio)
                    onBack()
                },
                modifier = Modifier.fillMaxWidth().height(60.dp)
            ) {
                Text("REGISTRAR REPORTE", style = MaterialTheme.typography.titleLarge)
            }
        }
    }
}