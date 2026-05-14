package com.example.kavyakanaja.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.kavyakanaja.ui.components.BottomBar

@Composable
fun PoetCornerScreen(nav: NavController) {

    val poets = listOf(
        "ಕುವೆಂಪು - Jnanpith awardee, national poet of Karnataka",
        "ದ.ರಾ. ಬೇಂದ್ರೆ - Famous Kannada poet",
        "ಶಿವರಾಮ ಕಾರಂತ - Writer and thinker",
        "ಗೋಪಾಲಕೃಷ್ಣ ಅಡಿಗ - Modern poet"
    )

    Scaffold(
        bottomBar = { BottomBar(nav) }
    ) { pad ->

        LazyColumn(
            modifier = Modifier
                .padding(pad)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {

            item {
                Text(
                    text = "Poet's Corner",
                    fontSize = 28.sp
                )
            }

            items(poets) { poet ->

                Card(
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        text = poet,
                        modifier = Modifier.padding(16.dp)
                    )
                }
            }
        }
    }
}