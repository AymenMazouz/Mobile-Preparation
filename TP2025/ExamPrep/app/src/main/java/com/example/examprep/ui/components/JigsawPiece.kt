package com.example.examprep.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import coil.compose.SubcomposeAsyncImage

/**
 * Composant réutilisable affichant une pièce de puzzle
 *
 * Charge l'image d'une pièce depuis le serveur et gère les états :
 * - Chargement : boîte grise avec "…"
 * - Erreur : boîte rouge avec "KO"
 * - Succès : affiche l'image
 *
 * @param puzzleId Identifiant du puzzle
 * @param pieceRank Numéro de la pièce (0 à N²-1 pour un puzzle NxN)
 * @param modifier Modificateurs pour personnaliser l'apparence
 * @param borderColor Couleur de bordure optionnelle (null = pas de bordure)
 * @param onClick Callback appelé lors du clic
 */
@Composable
fun JigsawPiece(
    puzzleId: String,
    pieceRank: Int,
    modifier: Modifier = Modifier,
    borderColor: Color? = null,
    onClick: () -> Unit = {}
) {
    // URL de la pièce
    val imageUrl = "https://jigsaw.plade.org/puzzle/$puzzleId/$pieceRank"

    Box(
        modifier = modifier
            .aspectRatio(1f)  // Force un carré
            .then(
                // Ajoute une bordure si une couleur est spécifiée
                if (borderColor != null) {
                    Modifier.border(4.dp, borderColor)
                } else {
                    Modifier
                }
            )
            .clickable(onClick = onClick),
        contentAlignment = Alignment.Center
    ) {
        SubcomposeAsyncImage(
            model = imageUrl,
            contentDescription = "Pièce de puzzle n°$pieceRank",
            contentScale = ContentScale.Crop,  // Remplit l'espace
            modifier = Modifier.fillMaxSize(),

            // État : pendant le chargement
            loading = {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(Color.Gray),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "…",
                        color = Color.White
                    )
                }
            },

            // État : en cas d'erreur
            error = {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(Color.Red),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "KO",
                        color = Color.White
                    )
                }
            }
        )
    }
}

@Preview(showBackground = true)
@Composable
fun JigsawPiecePreview() {
    Column {
        Text("Pièce normale")
        JigsawPiece(
            puzzleId = "example",
            pieceRank = 0,
            modifier = Modifier.size(100.dp)
        )

        Spacer(modifier = Modifier.height(16.dp))

        Text("Pièce avec bordure rouge")
        JigsawPiece(
            puzzleId = "example",
            pieceRank = 1,
            modifier = Modifier.size(100.dp),
            borderColor = Color.Red
        )
    }
}