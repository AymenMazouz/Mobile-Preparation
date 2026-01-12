package com.example.graff.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

@Composable
fun ColorPalette(
    selectedColor: Color?,
    colorList: List<Color>,
    onClickedColor: (Color) -> Unit,
    modifier: Modifier = Modifier,
    column: Boolean = false
) {
    if (column) {
        LazyColumn(modifier = modifier) {
            items(colorList) { color ->
                Box(
                    modifier = Modifier
                        .size(50.dp)
                        .padding(4.dp)
                        .background(color)
                        .border(
                            width = if (color == selectedColor) 4.dp else 1.dp,
                            color = if (color == selectedColor) Color.Red else Color.Gray
                        )
                        .clickable { onClickedColor(color) }
                )
            }
        }
    } else {
        LazyRow(modifier = modifier) {
            items(colorList) { color ->
                Box(
                    modifier = Modifier
                        .size(50.dp)
                        .padding(4.dp)
                        .background(color)
                        .border(
                            width = if (color == selectedColor) 4.dp else 1.dp,
                            color = if (color == selectedColor) Color.Red else Color.Gray
                        )
                        .clickable { onClickedColor(color) }
                )
            }
        }
    }
}
