package com.example.guardianesbosquev1.ui.navigation

sealed class Screen(val route: String) {
    object Home : Screen("home")
    object Reportar : Screen("reportar")
    object VerReportes : Screen("ver_reportes")
    object Aprender : Screen("aprender")
}