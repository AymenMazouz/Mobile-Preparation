package com.example.checkers.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.checkers.ui.components.AnimatedSquare
import kotlinx.coroutines.delay

/**
 * Écran de bienvenue avec damier animé
 *
 * Affiche un damier 8x8 avec alternance de cases animées,
 * puis un bouton "Jouer" après 2 secondes
 */
@Composable
fun WelcomeScreen(
    modifier: Modifier = Modifier,
    onClick: () -> Unit = {}
) {
    var showButton by remember { mutableStateOf(false) }

    // Active le bouton après 2 secondes
    LaunchedEffect(Unit) {
        delay(2000)
        showButton = true
    }

    Box(modifier = modifier.fillMaxSize()) {
        // Damier animé 8x8
        Column(Modifier.fillMaxSize()) {
            repeat(8) { row ->
                Row(Modifier.weight(1f)) {
                    repeat(8) { col ->
                        val isBlackSquare = (row + col) % 2 == 1

                        if (isBlackSquare) {
                            // Cases noires animées
                            AnimatedSquare(
                                modifier = Modifier.weight(1f),
                                colorStart = Color.Black,
                                colorEnd = Color.DarkGray,
                                durationMillis = 800 + (row + col) * 100  // Délai variable
                            )
                        } else {
                            // Cases blanches fixes
                            Box(
                                Modifier
                                    .weight(1f)
                                    .background(Color.White)
                            )
                        }
                    }
                }
            }
        }

        // Titre et bouton au centre
        Column(
            modifier = Modifier
                .align(Alignment.Center)
                .background(Color.White.copy(alpha = 0.9f))
                .padding(32.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Text(
                text = "🎲 JEU DE DAMES",
                style = MaterialTheme.typography.displayMedium
            )

            if (showButton) {
                Button(
                    onClick = onClick,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Jouer")
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun WelcomeScreenPreview() {
    WelcomeScreen()
}