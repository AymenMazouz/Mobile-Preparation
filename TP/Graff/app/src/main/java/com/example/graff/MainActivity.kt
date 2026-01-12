package com.example.graff

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.example.graff.ui.theme.GraffTheme
import com.example.graff.ui.screens.SketchScreen

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            GraffTheme {
                SketchScreen()
            }
        }
    }
}
