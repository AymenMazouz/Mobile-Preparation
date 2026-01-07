package com.example.tictactoe.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.tictactoe.ui.components.LoadingBar
import kotlinx.coroutines.delay

/**
 * Écran d'accueil avec animation
 *
 * 🎓 LaunchedEffect pour animation + communication parent
 */
@Composable
fun SplashScreen(
    modifier: Modifier = Modifier,
    onStartClick: () -> Unit = {}
) {
    var progress by remember { mutableFloatStateOf(0f) }
    var showButton by remember { mutableStateOf(false) }

    // Animation de chargement (2 secondes)
    LaunchedEffect(Unit) {
        repeat(20) {
            delay(100)
            progress += 0.05f
        }
        progress = 1f
        showButton = true
    }

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(Color(0xFF1A237E)),  // Bleu foncé
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(40.dp)
        ) {
            // Logo du jeu
            Text(
                text = "❌",
                fontSize = 100.sp
            )

            Text(
                text = "MORPION",
                fontSize = 48.sp,
                color = Color.White
            )

            Text(
                text = "Tic-Tac-Toe",
                fontSize = 24.sp,
                color = Color.White.copy(alpha = 0.7f)
            )

            Spacer(Modifier.height(32.dp))

            // Barre de chargement OU bouton
            if (showButton) {
                Button(
                    onClick = onStartClick,
                    modifier = Modifier.width(250.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFFE91E63)
                    )
                ) {
                    Text("COMMENCER", fontSize = 18.sp)
                }
            } else {
                LoadingBar(
                    progress = progress,
                    modifier = Modifier.width(300.dp)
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