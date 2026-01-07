package com.example.memory.model

/**
 * Configuration du jeu
 *
 * @param playerName Nom du joueur
 * @param difficulty Difficulté (2=facile 4x3, 3=moyen 4x4, 4=difficile 6x4)
 */
data class GameConfig(
    val playerName: String,
    val difficulty: Int  // 2, 3 ou 4
) {
    /**
     * Nombre total de cartes selon la difficulté
     */
    val totalCards: Int
        get() = when (difficulty) {
            2 -> 12  // 6 paires, grille 4×3
            3 -> 16  // 8 paires, grille 4×4
            4 -> 24  // 12 paires, grille 6×4
            else -> 12
        }

    /**
     * Nombre de colonnes selon la difficulté
     */
    val columns: Int
        get() = when (difficulty) {
            2 -> 4  // 4 colonnes
            3 -> 4  // 4 colonnes
            4 -> 6  // 6 colonnes
            else -> 4
        }
}