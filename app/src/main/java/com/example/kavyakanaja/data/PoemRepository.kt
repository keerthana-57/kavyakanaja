package com.example.kavyakanaja.data

import android.content.Context
import com.example.kavyakanaja.R
import org.json.JSONArray
import java.util.Calendar

object PoemRepository {

    fun loadPoems(context: Context): List<Poem> {

        val json = context.assets.open("poems.json")
            .bufferedReader().use { it.readText() }

        val array = JSONArray(json)

        val images = listOf(
            R.drawable.poem1,
            R.drawable.poem2,
            R.drawable.poem3
        )

        val poems = mutableListOf<Poem>()

        for (i in 0 until array.length()) {

            val obj = array.getJSONObject(i)

            val wordsObj = obj.getJSONObject("difficultWords")
            val map = mutableMapOf<String, String>()

            wordsObj.keys().forEach { key ->
                map[key] = wordsObj.getString(key)
            }

            poems.add(
                Poem(
                    title = obj.getString("title"),
                    poet = obj.getString("poet"),
                    category = obj.getString("category"),   // ✅ FIX
                    content = obj.getString("content"),
                    meaning = obj.getString("meaning"),
                    difficultWords = map,
                    imageRes = images[i % images.size]
                )
            )
        }

        return poems
    }

    // ⭐ Poem of the Day
    fun getPoemOfDay(poems: List<Poem>): Poem {
        val day = Calendar.getInstance().get(Calendar.DAY_OF_YEAR)
        return poems[day % poems.size]
    }
}