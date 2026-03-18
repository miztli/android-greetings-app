package com.example.greetingcardapplication

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.greetingcardapplication.ui.theme.GreetingCardApplicationTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        Log.i("MainActivity", "Starting MainActivity app");
        enableEdgeToEdge()
        setContent {
            GreetingCardApplicationTheme {
                AppNavigation()
            }
        }
        Log.i("MainActivity", "Finishing MainActivity app startup");
    }
}
