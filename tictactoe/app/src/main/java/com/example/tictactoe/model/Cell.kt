package com.example.tictactoe.model

/**
 * Représente une case de la grille
 *
 * @param row Ligne (0 à gridSize-1)
 * @param col Colonne (0 à gridSize-1)
 * @param symbol Symbole dans la case ("❌", "⭕" ou "")
 */
data class Cell(
    val row: Int,
    val col: Int,
    val symbol: String = ""
) {
    val isEmpty: Boolean get() = symbol.isEmpty()
}