package com.example.memory.ui.components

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
 * Une carte du jeu Memory
 *
 * 🎓 Composant réutilisable avec gestion visuelle d'état
 */
@Composable
fun MemoryCard(
    symbol: String,
    isRevealed: Boolean,
    isMatched: Boolean,
    modifier: Modifier = Modifier,
    onClick: () -> Unit = {}
) {
    Box(
        modifier = modifier
            .aspectRatio(1f)  // Carré
            .background(
                when {
                    isMatched -> Color.Green.copy(alpha = 0.3f)
                    isRevealed -> Color.White
                    else -> Color.Gray
                }
            )
            .border(
                width = 2.dp,
                color = if (isRevealed && !isMatched) Color.Blue else Color.Black
            )
            .clickable(enabled = !isRevealed && !isMatched, onClick = onClick),
        contentAlignment = Alignment.Center
    ) {
        if (isRevealed || isMatched) {
            Text(
                text = symbol,
                fontSize = 32.sp
            )
        } else {
            Text(
                text = "?",
                fontSize = 32.sp,
                color = Color.White
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun MemoryCardPreview() {
    Row {
        MemoryCard("🍎", isRevealed = false, isMatched = false, Modifier.size(80.dp))
        MemoryCard("🍎", isRevealed = true, isMatched = false, Modifier.size(80.dp))
        MemoryCard("🍎", isRevealed = true, isMatched = true, Modifier.size(80.dp))
    }
}