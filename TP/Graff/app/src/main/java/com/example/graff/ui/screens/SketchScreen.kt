package com.example.graff.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.graff.ui.components.ActiveDrawer
import com.example.graff.ui.components.ColorPalette
import com.example.graff.ui.theme.Black
import com.example.graff.ui.theme.White
import com.example.graff.ui.theme.Red
import com.example.graff.ui.theme.Blue
import com.example.graff.ui.theme.Green
import com.example.graff.ui.theme.Yellow
import com.example.graff.ui.theme.Orange
import com.example.graff.ui.theme.Violet
import com.example.graff.ui.theme.Pink
import com.example.graff.ui.theme.Cyan
@Composable
fun SketchScreen() {
    var selectedColor by remember { mutableStateOf(Color.Black) }

    Column(modifier = Modifier.fillMaxSize().padding(8.dp, top = 70.dp)) {
        ColorPalette(
            selectedColor = selectedColor,
            colorList = listOf(
                Black, White, Red, Blue,
                Green, Yellow, Orange, Violet, Pink, Cyan
            ),
            onClickedColor = { selectedColor = it },
            column = false
        )
        Spacer(modifier = Modifier.height(16.dp))
        ActiveDrawer(
            color = selectedColor,
            modifier = Modifier.fillMaxSize()
        )
    }
}
