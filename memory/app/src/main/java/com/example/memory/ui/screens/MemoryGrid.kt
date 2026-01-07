package com.example.memory.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.memory.model.Card
import com.example.memory.ui.components.MemoryCard

/**
 * Grille de cartes Memory
 *
 * 🎓 Composant SANS ÉTAT utilisant Column + Row pour le layout
 */
@Composable
fun MemoryGrid(
    cards: List<Card>,
    columns: Int,
    modifier: Modifier = Modifier,
    onCardClick: (Card) -> Unit = {}
) {
    // Divise les cartes en lignes
    val rows = cards.chunked(columns)

    Column(
        modifier = modifier.fillMaxSize(),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        rows.forEach { rowCards ->
            Row(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                rowCards.forEach { card ->
                    MemoryCard(
                        symbol = card.symbol,
                        isRevealed = card.isRevealed,
                        isMatched = card.isMatched,
                        modifier = Modifier.weight(1f),
                        onClick = { onCardClick(card) }
                    )
                }
            }
        }
    }
}

@Preview(showBackground = true, widthDp = 400, heightDp = 400)
@Composable
fun MemoryGridPreview() {
    val cards = listOf(
        Card(0, "🍎", 0, isRevealed = true),
        Card(1, "🍌", 1),
        Card(2, "🍒", 2),
        Card(3, "🍎", 0, isMatched = true),
        Card(4, "🍌", 1),
        Card(5, "🍒", 2, isMatched = true),
    )
    MemoryGrid(cards, columns = 3)
}