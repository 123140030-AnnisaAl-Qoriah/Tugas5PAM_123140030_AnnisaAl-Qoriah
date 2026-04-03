package com.example.latihan_week5

import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import com.example.latihan_week5.navigation.AppNavigation

@Composable
fun App() {
    MaterialTheme {
        // Panggil Navigasi Utama di sini
        AppNavigation()
    }
}