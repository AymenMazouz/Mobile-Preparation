package com.example.checkers.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.checkers.model.GameConfig
import com.example.checkers.model.Player

/**
 * Écran de configuration des joueurs avec choix de difficulté
 *
 * 🎓 NOUVELLE FONCTIONNALITÉ : Slider pour choisir la taille du plateau
 */
@Composable
fun PlayerSetup(
    modifier: Modifier = Modifier,
    onStartGame: (GameConfig) -> Unit = { }
) {
    var player1Name by remember { mutableStateOf("") }
    var player2Name by remember { mutableStateOf("") }

    // NOUVEAU : État pour la taille du plateau
    var boardSize by remember { mutableFloatStateOf(8f) }

    val canStart = player1Name.isNotBlank() && player2Name.isNotBlank()

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "Configuration de la partie",
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(modifier = Modifier.height(8.dp))

        // ===== NOUVEAU : SLIDER DE DIFFICULTÉ =====
        OutlinedCard(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.outlinedCardColors(
                containerColor = MaterialTheme.colorScheme.secondaryContainer
            )
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text(
                    text = "🎚️ Difficulté",
                    style = MaterialTheme.typography.titleLarge
                )

                Spacer(modifier = Modifier.height(8.dp))

                // Affichage de la difficulté
                Text(
                    text = "Taille du plateau : ${boardSize.toInt()}×${boardSize.toInt()}",
                    style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.primary
                )

                Text(
                    text = when (boardSize.toInt()) {
                        6 -> "Facile - Parties rapides"
                        8 -> "Normal - Classique"
                        10 -> "Difficile - Stratégie avancée"
                        else -> ""
                    },
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )

                Spacer(modifier = Modifier.height(12.dp))

                // Slider avec 3 valeurs : 6, 8, 10
                Slider(
                    value = boardSize,
                    onValueChange = { boardSize = it },
                    valueRange = 6f..10f,
                    steps = 1,  // 6, 8, 10 (3 valeurs - 2 extrêmes = 1 step)
                    modifier = Modifier.fillMaxWidth()
                )

                // Indicateurs de difficulté
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text("6×6", style = MaterialTheme.typography.labelSmall)
                    Text("8×8", style = MaterialTheme.typography.labelSmall)
                    Text("10×10", style = MaterialTheme.typography.labelSmall)
                }
            }
        }
        // =========================================

        // Joueur 1 (Rouge)
        OutlinedCard(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.outlinedCardColors(
                containerColor = Color.Red.copy(alpha = 0.1f)
            )
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text(
                    text = "🔴 Joueur 1 (Rouge)",
                    style = MaterialTheme.typography.titleLarge
                )
                Spacer(modifier = Modifier.height(8.dp))
                TextField(
                    value = player1Name,
                    onValueChange = { player1Name = it },
                    label = { Text("Nom") },
                    placeholder = { Text("Ex: Alice") },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true
                )
            }
        }

        // Joueur 2 (Noir)
        OutlinedCard(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.outlinedCardColors(
                containerColor = Color.Black.copy(alpha = 0.1f)
            )
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text(
                    text = "⚫ Joueur 2 (Noir)",
                    style = MaterialTheme.typography.titleLarge
                )
                Spacer(modifier = Modifier.height(8.dp))
                TextField(
                    value = player2Name,
                    onValueChange = { player2Name = it },
                    label = { Text("Nom") },
                    placeholder = { Text("Ex: Bob") },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true
                )
            }
        }

        Spacer(modifier = Modifier.weight(1f))

        Button(
            onClick = {
                val p1 = Player(player1Name, Color.Red, isKingSide = false)
                val p2 = Player(player2Name, Color.Black, isKingSide = true)
                val config = GameConfig(p1, p2, boardSize.toInt())
                onStartGame(config)
            },
            enabled = canStart,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Commencer la partie")
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PlayerSetupPreview() {
    PlayerSetup()
}