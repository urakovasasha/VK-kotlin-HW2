package com.example.apiapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.apiapp.ui.*
import com.example.apiapp.ui.theme.APIappTheme
import com.example.apiapp.ui.theme.CatScreen

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            APIappTheme {
                CatScreen()
            }
        }
    }
}