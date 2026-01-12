package com.example.snake.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.snake.model.Position
import com.example.snake.ui.components.CellType
import com.example.snake.ui.components.GameCell

/**
 * Grille de jeu (sans état)
 *
 * 🎓 Utilise Column + Row pour créer une grille dynamique
 */
@Composable
fun GameBoard(
    gridSize: Int,
    snake: List<Position>,
    food: Position,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier.fillMaxSize(),
        verticalArrangement = Arrangement.spacedBy(1.dp)
    ) {
        for (y in 0 until gridSize) {
            Row(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(1.dp)
            ) {
                for (x in 0 until gridSize) {
                    val position = Position(x, y)

                    val cellType = when {
                        position == snake.first() -> CellType.SNAKE_HEAD
                        position in snake -> CellType.SNAKE_BODY
                        position == food -> CellType.FOOD
                        else -> CellType.EMPTY
                    }

                    GameCell(
                        type = cellType,
                        modifier = Modifier.weight(1f)
                    )
                }
            }
        }
    }
}

@Preview(showBackground = true, widthDp = 400, heightDp = 400)
@Composable
fun GameBoardPreview() {
    GameBoard(
        gridSize = 10,
        snake = listOf(
            Position(5, 5),
            Position(5, 6),
            Position(5, 7)
        ),
        food = Position(8, 3)
    )
}