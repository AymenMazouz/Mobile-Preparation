package com.example.test

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

@Composable
fun ChessBoard() {
    Column(
        Modifier
            .fillMaxSize()
            .aspectRatio(1f)
    ) {
        repeat(8) { row ->
            Row(Modifier.weight(1f)) {
                repeat(8) { col ->
                    val color =
                        if ((row + col) % 2 == 0) Color.Black else Color.White
                    Box(
                        Modifier
                            .weight(1f)
                            .fillMaxHeight()
                            .background(color)
                    )
                }
            }
        }
    }
}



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

@Preview(showBackground = true)
@Composable
fun ChessBoardPreview() {
    ResponsiveChessBoard(400.dp)
}