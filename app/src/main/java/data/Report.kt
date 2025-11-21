package com.example.guardianesbosquev1.ui.report

import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.ui.unit.dp
import androidx.compose.ui.text.font.FontWeight


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ReportarScreen(
    onBack: () -> Unit,
    // Usaremos un placeholder para el evento de guardar, sin lógica de DB
    onGuardarReporte: (descripcion: String, barrio: String) -> Unit = { _, _ -> }
) {
    var descripcion by remember { mutableStateOf("") }
    var barrio by remember { mutableStateOf("") }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(text = "Reportar Tala") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.Filled.ArrowBack, contentDescription = "Atrás")
                    }
                }
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .padding(paddingValues)
                .padding(24.dp)
                .fillMaxSize(),
            verticalArrangement = Arrangement.spacedBy(20.dp)
        ) {
            Text(
                text = "Detalles de la Alerta",
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Bold
            )

            // Campo de Descripción (OutlinedTextField)
            OutlinedTextField(
                value = descripcion,
                onValueChange = { descripcion = it },
                label = { Text("Descripción (¿Qué pasó?)") },
                modifier = Modifier.fillMaxWidth(),
                minLines = 3 // Más espacio para la descripción
            )

            // Campo de Barrio/Ubicación
            OutlinedTextField(
                value = barrio,
                onValueChange = { barrio = it },
                label = { Text("Barrio o Ubicación Aproximada") },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.weight(1f)) // Empuja el botón al final

            // Botón de Enviar
            Button(
                onClick = {
                    // Solo navegamos atrás, la funcionalidad de guardar está inactiva
                    if (descripcion.isNotBlank() && barrio.isNotBlank()) {
                        onBack()
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp),
                enabled = descripcion.isNotBlank() && barrio.isNotBlank()
            ) {
                Text("REGISTRAR REPORTE", style = MaterialTheme.typography.titleMedium)
            }
        }
    }
}