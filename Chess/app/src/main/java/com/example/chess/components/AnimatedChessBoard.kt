package com.example.chess.components

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import kotlinx.coroutines.delay
import androidx.compose.ui.unit.dp

@Composable
fun AnimatedChessBoard(
    animate: Boolean,
    initialCellSize: Float,
    onFinished: () -> Unit
) {
    var cellSize by remember { mutableStateOf(initialCellSize) }

    LaunchedEffect(animate) {
        if (animate) {
            cellSize = 10f
            while (cellSize < 80f) {
                cellSize += 5f
                delay(100)
            }
            onFinished()
        }
    }


    ResponsiveChessBoard(cellSize.dp)
}