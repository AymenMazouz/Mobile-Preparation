package com.example.memory.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.memory.ui.components.ProgressBar
import kotlinx.coroutines.delay

/**
 * Écran de démarrage avec animation
 *
 * 🎓 Utilise LaunchedEffect pour l'animation + communication parent-enfant
 */
@Composable
fun SplashScreen(
    modifier: Modifier = Modifier,
    onStart: () -> Unit = {}
) {
    // État : progression de chargement
    var progress by remember { mutableFloatStateOf(0f) }

    // État : affichage du bouton
    var showButton by remember { mutableStateOf(false) }

    // Effet : animation au démarrage
    LaunchedEffect(Unit) {
        repeat(20) {
            delay(100)  // 100ms × 20 = 2 secondes
            progress += 0.05f  // +5% à chaque fois
        }
        progress = 1f
        showButton = true
    }

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(
                Color(0xFF6200EE)  // Violet
            ),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(32.dp)
        ) {
            // Titre avec emojis
            Text(
                text = "🧠",
                fontSize = 80.sp
            )

            Text(
                text = "JEU MEMORY",
                fontSize = 40.sp,
                color = Color.White
            )

            // Barre de progression OU bouton
            if (showButton) {
                Button(
                    onClick = onStart,
                    modifier = Modifier.width(200.dp)
                ) {
                    Text("JOUER")
                }
            } else {
                ProgressBar(
                    progress = progress,
                    modifier = Modifier.width(250.dp)
                )
            }
        }
    }
}

@Preview
@Composable
fun SplashScreenPreview() {
    SplashScreen()
}