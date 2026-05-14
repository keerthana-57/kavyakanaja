package com.example.kavyakanaja.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.*
import com.example.kavyakanaja.ui.screens.*

@Composable
fun AppNavigation() {

    val nav = rememberNavController()

    NavHost(
        navController = nav,
        startDestination = "home"
    ) {

        composable("home") { HomeScreen(nav) }
        composable("poems") { PoemScreen(nav) }
        composable("favorites") { FavoritesScreen(nav) }
        composable("poets") { PoetCornerScreen(nav) }
        composable("settings") { SettingsScreen(nav) }

        composable("detail/{title}") {
            val title =
                it.arguments?.getString("title") ?: ""

            PoemDetailScreen(nav, title)
        }
    }
}