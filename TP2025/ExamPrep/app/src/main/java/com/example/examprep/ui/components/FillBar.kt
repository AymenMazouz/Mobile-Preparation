package com.example.examprep.ui.components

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
 * Barre de progression réutilisable
 *
 * Affiche une barre blanche qui se remplit progressivement en noir
 * avec un texte indiquant le pourcentage au centre
 *
 * @param fillRatio Ratio de remplissage entre 0f (vide) et 1f (plein)
 * @param modifier Modificateurs pour personnaliser l'apparence
 */
@Composable
fun FillBar(
    fillRatio: Float,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(50.dp)
            .background(Color.White),  // Fond blanc pour la barre vide
        contentAlignment = Alignment.Center  // Centre le texte
    ) {
        // Partie noire (remplie) - se superpose au fond blanc
        Box(
            modifier = Modifier
                .fillMaxHeight()
                .fillMaxWidth(fillRatio)  // Largeur proportionnelle au ratio
                .align(Alignment.CenterStart)  // Commence à gauche
                .background(Color.Black)
        )

        // Texte du pourcentage (au-dessus de tout grâce à l'ordre)
        Text(
            text = "${(fillRatio * 100).toInt()}%",
            color = Color.Gray,
            fontSize = 18.sp
        )
    }
}

// Preview pour tester le composant sans lancer l'app
@Preview(showBackground = true)
@Composable
fun FillBarPreview() {
    Column {
        Spacer(modifier = Modifier.height(240.dp))

        Text("Barre vide (0%)")
        FillBar(fillRatio = 0f)

        Spacer(modifier = Modifier.height(8.dp))

        Text("Barre à moitié (50%)")
        FillBar(fillRatio = 0.5f)

        Spacer(modifier = Modifier.height(8.dp))

        Text("Barre pleine (100%)")
        FillBar(fillRatio = 1f)
    }
}