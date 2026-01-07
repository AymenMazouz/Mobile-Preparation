package com.example.checkers.model

import androidx.compose.ui.graphics.Color

/**
 * État du plateau de jeu
 */
data class GameBoard(
    val pieces: List<Piece>,
    val currentPlayer: Player,
    val boardSize: Int,  // NOUVEAU : taille du plateau
    val capturedByRed: Int = 0,
    val capturedByBlack: Int = 0
) {
    /**
     * Trouve la pièce à une position donnée
     */
    fun pieceAt(position: Position): Piece? {
        return pieces.find { it.position == position }
    }

    /**
     * Vérifie si un joueur a gagné
     */
    fun hasWinner(): Player? {
        val redPieces = pieces.count { it.color == Color.Red }
        val blackPieces = pieces.count { it.color == Color.Black }

        return when {
            redPieces == 0 -> currentPlayer.copy(color = Color.Black)
            blackPieces == 0 -> currentPlayer.copy(color = Color.Red)
            else -> null
        }
    }

    companion object {
        /**
         * Crée un plateau initial avec les pièces placées
         *
         * @param player1 Premier joueur (Rouge)
         * @param player2 Deuxième joueur (Noir)
         * @param boardSize Taille du plateau (6, 8 ou 10)
         */
        fun initial(player1: Player, player2: Player, boardSize: Int = 8): GameBoard {
            val pieces = mutableListOf<Piece>()

            // Nombre de lignes avec des pièces = taille / 2 - 1
            // 6x6 → 2 lignes, 8x8 → 3 lignes, 10x10 → 4 lignes
            val rowsPerSide = (boardSize / 2) - 1

            // Pièces rouges (en haut)
            for (row in 0 until rowsPerSide) {
                for (col in 0 until boardSize) {
                    if ((row + col) % 2 == 1) {  // Cases noires uniquement
                        pieces.add(Piece(Position(row, col), Color.Red))
                    }
                }
            }

            // Pièces noires (en bas)
            for (row in (boardSize - rowsPerSide) until boardSize) {
                for (col in 0 until boardSize) {
                    if ((row + col) % 2 == 1) {
                        pieces.add(Piece(Position(row, col), Color.Black))
                    }
                }
            }

            return GameBoard(
                pieces = pieces,
                currentPlayer = player1,
                boardSize = boardSize
            )
        }
    }
}