package com.example.chess.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Slider
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun ControlPanel(
    cellSize: Float,
    onCellSizeChange: (Float) -> Unit,
    animate: Boolean,
    onAnimateChange: (Boolean) -> Unit
) {
    Column(Modifier.padding(16.dp)) {
        Text("Taille des cases: ${cellSize.toInt()} dp")
        Slider(
            value = cellSize,
            onValueChange = onCellSizeChange,
            valueRange = 10f..80f
        )
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text("Animation")
            Switch(animate, onCheckedChange = onAnimateChange)
        }
    }
}