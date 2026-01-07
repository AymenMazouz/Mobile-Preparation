
/**
 * Représente un joueur
 *
 * @param name Nom du joueur
 * @param color Couleur des pièces (Color.Red ou Color.Black)
 * @param isKingSide true si le joueur commence en haut
 */

package com.example.checkers.model

import androidx.compose.ui.graphics.Color

/**
 * Représente un joueur
 */
data class Player(
    val name: String,
    val color: Color,
    val isKingSide: Boolean = false
)

/**
 * Configuration du jeu (nouveau !)
 */
data class GameConfig(
    val player1: Player,
    val player2: Player,
    val boardSize: Int  // 6, 8 ou 10
)