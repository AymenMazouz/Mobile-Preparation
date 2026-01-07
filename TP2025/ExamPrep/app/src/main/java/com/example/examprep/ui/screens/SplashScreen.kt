package com.example.examprep.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.GenericShape
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.examprep.ui.components.FillBar
import kotlinx.coroutines.delay

/**
 * Écran de démarrage avec drapeau maritime et barre de progression
 *
 * Affiche le drapeau Alpha (A), lance une animation de chargement de 2s,
 * puis affiche un bouton "Start"
 *
 * @param modifier Modificateurs pour personnaliser l'apparence
 * @param onClick Callback appelé quand on clique sur "Start"
 */
@Composable
fun SplashScreen(
    modifier: Modifier = Modifier,
    onClick: () -> Unit = {}
) {
    // État : progression de chargement (0f à 1f)
    var fillRatio by remember { mutableStateOf(0f) }

    // État : le chargement est-il terminé ?
    var isLoadingComplete by remember { mutableStateOf(false) }

    // Animation lancée au démarrage de la composition
    // Unit = clé constante, donc ce code ne s'exécute qu'une fois
    LaunchedEffect(Unit) {
        val totalSteps = 20  // 20 étapes d'animation
        val delayPerStep = 100L  // 100ms entre chaque étape (20 * 100ms = 2000ms = 2s)

        repeat(totalSteps) {
            delay(delayPerStep)
            fillRatio += 1f / totalSteps  // Augmente de 5% à chaque étape
        }

        fillRatio = 1f  // Force à 100% pour éviter les erreurs d'arrondi
        isLoadingComplete = true  // Active le bouton
    }

    Box(
        modifier = modifier.fillMaxSize()
    ) {
        // DRAPEAU ALPHA (A) : Blanc avec découpe bleue
        // Simplifié : moitié blanche, moitié bleue verticalement
        val triangleShape = GenericShape { size, _ ->
            moveTo(0f, 0f)
            lineTo(size.width, 0f)
            lineTo(150f, size.height / 2)
            lineTo(size.width, size.height)
            lineTo(0f, size.height)
            close()
        }

        Row(modifier.fillMaxWidth().height(500.dp)){
            Box(modifier.weight(2f).border(2.dp, Color.Black).fillMaxHeight())
            Box(modifier.weight(1f).clip(shape = triangleShape).background(Color.Blue).fillMaxHeight())
        }
        // Barre de progression OU bouton Start (en bas de l'écran)
        Box(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(16.dp)
                .fillMaxWidth()
        ) {
            if (isLoadingComplete) {
                // Affiche le bouton après le chargement
                Button(
                    onClick = onClick,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Start")
                }
            } else {
                // Affiche la barre pendant le chargement
                FillBar(
                    fillRatio = fillRatio,
                    modifier = Modifier.fillMaxWidth()
                )
            }
        }
    }
}


/**
 * Version avec redémarrage possible
 *
 * 🎓 Astuce : En changeant la clé d'un composant, on force sa recomposition complète
 * C'est comme si on le détruisait et le recréait
 */
@Preview(showBackground = true)
@Composable
fun RestartableSplashScreen() {
    // Clé qui change pour forcer le redémarrage
    var restartKey by remember { mutableStateOf(0) }

    // La clé en suffixe force une nouvelle composition
    key(restartKey) {
        SplashScreen(
            modifier = Modifier.fillMaxSize(),
            onClick = {
                restartKey++  // Incrémente = nouvelle clé = redémarrage
            }
        )
    }
}