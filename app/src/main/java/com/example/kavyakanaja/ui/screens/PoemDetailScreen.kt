package com.example.kavyakanaja.ui.screens

import android.content.Context
import android.speech.tts.TextToSpeech
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.blur
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.kavyakanaja.data.PoemRepository
import java.util.Locale

@OptIn(
    ExperimentalMaterial3Api::class,
    ExperimentalLayoutApi::class
)
@Composable
fun PoemDetailScreen(
    nav: NavController,
    title: String
) {

    val context = LocalContext.current

    val poems = remember { PoemRepository.loadPoems(context) }
    val poem = poems.find { it.title == title }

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

    val prefs = context.getSharedPreferences("favorites", Context.MODE_PRIVATE)

    var showMeaning by remember { mutableStateOf(false) }
    var selectedWord by remember { mutableStateOf<String?>(null) }

    if (poem == null) {
        Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            Text("Poem not found")
        }
        return
    }

    Box(modifier = Modifier.fillMaxSize()) {

        // 🌄 Background Image
        Image(
            painter = painterResource(id = poem.imageRes),
            contentDescription = null,
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .fillMaxSize()
                .blur(18.dp)
        )

        // Dark overlay
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(Color.Black.copy(alpha = 0.55f))
        )

        // 🔙 Top Bar with Back Arrow
        TopAppBar(
            title = { Text(poem.title, color = Color.White) },
            navigationIcon = {
                IconButton(onClick = { nav.popBackStack() }) {
                    Icon(Icons.Default.ArrowBack, contentDescription = "Back", tint = Color.White)
                }
            },
            colors = TopAppBarDefaults.topAppBarColors(
                containerColor = Color.Transparent
            )
        )

        // 📜 Content
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(top = 100.dp, start = 16.dp, end = 16.dp, bottom = 16.dp)
                .verticalScroll(rememberScrollState())
        ) {

            Card(
                shape = RoundedCornerShape(24.dp),
                colors = CardDefaults.cardColors(
                    containerColor = Color.White.copy(alpha = 0.15f)
                )
            ) {

                Column(modifier = Modifier.padding(16.dp)) {

                    Text(poem.poet, color = Color.White)

                    Spacer(Modifier.height(12.dp))

                    // ⭐ Clickable Words
                    val words = poem.content.split(" ")

                    FlowRow {
                        words.forEach { word ->
                            Text(
                                text = "$word ",
                                color = Color.White,
                                modifier = Modifier.clickable {
                                    if (poem.difficultWords.containsKey(word)) {
                                        selectedWord = word
                                    }
                                }
                            )
                        }
                    }
                }
            }

            Spacer(Modifier.height(20.dp))

            // 🔊 Voice Controls
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {

                Button(
                    onClick = {
                        tts.speak(poem.content, TextToSpeech.QUEUE_FLUSH, null, null)
                    },
                    modifier = Modifier.weight(1f)
                ) {
                    Icon(Icons.Default.PlayArrow, null)
                    Text(" Listen")
                }

                Button(
                    onClick = { tts.stop() },
                    modifier = Modifier.weight(1f)
                ) {
                    Text("Stop")
                }
            }

            Spacer(Modifier.height(10.dp))

            // ❤️ Meaning + Favorite
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {

                Button(
                    onClick = { showMeaning = !showMeaning },
                    modifier = Modifier.weight(1f)
                ) {
                    Text("Meaning")
                }

                Button(
                    onClick = {
                        val set = prefs.getStringSet("poems", mutableSetOf())
                            ?.toMutableSet() ?: mutableSetOf()
                        set.add(poem.title)
                        prefs.edit().putStringSet("poems", set).apply()
                    },
                    modifier = Modifier.weight(1f)
                ) {
                    Icon(Icons.Default.Favorite, null)
                    Text(" Save")
                }
            }

            if (showMeaning) {

                Spacer(Modifier.height(16.dp))

                Card(
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = Color.White.copy(alpha = 0.15f)
                    )
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {

                        Text("Meaning", color = Color.White)

                        Spacer(Modifier.height(8.dp))

                        Text(poem.meaning, color = Color.White)
                    }
                }
            }
        }
    }

    // ⭐ Word Popup
    if (selectedWord != null) {
        AlertDialog(
            onDismissRequest = { selectedWord = null },
            confirmButton = {
                Button(onClick = { selectedWord = null }) {
                    Text("OK")
                }
            },
            text = {
                Text(poem.difficultWords[selectedWord] ?: "")
            }
        )
    }
}