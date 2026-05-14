package com.example.kavyakanaja.ui.screens

import android.speech.tts.TextToSpeech
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.kavyakanaja.data.PoemRepository
import com.example.kavyakanaja.ui.components.BottomBar
import java.util.*

@Composable
fun HomeScreen(nav: NavController) {

    val context = LocalContext.current
    var query by remember { mutableStateOf("") }
    var selectedCategory by remember { mutableStateOf("All") }

    // Load poems
    val poems = remember { PoemRepository.loadPoems(context) }

    // Poem of the day
    val todayIndex =
        Calendar.getInstance().get(Calendar.DAY_OF_YEAR) % poems.size
    val todayPoem = poems[todayIndex]

    // ✅ Combined filter (search + category)
    val filteredPoems = poems.filter { poem ->
        (query.isBlank() ||
                poem.title.contains(query.trim(), true) ||
                poem.poet.contains(query.trim(), true)) &&
                (selectedCategory == "All" || poem.category == selectedCategory)
    }

    // TTS
    val tts = remember { TextToSpeech(context, null) }

    LaunchedEffect(Unit) {
        tts.language = Locale("kn", "IN")
    }

    DisposableEffect(Unit) {
        onDispose {
            tts.stop()
            tts.shutdown()
        }
    }

    Scaffold(
        bottomBar = { BottomBar(nav) },
        containerColor = Color(0xFFF8F6EE)
    ) { pad ->

        LazyColumn(
            modifier = Modifier
                .padding(pad)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {

            // 🌟 Title
            item {
                Text("Kavya-Kanaja", fontSize = 30.sp)
            }

            // 🔍 Search Bar with Icon
            item {
                OutlinedTextField(
                    value = query,
                    onValueChange = { query = it },
                    label = { Text("Search poems or poets") },

                    leadingIcon = {
                        Icon(Icons.Default.Search, contentDescription = null)
                    },

                    trailingIcon = {
                        if (query.isNotEmpty()) {
                            IconButton(onClick = { query = "" }) {
                                Icon(Icons.Default.Close, contentDescription = null)
                            }
                        }
                    },

                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true,
                    shape = RoundedCornerShape(16.dp)
                )
            }

            // ⭐ Poem of the Day
            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(22.dp)
                ) {

                    Column {

                        Image(
                            painter = painterResource(id = todayPoem.imageRes),
                            contentDescription = null,
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(180.dp),
                            contentScale = ContentScale.Crop
                        )

                        Column(modifier = Modifier.padding(16.dp)) {

                            Text("Poem of the Day")

                            Spacer(Modifier.height(6.dp))

                            Text(todayPoem.title, fontSize = 24.sp)
                            Text(todayPoem.poet)

                            Spacer(Modifier.height(12.dp))

                            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {

                                Button(onClick = {
                                    nav.navigate("detail/${todayPoem.title}")
                                }) {
                                    Text("Read")
                                }

                                Button(onClick = {
                                    tts.speak(
                                        todayPoem.content,
                                        TextToSpeech.QUEUE_FLUSH,
                                        null,
                                        null
                                    )
                                }) {
                                    Text("Listen")
                                }

                                Button(onClick = { tts.stop() }) {
                                    Text("Stop")
                                }
                            }
                        }
                    }
                }
            }

            // 📜 Poem List
            items(filteredPoems) { poem ->

                Card(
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
                            modifier = Modifier.size(90.dp),
                            contentScale = ContentScale.Crop
                        )

                        Column(modifier = Modifier.padding(12.dp)) {
                            Text(poem.title, fontSize = 18.sp)
                            Text(poem.poet)
                        }
                    }
                }
            }
        }
    }
}