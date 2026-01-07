package com.example.memory.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.memory.model.Card
import com.example.memory.model.GameConfig
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

/**
 * Écran de jeu avec logique complète
 *
 * 🎓 Gestion d'état complexe + communication avec composants enfants
 */
@Composable
fun GameScreen(
    config: GameConfig,
    modifier: Modifier = Modifier,
    onWin: (Int) -> Unit = {}  // Callback avec nombre de coups
) {
    // Symboles disponibles
    val symbols = listOf(
        "🍎", "🍌", "🍒", "🍇", "🍊", "🍋",
        "🍓", "🥝", "🍑", "🍐", "🥭", "🍍"
    )

    // État : cartes du jeu
    var cards by remember {
        mutableStateOf(createCards(config.totalCards / 2, symbols))
    }

    // État : première carte révélée
    var firstCard by remember { mutableStateOf<Card?>(null) }

    // État : deuxième carte révélée
    var secondCard by remember { mutableStateOf<Card?>(null) }

    // État : nombre de coups
    var moves by remember { mutableIntStateOf(0) }

    // État : paires trouvées
    var pairsFound by remember { mutableIntStateOf(0) }

    val totalPairs = config.totalCards / 2

    // Scope pour lancer des coroutines
    val scope = rememberCoroutineScope()

    // Effet : vérifie la victoire
    LaunchedEffect(pairsFound) {
        if (pairsFound == totalPairs) {
            delay(500)
            onWin(moves)
        }
    }

    // Effet : compare les deux cartes révélées
    LaunchedEffect(firstCard, secondCard) {
        if (firstCard != null && secondCard != null) {
            delay(1000)  // Attend 1 seconde

            if (firstCard!!.pairId == secondCard!!.pairId) {
                // Paire trouvée !
                cards = cards.map {
                    if (it.id == firstCard!!.id || it.id == secondCard!!.id) {
                        it.copy(isMatched = true)
                    } else {
                        it
                    }
                }
                pairsFound++
            } else {
                // Pas la bonne paire, on cache
                cards = cards.map {
                    if (it.id == firstCard!!.id || it.id == secondCard!!.id) {
                        it.copy(isRevealed = false)
                    } else {
                        it
                    }
                }
            }

            // Réinitialise les sélections
            firstCard = null
            secondCard = null
        }
    }

    Column(modifier = modifier.fillMaxSize()) {
        // Barre d'info
        Surface(
            modifier = Modifier.fillMaxWidth(),
            color = MaterialTheme.colorScheme.primaryContainer
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text(
                        text = config.playerName,
                        style = MaterialTheme.typography.titleMedium
                    )
                    Text(
                        text = "Coups : $moves",
                        style = MaterialTheme.typography.bodyMedium
                    )
                }

                Text(
                    text = "$pairsFound / $totalPairs paires",
                    style = MaterialTheme.typography.titleMedium
                )
            }
        }

        // Grille de cartes
        Box(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
                .padding(16.dp)
        ) {
            MemoryGrid(
                cards = cards,
                columns = config.columns,
                onCardClick = { card ->
                    // Ignore si déjà deux cartes révélées ou carte déjà matchée
                    if (firstCard != null && secondCard != null) return@MemoryGrid
                    if (card.isMatched || card.isRevealed) return@MemoryGrid

                    // Révèle la carte
                    cards = cards.map {
                        if (it.id == card.id) it.copy(isRevealed = true) else it
                    }

                    // Gère la sélection
                    when {
                        firstCard == null -> {
                            firstCard = card
                        }
                        secondCard == null -> {
                            secondCard = card
                            moves++
                        }
                    }
                }
            )
        }
    }
}

/**
 * Crée et mélange les cartes
 */
fun createCards(pairCount: Int, symbols: List<String>): List<Card> {
    val cards = mutableListOf<Card>()
    var id = 0

    // Crée les paires
    for (i in 0 until pairCount) {
        val symbol = symbols[i % symbols.size]
        cards.add(Card(id++, symbol, i))
        cards.add(Card(id++, symbol, i))
    }

    // Mélange
    return cards.shuffled()
}

@Preview(showBackground = true)
@Composable
fun GameScreenPreview() {
    GameScreen(
        config = GameConfig("Alice", 2)
    )
}