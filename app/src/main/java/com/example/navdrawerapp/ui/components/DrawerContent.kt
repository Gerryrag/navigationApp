package com.example.navdrawerapp.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.List
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.navdrawerapp.ui.navigation.Screen
import com.example.navdrawerapp.ui.theme.*

/**
 * File DrawerContent.kt - Redesigned
 * =================================
 * Navigation Drawer dengan tampilan modern, gradien, dan profil user.
 */

data class DrawerMenuItem(
    val screen: Screen,
    val icon: @Composable () -> Unit,
    val label: String
)

@Composable
fun DrawerContent(
    currentRoute: String?,
    onMenuClick: (Screen) -> Unit,
    modifier: Modifier = Modifier
) {
    val menuItems = listOf(
        DrawerMenuItem(
            screen = Screen.Home,
            icon = { Icon(Icons.Default.Home, null) },
            label = "Dashboard"
        ),
        DrawerMenuItem(
            screen = Screen.Screen1,
            icon = { Icon(Icons.Default.Person, null) },
            label = "Profil Saya"
        ),
        DrawerMenuItem(
            screen = Screen.Screen2,
            icon = { Icon(Icons.Default.List, null) },
            label = "Layanan Kami"
        ),
        DrawerMenuItem(
            screen = Screen.Screen3,
            icon = { Icon(Icons.Default.Settings, null) },
            label = "Pengaturan"
        )
    )

    ModalDrawerSheet(
        modifier = modifier,
        drawerContainerColor = BackgroundDrawer,
        drawerShape = RoundedCornerShape(topEnd = 24.dp, bottomEnd = 24.dp)
    ) {
        // === HEADER GRADIENT WITH PROFILE ===
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(200.dp)
                .background(
                    brush = Brush.verticalGradient(
                        colors = listOf(DrawerGradientStart, DrawerGradientEnd)
                    )
                )
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(20.dp),
                verticalArrangement = Arrangement.Bottom
            ) {
                // Avatar Placeholder
                Surface(
                    modifier = Modifier
                        .size(64.dp)
                        .clip(CircleShape)
                        .border(2.dp, Color.White.copy(alpha = 0.5f), CircleShape),
                    color = Color.White.copy(alpha = 0.2f)
                ) {
                    Icon(
                        imageVector = Icons.Default.Person,
                        contentDescription = null,
                        tint = Color.White,
                        modifier = Modifier.padding(12.dp)
                    )
                }
                
                Spacer(modifier = Modifier.height(12.dp))
                
                Text(
                    text = "Android Developer",
                    color = DrawerHeaderText,
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = "developer@example.com",
                    color = DrawerHeaderText.copy(alpha = 0.8f),
                    fontSize = 14.sp
                )
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // === MENU ITEMS ===
        menuItems.forEach { menuItem ->
            val isSelected = currentRoute == menuItem.screen.route

            NavigationDrawerItem(
                icon = menuItem.icon,
                label = {
                    Text(
                        text = menuItem.label,
                        fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium
                    )
                },
                selected = isSelected,
                onClick = { onMenuClick(menuItem.screen) },
                colors = NavigationDrawerItemDefaults.colors(
                    selectedContainerColor = DrawerItemSelected,
                    selectedTextColor = DrawerItemSelectedText,
                    selectedIconColor = DrawerItemSelectedText,
                    unselectedTextColor = DrawerItemUnselectedText,
                    unselectedIconColor = IconInactive
                ),
                modifier = Modifier
                    .padding(horizontal = 12.dp, vertical = 2.dp)
                    .clip(RoundedCornerShape(12.dp))
            )
        }

        Spacer(modifier = Modifier.weight(1f))

        // Footer / Version
        Text(
            text = "Versi 2.0.0",
            color = TextSecondary,
            fontSize = 12.sp,
            modifier = Modifier
                .padding(24.dp)
                .align(Alignment.CenterHorizontally)
        )
    }
}
