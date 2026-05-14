package com.example.kavyakanaja

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.delay

class SplashActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {

            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {

                Text(
                    text = "Kavya-Kanaja",
                    fontSize = 34.sp
                )
            }

            LaunchedEffect(Unit) {

                delay(3000)

                startActivity(
                    Intent(
                        this@SplashActivity,
                        MainActivity::class.java
                    )
                )

                finish()
            }
        }
    }
}