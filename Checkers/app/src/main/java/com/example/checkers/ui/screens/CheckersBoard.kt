package com.example.checkers.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.checkers.model.GameBoard
import com.example.checkers.model.Player
import com.example.checkers.model.Position
import com.example.checkers.ui.components.CheckersPiece

/**
 * Plateau de jeu dynamique (6×6, 8×8 ou 10×10)
 *
 * 🎓 MISE À JOUR : Supporte différentes tailles de plateau
 */
@Composable
fun CheckersBoard(
    board: GameBoard,
    selectedPos: Position? = null,
    validMoves: List<Position> = emptyList(),
    modifier: Modifier = Modifier,
    onSquareClick: (Position) -> Unit = {}
) {
    val boardSize = board.boardSize

    Column(
        modifier = modifier
            .fillMaxSize()
            .aspectRatio(1f)
            .border(2.dp, Color.Black)
    ) {
        repeat(boardSize) { row ->
            Row(Modifier.weight(1f)) {
                repeat(boardSize) { col ->
                    val position = Position(row, col)
                    val isBlackSquare = (row + col) % 2 == 1
                    val piece = board.pieceAt(position)
                    val isValidMove = position in validMoves

                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .fillMaxHeight()
                            .background(
                                when {
                                    isValidMove -> Color.Green.copy(alpha = 0.3f)
                                    isBlackSquare -> Color.DarkGray
                                    else -> Color.White
                                }
                            )
                            .clickable { onSquareClick(position) },
                        contentAlignment = Alignment.Center
                    ) {
                        // Affiche la pièce si présente
                        piece?.let {
                            CheckersPiece(
                                color = it.color,
                                isKing = it.isKing,
                                isSelected = position == selectedPos
                            )
                        }
                    }
                }
            }
        }
    }
}

@Preview(showBackground = true, widthDp = 400, heightDp = 400)
@Composable
fun CheckersBoardPreview() {
    val p1 = Player("Alice", Color.Red)
    val p2 = Player("Bob", Color.Black)
    CheckersBoard(
        board = GameBoard.initial(p1, p2, 6),  // Test avec 6×6
        selectedPos = Position(1, 1)
    )
}