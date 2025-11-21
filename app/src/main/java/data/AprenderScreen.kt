package com.example.guardianesbosquev1.ui.learn

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.guardianesbosquev1.R


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AprenderScreen(onBack: () -> Unit) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(text = "Aprender a Cuidar el Bosque") },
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
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(20.dp)
        ) {
            Text(
                text = "¿Por Qué la Conservación es Vital?",
                style = MaterialTheme.typography.headlineSmall,
                color = MaterialTheme.colorScheme.primary,
                modifier = Modifier.padding(bottom = 16.dp)
            )
            Image(
                painter = painterResource(id = R.drawable.aprender_imagen1),
                contentDescription = "Gráfico sobre conservación",
                modifier = Modifier
                    .fillMaxWidth()
                    .height(200.dp)
            )
            // 1. Impacto Multifacético
            SectionHeader("1. El Impacto Multifacético de la Deforestación Ilegal")
            SectionText(
                "La tala ilegal va más allá de la pérdida de un árbol: " +
                        "destruye ecosistemas completos, llevando a la extinción de especies endémicas y dañando la cadena alimenticia local. La ausencia de raíces provoca erosión del suelo y deslizamientos de tierra, afectando directamente a las comunidades humanas cercanas."
            )
            Image(
                painter = painterResource(id = R.drawable.naturaleza),
                contentDescription = "Gráfico sobre conservación",
                modifier = Modifier
                    .fillMaxWidth()
                    .height(200.dp)
            )

            // 2. Beneficios Ecosistémicos
            SectionHeader("2. Beneficios Ecosistémicos y para la Comunidad")
            SectionText(
                "Los bosques son los pulmones del planeta y reguladores hídricos:" +
                        " Un solo árbol maduro puede filtrar miles de litros de agua y purificar el aire, eliminando contaminantes. Además, las zonas verdes tienen un impacto directo en la salud mental y física de los habitantes de la comunidad."
            )
            Image(
                painter = painterResource(id = R.drawable.dia_del_arbol),
                contentDescription = "Gráfico sobre conservación",
                modifier = Modifier
                    .fillMaxWidth()
                    .height(200.dp)
            )


            // 3. Tu Rol Activo
            SectionHeader("3. Tu Rol Activo como Guardián del Bosque")
            SectionText(
                "Esta aplicación es tu herramienta para la acción cívica:" +
                        " Cada reporte que registras no es solo una queja, es una alerta georreferenciada que proporciona a las autoridades la información necesaria para intervenir con precisión y rapidez. La vigilancia colectiva es la mejor defensa de nuestros recursos naturales."
            )
            Image(
                painter = painterResource(id = R.drawable.groot),
                contentDescription = "Gráfico sobre conservación",
                modifier = Modifier
                    .fillMaxWidth()
                    .height(200.dp)
            )

            Divider(modifier = Modifier.padding(vertical = 20.dp))

            // Instrucciones Detalladas (Guía)
            Text(
                text = "Instrucciones Detalladas para Realizar un Reporte\uD83D\uDCD6",
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.ExtraBold,
                modifier = Modifier.padding(bottom = 12.dp)
            )
            SectionText(
                "1. Observa y Describe con Claridad:" +
                        " Antes de repoortar analiza la situacion con calma." +
                        "Describe qué está ocurriendo exactamente: tala con motosierra, quema, transporte de troncos, movimiento sospechoso o cualquier actividad que afecte el bosque." +
                        "Incluye detalles como cuántas personas viste, tipo de herramienta y hora aproximada del suceso"
            )


            SectionText(
                "2. Identifica la Ubicación con Precisión: " +
                        "Menciona el barrio, vereda o zona en la que sucede el hecho." +
                        "Si es posible, agrega puntos de referencia si es cerca de un colegio, un río, una carretera o un parque." +
                        "Entre más precisa sea la ubicación, más efectiva será la respuesta de las autoridades."
            )
        }
    }
}

@Composable
fun SectionHeader(text: String) {
    Text(
        text = text,
        style = MaterialTheme.typography.titleMedium,
        fontWeight = FontWeight.Bold,
        modifier = Modifier.padding(top = 16.dp, bottom = 8.dp),
        color = MaterialTheme.colorScheme.onBackground
    )
}

@Composable
fun SectionText(text: String) {
    Text(
        text = text,
        style = MaterialTheme.typography.bodyLarge,
        textAlign = TextAlign.Justify,
        modifier = Modifier.padding(bottom = 8.dp)
    )
}