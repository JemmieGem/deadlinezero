package com.example.deadlinezero

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import com.example.deadlinezero.ui.theme.DeadlineZeroTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            DeadlineZeroTheme {
                Surface(
                    modifier = Modifier.fillMaxSize()
                ) {
                    // Navigation will go here on Day 2
                }
            }
        }
    }
}