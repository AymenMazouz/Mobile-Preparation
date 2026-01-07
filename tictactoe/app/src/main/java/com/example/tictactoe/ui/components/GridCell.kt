package com.example.tictactoe.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

/**
 * Case cliquable de la grille
 *
 * 🎓 Composant réutilisable avec gestion visuelle
 */
@Composable
fun GridCell(
    symbol: String,
    isWinningCell: Boolean = false,
    modifier: Modifier = Modifier,
    onClick: () -> Unit = {}
) {
    Box(
        modifier = modifier
            .aspectRatio(1f)  // Carré
            .background(
                if (isWinningCell) Color(0xFF4CAF50).copy(alpha = 0.3f)  // Vert clair
                else Color.White
            )
            .border(
                width = 2.dp,
                color = Color(0xFF424242)  // Gris foncé
            )
            .clickable(enabled = symbol.isEmpty(), onClick = onClick),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = symbol,
            fontSize = 48.sp,
            color = when (symbol) {
                "❌" -> Color(0xFFE91E63)  // Rose/Rouge
                "⭕" -> Color(0xFF2196F3)  // Bleu
                else -> Color.Transparent
            }
        )
    }
}

@Preview(showBackground = true)
@Composable
fun GridCellPreview() {
    Row {
        GridCell("")
        GridCell("❌")
        GridCell("⭕", isWinningCell = true)
    }
}