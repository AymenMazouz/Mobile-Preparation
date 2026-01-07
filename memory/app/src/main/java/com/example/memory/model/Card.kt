package com.example.memory.model

/**
 * Représente une carte du jeu Memory
 *
 * @param id Identifiant unique de la carte
 * @param symbol Symbole affiché (emoji)
 * @param pairId Identifiant de la paire (2 cartes ont le même pairId)
 * @param isRevealed true si la carte est visible
 * @param isMatched true si la paire a été trouvée
 */
data class Card(
    val id: Int,
    val symbol: String,
    val pairId: Int,
    val isRevealed: Boolean = false,
    val isMatched: Boolean = false
)