package com.example.kavyakanaja.ui.components

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.navigation.NavController

@Composable
fun BottomBar(nav: NavController) {

    NavigationBar {

        NavigationBarItem(
            selected = false,
            onClick = { nav.navigate("home") },
            icon = { Icon(Icons.Default.Home, null) },
            label = { Text("Home") }
        )

        NavigationBarItem(
            selected = false,
            onClick = { nav.navigate("poems") },
            icon = { Icon(Icons.Default.List, null) },
            label = { Text("Poems") }
        )

        NavigationBarItem(
            selected = false,
            onClick = { nav.navigate("favorites") },
            icon = { Icon(Icons.Default.Favorite, null) },
            label = { Text("Fav") }
        )

        NavigationBarItem(
            selected = false,
            onClick = { nav.navigate("poets") },
            icon = { Icon(Icons.Default.Person, null) },
            label = { Text("Poets") }
        )
    }
}