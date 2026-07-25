package com.example.navdrawerapp.ui.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.navdrawerapp.ui.theme.NavDrawerAppTheme
import com.example.navdrawerapp.ui.theme.Primary
import com.example.navdrawerapp.ui.theme.TextPrimary

/**
 * File Screen3.kt
 * ===============
 * Halaman Screen 3 - Pengaturan.
 */

@Composable
fun Screen3(
    onOpenDrawer: () -> Unit
) {
    ScreenContent(
        title = "Screen 3",
        onMenuClick = onOpenDrawer
    ) { paddingValues ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
            item {
                Text(
                    text = "Pengaturan Aplikasi",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    color = Primary,
                    modifier = Modifier.padding(16.dp)
                )
            }
            item {
                SettingsItem(
                    title = "Notifikasi",
                    subtitle = "Aktifkan notifikasi aplikasi",
                    icon = Icons.Default.Notifications,
                    isSwitch = true
                )
            }
            item {
                SettingsItem(
                    title = "Tema Aplikasi",
                    subtitle = "Pilih tema terang atau gelap",
                    icon = Icons.Default.Settings
                )
            }
            item {
                SettingsItem(
                    title = "Tentang Aplikasi",
                    subtitle = "Versi 1.0.0",
                    icon = Icons.Default.Info
                )
            }
        }
    }
}

@Composable
fun SettingsItem(
    title: String,
    subtitle: String,
    icon: ImageVector,
    isSwitch: Boolean = false
) {
    var checked by remember { mutableStateOf(true) }

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { /* Action */ }
            .padding(16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            tint = Primary,
            modifier = Modifier.size(24.dp)
        )
        Spacer(modifier = Modifier.width(16.dp))
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = title,
                fontWeight = FontWeight.Bold,
                color = TextPrimary
            )
            Text(
                text = subtitle,
                fontSize = 12.sp,
                color = androidx.compose.ui.graphics.Color.Gray
            )
        }
        if (isSwitch) {
            Switch(
                checked = checked,
                onCheckedChange = { checked = it }
            )
        }
    }
    HorizontalDivider(modifier = Modifier.padding(horizontal = 16.dp))
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun Screen3Preview() {
    NavDrawerAppTheme {
        Screen3(onOpenDrawer = {})
    }
}
