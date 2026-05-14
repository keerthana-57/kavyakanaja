package com.example.kavyakanaja.ui.screens
import android.content.Context
import androidx.compose.foundation.clickable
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
fun FavoritesScreen(nav: NavController) {

    val context = androidx.compose.ui.platform.LocalContext.current
    val prefs = context.getSharedPreferences(
        "favorites",
        Context.MODE_PRIVATE
    )

    val items =
        prefs.getStringSet("poems", setOf())?.toList() ?: emptyList()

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
                    text = "Favorites",
                    fontSize = 28.sp
                )
            }

            items(items) { title ->

                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable {
                            nav.navigate("detail/$title")
                        }
                ) {
                    Text(
                        text = title,
                        modifier = Modifier.padding(16.dp)
                    )
                }
            }
        }
    }
}