package com.example.chess.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.Dp

@Composable
fun ResponsiveChessBoard(cellSize: Dp) {
    BoxWithConstraints(Modifier.fillMaxSize()) {
        val rows = (maxHeight / cellSize).toInt()
        val cols = (maxWidth / cellSize).toInt()

        Column {
            repeat(rows) { row ->
                Row {
                    repeat(cols) { col ->
                        val color =
                            if ((row + col) % 2 == 0) Color.Black else Color.White
                        Box(
                            Modifier
                                .size(cellSize)
                                .background(color)
                        )
                    }
                }
            }
        }
    }
}