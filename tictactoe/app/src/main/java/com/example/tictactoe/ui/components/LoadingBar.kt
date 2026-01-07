package com.example.tictactoe.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

/**
 * Barre de chargement animée
 *
 * 🎓 Utilise Box pour superposer fond et remplissage
 */
@Composable
fun LoadingBar(
    progress: Float,  // 0f à 1f
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(50.dp)
            .background(Color(0xFFE0E0E0)),  // Gris clair
        contentAlignment = Alignment.Center
    ) {
        // Partie remplie (rouge)
        Box(
            modifier = Modifier
                .fillMaxHeight()
                .fillMaxWidth(progress)
                .align(Alignment.CenterStart)
                .background(Color(0xFFE91E63))  // Rose/Rouge
        )

        // Texte
        Text(
            text = "Chargement... ${(progress * 100).toInt()}%",
            color = if (progress > 0.5f) Color.White else Color.Black,
            fontSize = 16.sp
        )
    }
}

@Preview
@Composable
fun LoadingBarPreview() {
    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        LoadingBar(0.2f)
        LoadingBar(0.6f)
        LoadingBar(1f)
    }
}