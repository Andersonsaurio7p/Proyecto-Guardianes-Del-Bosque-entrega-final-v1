package com.example.guardianesbosquev1

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController

import com.example.guardianesbosquev1.ui.theme.GuardianesBosquev1Theme
import com.example.guardianesbosquev1.ui.home.HomeScreen
import com.example.guardianesbosquev1.ui.navigation.Screen
import com.example.guardianesbosquev1.ui.report.ReportarScreen
import com.example.guardianesbosquev1.ui.reportslist.VerReportesScreen
import com.example.guardianesbosquev1.ui.learn.AprenderScreen

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            GuardianesBosquev1Theme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    GuardianesDelBosqueApp()
                }
            }
        }
    }
}

@Composable
fun GuardianesDelBosqueApp() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Screen.Home.route
    ) {
        composable(Screen.Home.route) {
            HomeScreen(
                onReportarClick = { navController.navigate(Screen.Reportar.route) },
                onVerReportesClick = { navController.navigate(Screen.VerReportes.route) },
                onAprenderClick = { navController.navigate(Screen.Aprender.route) }
            )
        }

        composable(Screen.Reportar.route) {
            ReportarScreen(
                onBack = { navController.popBackStack() },
                onGuardarReporte = { _, _ -> navController.popBackStack() } // Solo vuelve atrás
            )
        }

        composable(Screen.VerReportes.route) {
            VerReportesScreen(
                onBack = { navController.popBackStack() }
            )
        }

        composable(Screen.Aprender.route) {
            AprenderScreen(onBack = { navController.popBackStack() })
        }
    }
}