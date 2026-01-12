package com.example.snake.model

/**
 * Configuration du jeu
 *
 * @param playerName Nom du joueur
 * @param gridSize Taille de la grille (10, 15 ou 20)
 */
data class GameConfig(
    val playerName: String,
    val gridSize: Int  // 10, 15 ou 20
) {
    /**
     * Vitesse du jeu (millisecondes entre chaque mouvement)
     */
    val speed: Long
        get() = when (gridSize) {
            10 -> 300L   // Lent
            15 -> 200L   // Moyen
            20 -> 150L   // Rapide
            else -> 200L
        }

    /**
     * Difficulté selon la taille
     */
    val difficultyName: String
        get() = when (gridSize) {
            10 -> "Facile (10×10)"
            15 -> "Moyen (15×15)"
            20 -> "Difficile (20×20)"
            else -> "?"
        }
}