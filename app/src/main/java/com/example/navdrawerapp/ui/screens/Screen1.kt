package com.example.navdrawerapp.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.navdrawerapp.ui.theme.NavDrawerAppTheme
import com.example.navdrawerapp.ui.theme.Primary
import com.example.navdrawerapp.ui.theme.TextSecondary

/**
 * File Screen1.kt
 * ===============
 * Halaman Screen 1 - Profil Pengguna.
 */

@Composable
fun Screen1(
    onOpenDrawer: () -> Unit,      // Fungsi untuk membuka drawer
    onNavigateToDetail: () -> Unit // Fungsi untuk pindah ke detail
) {
    ScreenContent(
        title = "Screen 1",
        onMenuClick = onOpenDrawer
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Icon(
                imageVector = Icons.Default.Person,
                contentDescription = null,
                modifier = Modifier.size(100.dp),
                tint = Primary
            )
            Spacer(modifier = Modifier.height(16.dp))
            Text(
                text = "Profil Pengguna",
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                color = Primary
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = "Ini adalah halaman profil yang berisi informasi tentang pengguna aplikasi ini.",
                textAlign = androidx.compose.ui.text.style.TextAlign.Center,
                color = TextSecondary
            )
            Spacer(modifier = Modifier.height(24.dp))
            Button(
                onClick = onNavigateToDetail,
                colors = ButtonDefaults.buttonColors(containerColor = Primary)
            ) {
                Text(text = "Lihat Detail Info", color = androidx.compose.ui.graphics.Color.White)
            }
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun Screen1Preview() {
    NavDrawerAppTheme {
        Screen1(
            onOpenDrawer = {},
            onNavigateToDetail = {}
        )
    }
}
