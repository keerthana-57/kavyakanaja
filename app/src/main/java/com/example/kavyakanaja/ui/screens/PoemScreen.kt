package com.example.kavyakanaja.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.kavyakanaja.data.PoemRepository
import com.example.kavyakanaja.ui.components.BottomBar

@Composable
fun PoemScreen(nav: NavController) {

    val context = LocalContext.current

    val poems = remember { PoemRepository.loadPoems(context) }

    var selectedCategory by remember { mutableStateOf("All") }

    val filteredPoems = poems.filter {
        when (selectedCategory) {
            "Devotional 🕉" -> it.category == "Devotional"
            "Love ❤️" -> it.category == "Love"
            "Nature 🌿" -> it.category == "Nature"
            else -> true
        }
    }

    Scaffold(
        bottomBar = { BottomBar(nav) }
    ) { pad ->

        LazyColumn(
            modifier = Modifier
                .fillMaxSize()                  // ⭐ FIX: enables scrolling
                .padding(pad)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
            contentPadding = PaddingValues(bottom = 80.dp) // ⭐ prevents overlap
        ) {

            // 🌟 TITLE
            item {
                Text("All Poems", fontSize = 28.sp)
            }

            // ⭐ CATEGORY CHIPS (SCROLLABLE)
            item {
                LazyRow(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    contentPadding = PaddingValues(end = 8.dp)
                ) {
                    val categories = listOf(
                        "All",
                        "Devotional 🕉",
                        "Love ❤️",
                        "Nature 🌿"
                    )

                    items(categories) { cat ->

                        val isSelected = selectedCategory == cat

                        FilterChip(
                            selected = isSelected,
                            onClick = { selectedCategory = cat },
                            label = { Text(cat) }
                        )
                    }
                }
            }

            // 📜 POEM LIST
            items(filteredPoems) { poem ->

                Card(
                    shape = RoundedCornerShape(20.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable {
                            nav.navigate("detail/${poem.title}")
                        }
                ) {

                    Row {

                        Image(
                            painter = painterResource(id = poem.imageRes),
                            contentDescription = null,
                            modifier = Modifier.size(100.dp),
                            contentScale = ContentScale.Crop
                        )

                        Column(
                            modifier = Modifier
                                .padding(12.dp)
                                .fillMaxWidth()
                        ) {

                            Text(poem.title, fontSize = 18.sp)

                            Spacer(modifier = Modifier.height(4.dp))

                            Text(poem.poet)
                        }
                    }
                }
            }
        }
    }
}