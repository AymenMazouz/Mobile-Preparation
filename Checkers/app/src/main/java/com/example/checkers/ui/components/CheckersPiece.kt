package com.example.checkers.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

/**
 * Pièce de jeu de dames (pion ou dame)
 *
 * @param color Couleur de la pièce
 * @param isKing true si c'est une dame (affiche une couronne)
 * @param isSelected true pour afficher une bordure jaune
 * @param modifier Modificateurs
 * @param onClick Callback du clic
 */
@Composable
fun CheckersPiece(
    color: Color,
    isKing: Boolean = false,
    isSelected: Boolean = false,
    modifier: Modifier = Modifier,
    onClick: () -> Unit = {}
) {
    Box(
        modifier = modifier
            .aspectRatio(1f)
            .padding(8.dp)
            .clip(CircleShape)
            .background(color)
            .then(
                if (isSelected) {
                    Modifier.border(4.dp, Color.Yellow, CircleShape)
                } else {
                    Modifier
                }
            )
            .clickable(onClick = onClick),
        contentAlignment = Alignment.Center
    ) {
        if (isKing) {
            Text(
                text = "♔",  // Symbole couronne
                fontSize = 32.sp,
                color = Color.White
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun CheckersPiecePreview() {
    Row {
        CheckersPiece(color = Color.Red)
        CheckersPiece(color = Color.Black, isKing = true)
        CheckersPiece(color = Color.Red, isSelected = true)
    }
}