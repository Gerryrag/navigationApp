package com.example.navdrawerapp.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.navdrawerapp.ui.screens.DetailScreen
import com.example.navdrawerapp.ui.screens.HomeScreen
import com.example.navdrawerapp.ui.screens.Screen1
import com.example.navdrawerapp.ui.screens.Screen2
import com.example.navdrawerapp.ui.screens.Screen3

/**
 * File NavGraph.kt
 * ================
 * Navigation Graph = peta navigasi seluruh halaman dalam aplikasi.
 *
 * Cara kerja:
 * 1. NavHost menampung semua halaman (composable) yang bisa ditampilkan
 * 2. Setiap halaman didaftarkan dengan route (alamat) unik
 * 3. Untuk berpindah halaman, cukup panggil navController.navigate(route)
 *
 * Analogi: NavGraph seperti peta jalan kota.
 * Setiap halaman = destinasi (toko, rumah, kantor).
 * Route = alamat jalan menuju destinasi.
 * NavController = GPS yang mengarahkan kita.
 *
 * Alur navigasi aplikasi ini:
 * Home (Drawer) ──┬──> Screen 1 ──> (Back) ──> Home
 *                 ├──> Screen 2 ──> (Back) ──> Home
 *                 └──> Screen 3 ──> (Back) ──> Home
 */

@Composable
fun NavGraph(
    navController: NavHostController,         // Controller untuk mengatur navigasi
    onOpenDrawer: () -> Unit                  // Callback untuk membuka drawer global
) {
    NavHost(
        navController = navController,
        startDestination = Screen.Home.route  // Halaman pertama yang ditampilkan = Home
    ) {
        // === HALAMAN HOME ===
        composable(route = Screen.Home.route) {
            HomeScreen(
                onOpenDrawer = onOpenDrawer
            )
        }

        // === HALAMAN SCREEN 1 ===
        composable(route = Screen.Screen1.route) {
            Screen1(
                onOpenDrawer = onOpenDrawer,
                onNavigateToDetail = { navController.navigate(Screen.Detail.route) }
            )
        }

        // === HALAMAN SCREEN 2 ===
        composable(route = Screen.Screen2.route) {
            Screen2(
                onOpenDrawer = onOpenDrawer
            )
        }

        // === HALAMAN SCREEN 3 ===
        composable(route = Screen.Screen3.route) {
            Screen3(
                onOpenDrawer = onOpenDrawer
            )
        }

        // === HALAMAN DETAIL ===
        composable(route = Screen.Detail.route) {
            DetailScreen(
                onBack = { navController.popBackStack() }
            )
        }
    }
}
