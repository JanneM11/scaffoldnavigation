package com.example.appbarlecture.ui.screens

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavController
import com.example.appbarlecture.ui.components.MainTopAppBar
import com.example.appbarlecture.ui.components.ScreenTopBar

@Composable
fun MainScreen(navController: NavController) {
    Scaffold(
        topBar = { MainTopAppBar("My app", navController) },
    ) { innerPadding ->
        Text("Home Screen", modifier = Modifier.padding(innerPadding))
    }
}

@Composable
fun InfoScreen(navController: NavController) {
    Scaffold(
        topBar = { ScreenTopBar("Info", navController) },
    ) { innerPadding ->
        Text("Info Screen", modifier = Modifier.padding(innerPadding))
    }
}

@Composable
fun SettingsScreen(navController: NavController) {
    Scaffold(
        topBar = { ScreenTopBar("Settings", navController) },
    ) { innerPadding ->
        Text("Settings Screen", modifier = Modifier.padding(innerPadding))
    }
}

