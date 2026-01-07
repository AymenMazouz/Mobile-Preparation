package com.example.examprep.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.examprep.ui.components.JigsawPiece

/**
 * Affiche une grille de pièces de puzzle
 *
 * Composant SANS ÉTAT : il affiche simplement les pièces selon la permutation donnée.
 * La logique de gestion (sélection, échange) est gérée par le parent (JigsawManager)
 *
 * @param puzzleId Identifiant du puzzle
 * @param permutation Tableau indiquant quelle pièce afficher à chaque position
 * @param difficulty Taille du puzzle (2 = 2x2, 3 = 3x3, etc.)
 * @param modifier Modificateurs pour personnaliser l'apparence
 * @param firstSelectedPos Position de la première pièce sélectionnée (null si aucune)
 * @param secondSelectedPos Position de la deuxième pièce sélectionnée (null si aucune)
 * @param onClick Callback appelé avec la position cliquée
 */
@Composable
fun Jigsaw(
    puzzleId: String,
    permutation: IntArray,
    difficulty: Int,
    modifier: Modifier = Modifier,
    firstSelectedPos: Int? = null,
    secondSelectedPos: Int? = null,
    onClick: (Int) -> Unit = {}
) {
    LazyVerticalGrid(
        columns = GridCells.Fixed(difficulty),  // Grille NxN
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(4.dp),
        horizontalArrangement = Arrangement.spacedBy(2.dp),
        verticalArrangement = Arrangement.spacedBy(2.dp)
    ) {
        items(permutation.size) { position ->
            // À la position X, on affiche la pièce numéro permutation[X]
            val pieceRank = permutation[position]

            // Détermine la couleur de bordure selon la sélection
            val borderColor = when (position) {
                firstSelectedPos -> Color.Red      // 1ère pièce cliquée
                secondSelectedPos -> Color.Blue    // 2ème pièce cliquée
                else -> null                        // Pas de bordure
            }

            JigsawPiece(
                puzzleId = puzzleId,
                pieceRank = pieceRank,
                modifier = Modifier.padding(2.dp),
                borderColor = borderColor,
                onClick = { onClick(position) }  // Informe le parent de la position cliquée
            )
        }
    }
}

@Preview(showBackground = true, widthDp = 400, heightDp = 400)
@Composable
fun JigsawPreview() {
    // Exemple avec un puzzle 3x3 mélangé
    Jigsaw(
        puzzleId = "example",
        permutation = intArrayOf(3, 1, 5, 8, 6, 2, 0, 7, 4),
        difficulty = 3,
        firstSelectedPos = 0,  // Position 0 a une bordure rouge
        secondSelectedPos = 4   // Position 4 a une bordure bleue
    )
}