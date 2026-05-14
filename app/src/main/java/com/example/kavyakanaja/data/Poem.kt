package com.example.kavyakanaja.data

data class Poem(
    val title: String,
    val poet: String,
    val category: String,   // ⭐ NEW
    val content: String,
    val meaning: String,
    val difficultWords: Map<String, String>,
    val imageRes: Int
)