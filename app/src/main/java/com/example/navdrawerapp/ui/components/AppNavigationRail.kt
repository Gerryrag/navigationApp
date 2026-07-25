package com.example.navdrawerapp.ui.components

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.List
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.navdrawerapp.ui.navigation.Screen
import com.example.navdrawerapp.ui.theme.*

/**
 * File AppNavigationRail.kt
 * =========================
 * Komponen Bar Navigasi Samping (Navigation Rail).
 * Memberikan akses cepat ke menu utama yang selalu terlihat.
 */

@Composable
fun AppNavigationRail(
    currentRoute: String?,
    onMenuClick: (Screen) -> Unit,
    modifier: Modifier = Modifier
) {
    NavigationRail(
        modifier = modifier.fillMaxHeight(),
        containerColor = BackgroundDrawer,
        header = {
            // Header opsional di bagian atas Rail
            Icon(
                imageVector = Icons.Default.Settings,
                contentDescription = null,
                tint = Primary,
                modifier = Modifier.padding(vertical = 16.dp).size(32.dp)
            )
        }
    ) {
        Column(
            modifier = Modifier.fillMaxHeight(),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Home Item
            NavigationRailItem(
                selected = currentRoute == Screen.Home.route,
                onClick = { onMenuClick(Screen.Home) },
                icon = { Icon(Icons.Default.Home, contentDescription = "Home") },
                label = { Text("Home", fontSize = 12.sp, fontWeight = FontWeight.Medium) },
                colors = NavigationRailItemDefaults.colors(
                    selectedIconColor = IconActive,
                    selectedTextColor = IconActive,
                    unselectedIconColor = IconInactive,
                    unselectedTextColor = IconInactive,
                    indicatorColor = DrawerItemSelected
                ),
                modifier = Modifier.padding(vertical = 8.dp) // Mengatur jarak antar item
            )

            // Screen 1 Item
            NavigationRailItem(
                selected = currentRoute == Screen.Screen1.route,
                onClick = { onMenuClick(Screen.Screen1) },
                icon = { Icon(Icons.Default.List, contentDescription = "Screen 1") },
                label = { Text("S1", fontSize = 12.sp, fontWeight = FontWeight.Medium) },
                colors = NavigationRailItemDefaults.colors(
                    selectedIconColor = IconActive,
                    selectedTextColor = IconActive,
                    unselectedIconColor = IconInactive,
                    unselectedTextColor = IconInactive,
                    indicatorColor = DrawerItemSelected
                ),
                modifier = Modifier.padding(vertical = 8.dp)
            )

            // Screen 2 Item
            NavigationRailItem(
                selected = currentRoute == Screen.Screen2.route,
                onClick = { onMenuClick(Screen.Screen2) },
                icon = { Icon(Icons.Default.List, contentDescription = "Screen 2") },
                label = { Text("S2", fontSize = 12.sp, fontWeight = FontWeight.Medium) },
                colors = NavigationRailItemDefaults.colors(
                    selectedIconColor = IconActive,
                    selectedTextColor = IconActive,
                    unselectedIconColor = IconInactive,
                    unselectedTextColor = IconInactive,
                    indicatorColor = DrawerItemSelected
                ),
                modifier = Modifier.padding(vertical = 8.dp)
            )

            // Screen 3 Item
            NavigationRailItem(
                selected = currentRoute == Screen.Screen3.route,
                onClick = { onMenuClick(Screen.Screen3) },
                icon = { Icon(Icons.Default.Settings, contentDescription = "Screen 3") },
                label = { Text("S3", fontSize = 12.sp, fontWeight = FontWeight.Medium) },
                colors = NavigationRailItemDefaults.colors(
                    selectedIconColor = IconActive,
                    selectedTextColor = IconActive,
                    unselectedIconColor = IconInactive,
                    unselectedTextColor = IconInactive,
                    indicatorColor = DrawerItemSelected
                ),
                modifier = Modifier.padding(vertical = 8.dp)
            )
        }
    }
}
