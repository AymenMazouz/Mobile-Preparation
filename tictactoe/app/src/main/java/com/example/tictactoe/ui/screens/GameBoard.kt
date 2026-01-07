package com.example.tictactoe.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.tictactoe.model.Cell
import com.example.tictactoe.ui.components.GridCell

/**
 * Grille de jeu (sans état)
 *
 * 🎓 Utilise Column + Row pour créer une grille dynamique
 */
@Composable
fun GameBoard(
    cells: List<Cell>,
    gridSize: Int,
    winningCells: List<Cell> = emptyList(),
    modifier: Modifier = Modifier,
    onCellClick: (Cell) -> Unit = {}
) {
    Column(
        modifier = modifier.fillMaxSize(),
        verticalArrangement = Arrangement.spacedBy(4.dp)
    ) {
        for (row in 0 until gridSize) {
            Row(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                for (col in 0 until gridSize) {
                    val cell = cells.find { it.row == row && it.col == col }
                        ?: Cell(row, col)

                    val isWinning = winningCells.any {
                        it.row == cell.row && it.col == cell.col
                    }

                    GridCell(
                        symbol = cell.symbol,
                        isWinningCell = isWinning,
                        modifier = Modifier.weight(1f),
                        onClick = { onCellClick(cell) }
                    )
                }
            }
        }
    }
}

@Preview(showBackground = true, widthDp = 400, heightDp = 400)
@Composable
fun GameBoardPreview() {
    val cells = listOf(
        Cell(0, 0, "❌"),
        Cell(0, 1, "⭕"),
        Cell(1, 1, "❌"),
        Cell(2, 2, "❌")
    )
    GameBoard(
        cells = cells,
        gridSize = 3,
        winningCells = listOf(Cell(0, 0), Cell(1, 1), Cell(2, 2))
    )
}