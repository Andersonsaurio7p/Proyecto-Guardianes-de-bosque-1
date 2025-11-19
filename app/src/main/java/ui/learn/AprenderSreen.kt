package com.example.guardianesbosquev1.ui.learn

// Importaciones de diseño y layout
import androidx.compose.foundation.layout.padding
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

// Importaciones AGREGADAS para contenido desplazable y estilo
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.Column
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Divider
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.Alignment
import androidx.compose.foundation.layout.Row // AGREGADA: Necesaria para InstruccionPaso


// Importaciones de Material 3
import androidx.compose.material3.Scaffold
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.Text
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.runtime.Composable
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.ExperimentalMaterial3Api


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AprenderScreen(onBack: () -> Unit) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Aprender a Cuidar el Bosque") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Atrás")
                    }
                }
            )
        }
    ) { paddingValues ->

        // >>> CONTENIDO REEMPLAZADO Y EXTENDIDO <<<
        LazyColumn(
            modifier = Modifier
                .padding(paddingValues)
                .padding(horizontal = 16.dp)
                .fillMaxSize(),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            item {
                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = "🌱 ¿Por Qué la Conservación es Vital?",
                    style = MaterialTheme.typography.headlineSmall,
                    fontWeight = FontWeight.Bold
                )
                Divider(modifier = Modifier.padding(vertical = 8.dp))
            }

            item {
                SeccionInformativa(
                    titulo = "1. El Impacto Multifacético de la Deforestación Ilegal",
                    contenido = "La tala ilegal va más allá de la pérdida de un árbol; **destruye ecosistemas completos**, llevando a la extinción de especies endémicas y dañando la cadena alimenticia local. La ausencia de raíces provoca **erosión del suelo y deslizamientos de tierra**, afectando directamente a las comunidades humanas cercanas. También libera dióxido de carbono almacenado, acelerando el cambio climático."
                )
            }

            item {
                SeccionInformativa(
                    titulo = "2. Beneficios Ecosistémicos y para la Comunidad",
                    contenido = "Los bosques son los **pulmones del planeta** y reguladores hídricos. Un solo árbol maduro puede filtrar miles de litros de agua y purificar el aire, eliminando contaminantes. Además, las zonas verdes tienen un **impacto directo en la salud mental y física** de los habitantes de la comunidad, sirviendo como barreras naturales contra el ruido y amortiguando las temperaturas extremas."
                )
            }

            item {
                SeccionInformativa(
                    titulo = "3. Tu Rol Activo como Guardián del Bosque",
                    contenido = "Esta aplicación es tu herramienta para la **acción cívica**. Cada reporte que registras no es solo una queja, es una **alerta georreferenciada** que proporciona a las autoridades y organizaciones ambientales la información necesaria para intervenir con precisión y rapidez. La vigilancia colectiva es la mejor defensa de nuestros recursos naturales."
                )
            }

            item {
                Spacer(modifier = Modifier.height(8.dp))
                Divider()
                Spacer(modifier = Modifier.height(8.dp))
            }

            item {
                Text(
                    text = "🚨 Instrucciones Detalladas para Reportar",
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold
                )
                Spacer(modifier = Modifier.height(8.dp))

                // Pasos detallados para reportar
                InstruccionPaso(
                    numero = 1,
                    titulo = "Observa y Describe la Situación",
                    detalle = "Detalla el tipo de actividad (tala con motosierra, quema controlada/ilegal, vehículos de carga, etc.) y la hora aproximada en que ocurrió o está ocurriendo."
                )
                InstruccionPaso(
                    numero = 2,
                    titulo = "Identifica la Ubicación con Precisión",
                    detalle = "Usa el nombre del barrio y si es posible, una dirección cercana, un punto de referencia claro (cerca de un poste, junto a un arroyo, etc.). La precisión reduce el tiempo de respuesta."
                )
                InstruccionPaso(
                    numero = 3,
                    titulo = "Toma la Evidencia con Seguridad",
                    detalle = "Si es seguro, toma una o varias fotos claras. Las fotos deben incluir el contexto (el árbol talado o la actividad) y ser lo suficientemente nítidas para ser usadas como prueba. **No te expongas a riesgos.**"
                )
                InstruccionPaso(
                    numero = 4,
                    titulo = "Completa los Campos y Envía",
                    detalle = "En la sección 'Reportar Tala', llena los campos de descripción y ubicación. Revisa la información antes de presionar 'REGISTRAR REPORTE' para garantizar su validez."
                )
            }

            item {
                Spacer(modifier = Modifier.height(24.dp))
            }
        }
    }
}

// Función Composable Auxiliar para organizar las secciones de texto (código original)
@Composable
fun SeccionInformativa(titulo: String, contenido: String) {
    Column(horizontalAlignment = Alignment.Start) {
        Text(
            text = titulo,
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.SemiBold
        )
        Spacer(modifier = Modifier.height(4.dp))
        Text(
            text = contenido,
            style = MaterialTheme.typography.bodyMedium
        )
    }
}

// FUNCIÓN COMPOSABLE AUXILIAR AGREGADA para las instrucciones numeradas
@Composable
fun InstruccionPaso(numero: Int, titulo: String, detalle: String) {
    Column(modifier = Modifier.padding(bottom = 8.dp)) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text(
                text = "$numero.",
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.ExtraBold,
                color = MaterialTheme.colorScheme.primary,
                modifier = Modifier.padding(end = 8.dp)
            )
            Text(
                text = titulo,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )
        }
        Text(
            text = detalle,
            style = MaterialTheme.typography.bodyMedium,
            modifier = Modifier.padding(start = 24.dp, top = 2.dp)
        )
    }
}