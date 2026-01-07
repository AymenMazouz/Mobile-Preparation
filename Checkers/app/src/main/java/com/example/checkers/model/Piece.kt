package com.example.checkers.model

import androidx.compose.ui.graphics.Color

/**
 * Représente une pièce de jeu
 *
 * @param position Position actuelle
 * @param color Couleur de la pièce
 * @param isKing true si la pièce est une dame
 */
data class Piece(
    val position: Position,
    val color: Color,
    val isKing: Boolean = false
)