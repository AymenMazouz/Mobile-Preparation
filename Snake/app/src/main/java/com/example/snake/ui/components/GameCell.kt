package com.example.snake.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

/**
 * Type de cellule
 */
enum class CellType {
    EMPTY, SNAKE_HEAD, SNAKE_BODY, FOOD
}

/**
 * Case de la grille de jeu
 *
 * 🎓 Composant réutilisable avec rendu visuel conditionnel
 */
@Composable
fun GameCell(
    type: CellType,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .aspectRatio(1f)  // Carré
            .background(
                when (type) {
                    CellType.EMPTY -> Color(0xFFF5F5F5)  // Gris très clair
                    CellType.SNAKE_HEAD -> Color(0xFF2E7D32)  // Vert foncé
                    CellType.SNAKE_BODY -> Color(0xFF4CAF50)  // Vert
                    CellType.FOOD -> Color(0xFFFF5252)  // Rouge
                }
            )
            .border(
                width = 0.5.dp,
                color = Color(0xFFE0E0E0)
            ),
        contentAlignment = Alignment.Center
    ) {
        when (type) {
            CellType.SNAKE_HEAD -> {
                Text(
                    text = "👁",
                    fontSize = 16.sp
                )
            }
            CellType.FOOD -> {
                Box(
                    modifier = Modifier
                        .fillMaxSize(0.6f)
                        .background(Color(0xFFFF5252), CircleShape)
                )
            }
            else -> {}
        }
    }
}

@Preview(showBackground = true)
@Composable
fun GameCellPreview() {
    Row {
        GameCell(CellType.EMPTY)
        GameCell(CellType.SNAKE_HEAD)
        GameCell(CellType.SNAKE_BODY)
        GameCell(CellType.FOOD)
    }
}