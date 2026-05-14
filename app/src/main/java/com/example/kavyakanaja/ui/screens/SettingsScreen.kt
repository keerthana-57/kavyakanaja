package com.example.kavyakanaja.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.kavyakanaja.ui.components.BottomBar

@Composable
fun SettingsScreen(nav: NavController) {

    Scaffold(
        bottomBar = { BottomBar(nav) }
    ) { pad ->

        Column(
            modifier = Modifier
                .padding(pad)
                .padding(16.dp)
        ) {

            Text(
                text = "Settings",
                fontSize = 28.sp
            )

            Spacer(Modifier.height(20.dp))

            Card(
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    text = "Theme: Light",
                    modifier = Modifier.padding(16.dp)
                )
            }

            Spacer(Modifier.height(10.dp))

            Card(
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    text = "Language: Kannada",
                    modifier = Modifier.padding(16.dp)
                )
            }

            Spacer(Modifier.height(10.dp))

            Card(
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    text = "Version: 1.0",
                    modifier = Modifier.padding(16.dp)
                )
            }
        }
    }
}