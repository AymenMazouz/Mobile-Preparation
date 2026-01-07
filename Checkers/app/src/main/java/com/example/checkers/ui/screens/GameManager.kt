package com.example.checkers.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.checkers.model.*

/**
 * Gestionnaire complet du jeu avec logique
 *
 * 🎓 MISE À JOUR : Supporte différentes tailles de plateau
 */
@Composable
fun GameManager(
    config: GameConfig,  // CHANGÉ : GameConfig au lieu de player1/player2
    modifier: Modifier = Modifier,
    onGameEnd: (Player) -> Unit = {}
) {
    // État du plateau
    var board by remember {
        mutableStateOf(GameBoard.initial(config.player1, config.player2, config.boardSize))
    }

    // Pièce sélectionnée
    var selectedPos by remember { mutableStateOf<Position?>(null) }

    // Mouvements valides pour la pièce sélectionnée
    var validMoves by remember { mutableStateOf<List<Position>>(emptyList()) }

    // Vérifie la victoire
    LaunchedEffect(board) {
        board.hasWinner()?.let { winner ->
            onGameEnd(winner)
        }
    }

    Column(modifier = modifier.fillMaxSize()) {
        // Barre d'informations
        Surface(
            modifier = Modifier.fillMaxWidth(),
            color = MaterialTheme.colorScheme.primaryContainer,
            tonalElevation = 4.dp
        ) {
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                // NOUVEAU : Affiche la taille du plateau
                Text(
                    text = "Plateau ${board.boardSize}×${board.boardSize}",
                    style = MaterialTheme.typography.labelMedium
                )

                Text(
                    text = "Tour de : ${board.currentPlayer.name}",
                    style = MaterialTheme.typography.titleLarge
                )
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text("🔴 Capturées: ${board.capturedByRed}")
                    Text("⚫ Capturées: ${board.capturedByBlack}")
                }
            }
        }

        // Plateau
        Box(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
                .padding(8.dp),
            contentAlignment = Alignment.Center
        ) {
            CheckersBoard(
                board = board,
                selectedPos = selectedPos,
                validMoves = validMoves,
                onSquareClick = { clickedPos ->
                    when {
                        // Clic sur une pièce du joueur actuel → sélection
                        selectedPos == null -> {
                            val piece = board.pieceAt(clickedPos)
                            if (piece?.color == board.currentPlayer.color) {
                                selectedPos = clickedPos
                                validMoves = calculateValidMoves(board, piece)
                            }
                        }

                        // Clic sur un mouvement valide → déplace
                        clickedPos in validMoves -> {
                            board = movePiece(board, selectedPos!!, clickedPos)
                            selectedPos = null
                            validMoves = emptyList()
                        }

                        // Clic ailleurs → désélection
                        else -> {
                            selectedPos = null
                            validMoves = emptyList()
                        }
                    }
                }
            )
        }
    }
}

/**
 * Calcule les mouvements valides pour une pièce
 * 🎓 MISE À JOUR : Utilise boardSize pour validation
 */
fun calculateValidMoves(board: GameBoard, piece: Piece): List<Position> {
    val moves = mutableListOf<Position>()
    val pos = piece.position
    val boardSize = board.boardSize

    // Directions : diagonales
    val directions = if (piece.isKing) {
        // Dame : peut aller dans les 4 directions
        listOf(-1 to -1, -1 to 1, 1 to -1, 1 to 1)
    } else {
        // Pion : direction dépend de la couleur
        if (piece.color == Color.Red) {
            listOf(1 to -1, 1 to 1)  // Vers le bas
        } else {
            listOf(-1 to -1, -1 to 1)  // Vers le haut
        }
    }

    for ((dRow, dCol) in directions) {
        val newPos = Position(pos.row + dRow, pos.col + dCol)

        // Vérifie si la case est valide et vide
        if (newPos.isValid(boardSize) && board.pieceAt(newPos) == null) {
            moves.add(newPos)
        }

        // Capture : sauter par-dessus un adversaire
        val jumpPos = Position(pos.row + dRow * 2, pos.col + dCol * 2)
        val middlePiece = board.pieceAt(newPos)

        if (jumpPos.isValid(boardSize) &&
            middlePiece != null &&
            middlePiece.color != piece.color &&
            board.pieceAt(jumpPos) == null) {
            moves.add(jumpPos)
        }
    }

    return moves
}

/**
 * Déplace une pièce et met à jour le plateau
 * 🎓 MISE À JOUR : Promotion adaptée à la taille
 */
fun movePiece(board: GameBoard, from: Position, to: Position): GameBoard {
    val piece = board.pieceAt(from) ?: return board

    val newPieces = board.pieces.toMutableList()
    newPieces.remove(piece)

    // Vérifie si c'est une capture
    val rowDiff = to.row - from.row
    val colDiff = to.col - from.col
    var captured = 0

    if (kotlin.math.abs(rowDiff) == 2) {
        // Capture : retire la pièce sautée
        val middlePos = Position(
            from.row + rowDiff / 2,
            from.col + colDiff / 2
        )
        board.pieceAt(middlePos)?.let {
            newPieces.remove(it)
            captured = 1
        }
    }

    // Promotion en dame si atteint l'autre bout
    val isKing = piece.isKing ||
            (piece.color == Color.Red && to.row == board.boardSize - 1) ||
            (piece.color == Color.Black && to.row == 0)

    // Ajoute la pièce à sa nouvelle position
    newPieces.add(piece.copy(position = to, isKing = isKing))

    // Change de joueur
    val nextPlayer = if (board.currentPlayer.color == Color.Red) {
        board.currentPlayer.copy(color = Color.Black)
    } else {
        board.currentPlayer.copy(color = Color.Red)
    }

    return board.copy(
        pieces = newPieces,
        currentPlayer = nextPlayer,
        capturedByRed = board.capturedByRed + if (piece.color == Color.Red) captured else 0,
        capturedByBlack = board.capturedByBlack + if (piece.color == Color.Black) captured else 0
    )
}

@Preview(showBackground = true)
@Composable
fun GameManagerPreview() {
    val config = GameConfig(
        Player("Alice", Color.Red),
        Player("Bob", Color.Black),
        6
    )
    GameManager(config)
}