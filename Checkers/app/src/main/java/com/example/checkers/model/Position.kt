package com.example.checkers.model

/**
 * Position sur le plateau (0,0) = coin supérieur gauche
 */
data class Position(
    val row: Int,
    val col: Int
) {
    /**
     * Vérifie si la position est valide selon la taille du plateau
     */
    fun isValid(boardSize: Int): Boolean = row in 0 until boardSize && col in 0 until boardSize
}