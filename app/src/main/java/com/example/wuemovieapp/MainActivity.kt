package com.example.wuemovieapp

import android.os.Build
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.annotation.RequiresExtension
import com.example.wuemovieapp.navigation.WueAppNavigation
import com.example.wuemovieapp.ui.theme.WUEMovieAppTheme

class MainActivity : ComponentActivity() {
    @RequiresExtension(extension = Build.VERSION_CODES.S, version = 7)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            WUEMovieAppTheme {
                WueAppNavigation()
            }
        }
    }
}