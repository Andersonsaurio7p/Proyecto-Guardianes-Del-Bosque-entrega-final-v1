package com.example.guardianesbosquev1.ui.home

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.List
import androidx.compose.material.icons.filled.NaturePeople
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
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
            TopAppBar(
                title = { Text(text = "Guardianes del Bosque", fontWeight = FontWeight.Bold) }
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .padding(paddingValues)
                .fillMaxSize()
                .padding(horizontal = 16.dp, vertical = 24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Top
        ) {
            Text(
                text = "Tu rol en la protección ambiental es vital.",
                style = MaterialTheme.typography.headlineSmall,
                modifier = Modifier.padding(bottom = 32.dp, top = 16.dp),
                color = MaterialTheme.colorScheme.onBackground
            )

            // Botón 1: Reportar
            MenuCard(
                icon = Icons.Filled.NaturePeople,
                title = "Reportar Tala Ilegal",
                description = "Envía una alerta con la ubicación y descripción del problema.",
                onClick = onReportarClick
            )
            Spacer(modifier = Modifier.height(24.dp))

            // Botón 2: Ver Reportes
            MenuCard(
                icon = Icons.Filled.List,
                title = "Seguimiento de Reportes",
                description = "Revisa el estado de las alertas de la comunidad.",
                onClick = onVerReportesClick
            )
            Spacer(modifier = Modifier.height(24.dp))

            // Botón 3: Aprender
            MenuCard(
                icon = Icons.Filled.Info,
                title = "Aprender y Cuidar",
                description = "Información educativa sobre el cuidado del medio ambiente.",
                onClick = onAprenderClick
            )
        }
    }
}

// Tarjeta personalizada para los botones
@Composable
fun MenuCard(
    icon: ImageVector,
    title: String,
    description: String,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .heightIn(min = 100.dp)
            .clickable(onClick = onClick),
        elevation = CardDefaults.cardElevation(defaultElevation = 6.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
    ) {
        Row(
            modifier = Modifier.padding(20.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.primary, // Icono con color primario
                modifier = Modifier.size(36.dp)
            )
            Spacer(modifier = Modifier.width(16.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold),
                    color = MaterialTheme.colorScheme.onSurface
                )
                Text(
                    text = description,
                    style = MaterialTheme.typography.bodyMedium,
                    color = Color.Gray
                )
            }
        }
    }
}