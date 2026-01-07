package com.example.memory.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

/**
 * Barre de progression horizontale
 *
 * 🎓 Composant réutilisable avec Box pour superposition
 */
@Composable
fun ProgressBar(
    progress: Float,  // 0f à 1f
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(40.dp)
            .background(Color.LightGray),
        contentAlignment = Alignment.Center
    ) {
        // Partie remplie (bleu)
        Box(
            modifier = Modifier
                .fillMaxHeight()
                .fillMaxWidth(progress)
                .align(Alignment.CenterStart)
                .background(Color.Blue)
        )

        // Texte du pourcentage
        Text(
            text = "${(progress * 100).toInt()}%",
            color = Color.White
        )
    }
}

@Preview
@Composable
fun ProgressBarPreview() {
    Column {
        ProgressBar(0.3f)
        Spacer(Modifier.height(8.dp))
        ProgressBar(0.7f)
    }
}