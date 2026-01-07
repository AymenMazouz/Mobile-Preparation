package com.example.tictactoe.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.tictactoe.model.Cell
import com.example.tictactoe.model.GameConfig
import com.example.tictactoe.model.Player

/**
 * Écran de jeu avec logique complète
 *
 * 🎓 Gestion d'état + logique de victoire + communication
 */
@Composable
fun GameScreen(
    config: GameConfig,
    modifier: Modifier = Modifier,
    onGameEnd: (Player?, Boolean) -> Unit = { _, _ -> }  // winner, isDraw
) {
    val player1 = Player(config.player1Name, "❌")
    val player2 = Player(config.player2Name, "⭕")

    // État : grille de cellules
    var cells by remember {
        mutableStateOf(
            List(config.gridSize * config.gridSize) { index ->
                Cell(index / config.gridSize, index % config.gridSize)
            }
        )
    }

    // État : joueur actuel
    var currentPlayer by remember { mutableStateOf(player1) }

    // État : cellules gagnantes
    var winningCells by remember { mutableStateOf<List<Cell>>(emptyList()) }

    // État : partie terminée
    var gameEnded by remember { mutableStateOf(false) }

    Column(modifier = modifier.fillMaxSize()) {
        // Barre d'info
        Surface(
            modifier = Modifier.fillMaxWidth(),
            color = if (currentPlayer.symbol == "❌") {
                Color(0xFFFFEBEE)
            } else {
                Color(0xFFE3F2FD)
            }
        ) {
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Text(
                    text = config.difficultyName,
                    style = MaterialTheme.typography.labelMedium
                )

                if (gameEnded) {
                    Text(
                        text = "Partie terminée !",
                        style = MaterialTheme.typography.titleLarge
                    )
                } else {
                    Text(
                        text = "Tour de : ${currentPlayer.name} ${currentPlayer.symbol}",
                        style = MaterialTheme.typography.titleLarge
                    )
                }
            }
        }

        // Grille de jeu
        Box(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
                .padding(16.dp),
            contentAlignment = Alignment.Center
        ) {
            GameBoard(
                cells = cells,
                gridSize = config.gridSize,
                winningCells = winningCells,
                onCellClick = { cell ->
                    if (gameEnded || cell.symbol.isNotEmpty()) return@GameBoard

                    // Joue le coup
                    cells = cells.map {
                        if (it.row == cell.row && it.col == cell.col) {
                            it.copy(symbol = currentPlayer.symbol)
                        } else {
                            it
                        }
                    }

                    // Vérifie la victoire
                    val winner = checkWinner(cells, config.gridSize, config.winLength)
                    if (winner != null) {
                        winningCells = winner
                        gameEnded = true
                        onGameEnd(currentPlayer, false)
                        return@GameBoard
                    }

                    // Vérifie le match nul
                    if (cells.all { !it.isEmpty }) {
                        gameEnded = true
                        onGameEnd(null, true)
                        return@GameBoard
                    }

                    // Change de joueur
                    currentPlayer = if (currentPlayer == player1) player2 else player1
                }
            )
        }
    }
}

/**
 * Vérifie s'il y a un gagnant
 * Retourne la liste des cellules gagnantes, ou null
 */
fun checkWinner(cells: List<Cell>, gridSize: Int, winLength: Int): List<Cell>? {
    // Vérifie les lignes
    for (row in 0 until gridSize) {
        for (startCol in 0..gridSize - winLength) {
            val line = (0 until winLength).map { cells.find { c -> c.row == row && c.col == startCol + it }!! }
            if (line.all { !it.isEmpty && it.symbol == line[0].symbol }) {
                return line
            }
        }
    }

    // Vérifie les colonnes
    for (col in 0 until gridSize) {
        for (startRow in 0..gridSize - winLength) {
            val line = (0 until winLength).map { cells.find { c -> c.row == startRow + it && c.col == col }!! }
            if (line.all { !it.isEmpty && it.symbol == line[0].symbol }) {
                return line
            }
        }
    }

    // Vérifie les diagonales (↘)
    for (startRow in 0..gridSize - winLength) {
        for (startCol in 0..gridSize - winLength) {
            val line = (0 until winLength).map {
                cells.find { c -> c.row == startRow + it && c.col == startCol + it }!!
            }
            if (line.all { !it.isEmpty && it.symbol == line[0].symbol }) {
                return line
            }
        }
    }

    // Vérifie les diagonales (↙)
    for (startRow in 0..gridSize - winLength) {
        for (startCol in winLength - 1 until gridSize) {
            val line = (0 until winLength).map {
                cells.find { c -> c.row == startRow + it && c.col == startCol - it }!!
            }
            if (line.all { !it.isEmpty && it.symbol == line[0].symbol }) {
                return line
            }
        }
    }

    return null
}

@Preview(showBackground = true)
@Composable
fun GameScreenPreview() {
    GameScreen(
        config = GameConfig("Alice", "Bob", 3)
    )
}