package com.example.chess

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import com.example.chess.components.AnimatedChessBoard
import com.example.chess.components.ControlPanel

@Composable
fun ChessScreen() {
    var cellSize by remember { mutableStateOf(20f) }
    var animate by remember { mutableStateOf(false) }

    Column(Modifier.fillMaxSize()) {
        ControlPanel(
            cellSize = cellSize,
            onCellSizeChange = { cellSize = it },
            animate = animate,
            onAnimateChange = { animate = it }
        )

        Box(Modifier.weight(1f)) {
            AnimatedChessBoard(
                animate = animate,
                initialCellSize = cellSize
            ) {
                animate = false
            }
        }
    }
}