package com.example.navdrawerapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.material3.*
import androidx.compose.runtime.getValue
import androidx.compose.runtime.rememberCoroutineScope
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.navdrawerapp.ui.components.DrawerContent
import com.example.navdrawerapp.ui.navigation.NavGraph
import com.example.navdrawerapp.ui.theme.NavDrawerAppTheme
import kotlinx.coroutines.launch

/**
 * File MainActivity.kt
 * ====================
 * Activity utama dan satu-satunya dalam aplikasi ini.
 *
 * Di Jetpack Compose, kita biasanya hanya punya 1 Activity.
 * Semua "halaman" ditangani oleh Navigation Compose,
 * bukan dengan membuat Activity baru seperti cara lama.
 *
 * Analogi: MainActivity = panggung teater.
 * Hanya ada satu panggung, tapi latar belakangnya (screen)
 * bisa berganti-ganti sesuai adegan (navigasi).
 */
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()  // Mengaktifkan tampilan edge-to-edge (fullscreen modern)

        setContent {
            // Membungkus seluruh app dengan tema yang sudah didefinisikan
            NavDrawerAppTheme {
                // Membuat NavController = pengontrol navigasi antar halaman
                val navController = rememberNavController()
                
                // State untuk Navigation Drawer global
                val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
                val scope = rememberCoroutineScope()

                // Mendapatkan route saat ini untuk highlighting di drawer
                val navBackStackEntry by navController.currentBackStackEntryAsState()
                val currentRoute = navBackStackEntry?.destination?.route

                // ModalNavigationDrawer membungkus seluruh navigasi agar bisa diakses dari mana saja
                ModalNavigationDrawer(
                    drawerState = drawerState,
                    drawerContent = {
                        DrawerContent(
                            currentRoute = currentRoute,
                            onMenuClick = { screen ->
                                scope.launch {
                                    drawerState.close()
                                }
                                // Navigasi ke screen tujuan.
                                // launchSingleTop menghindari penumpukan halaman yang sama
                                navController.navigate(screen.route) {
                                    popUpTo(navController.graph.startDestinationId) {
                                        saveState = true
                                    }
                                    launchSingleTop = true
                                    restoreState = true
                                }
                            }
                        )
                    }
                ) {
                    // Memanggil NavGraph yang berisi semua halaman
                    NavGraph(
                        navController = navController,
                        onOpenDrawer = {
                            scope.launch {
                                drawerState.open()
                            }
                        }
                    )
                }
            }
        }
    }
}
