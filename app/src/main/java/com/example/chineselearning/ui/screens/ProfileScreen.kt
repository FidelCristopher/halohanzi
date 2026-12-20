package com.example.chineselearning.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.chineselearning.ui.components.BotanicalSkyBackdrop
import com.example.chineselearning.ui.theme.BotanicalCanvas

/**
 * ProfileScreen (Halaman Navbar "Saya"):
 * Halaman bersih bertema Hijau Botani Segar tanpa interaksi tambahan sesuai permintaan pengguna.
 */
@Composable
fun ProfileScreen() {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(BotanicalCanvas)
    ) {
        BotanicalSkyBackdrop(
            modifier = Modifier
                .fillMaxWidth()
                .height(340.dp)
                .align(Alignment.TopCenter)
        )
    }
}
