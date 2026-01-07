package com.example.tictactoe.model

/**
 * Configuration du jeu
 *
 * @param player1Name Nom joueur 1
 * @param player2Name Nom joueur 2
 * @param gridSize Taille de la grille (3, 4 ou 5)
 */
data class GameConfig(
    val player1Name: String,
    val player2Name: String,
    val gridSize: Int  // 3, 4 ou 5
) {
    /**
     * Nombre de symboles à aligner pour gagner
     */
    val winLength: Int get() = gridSize

    /**
     * Difficulté selon la taille
     */
    val difficultyName: String
        get() = when (gridSize) {
            3 -> "Facile (3×3)"
            4 -> "Moyen (4×4)"
            5 -> "Difficile (5×5)"
            else -> "?"
        }
}