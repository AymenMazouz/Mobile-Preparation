package com.example.tictactoe.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.tictactoe.model.GameConfig

/**
 * Écran de configuration
 *
 * 🎓 TextField + Slider pour saisie utilisateur
 */
@Composable
fun GameSetup(
    modifier: Modifier = Modifier,
    onStartGame: (GameConfig) -> Unit = {}
) {
    var player1Name by remember { mutableStateOf("") }
    var player2Name by remember { mutableStateOf("") }
    var gridSize by remember { mutableFloatStateOf(3f) }

    val canStart = player1Name.isNotBlank() && player2Name.isNotBlank()

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(20.dp)
    ) {
        Text(
            text = "Configuration",
            style = MaterialTheme.typography.headlineLarge
        )

        Spacer(Modifier.height(8.dp))

        // Joueur 1
        OutlinedCard(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.outlinedCardColors(
                containerColor = Color(0xFFFFEBEE)  // Rouge clair
            )
        ) {
            Column(Modifier.padding(16.dp)) {
                Text(
                    text = "❌ Joueur 1",
                    style = MaterialTheme.typography.titleLarge,
                    color = Color(0xFFE91E63)
                )
                Spacer(Modifier.height(8.dp))
                OutlinedTextField(
                    value = player1Name,
                    onValueChange = { player1Name = it },
                    label = { Text("Nom") },
                    placeholder = { Text("Ex: Alice") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )
            }
        }

        // Joueur 2
        OutlinedCard(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.outlinedCardColors(
                containerColor = Color(0xFFE3F2FD)  // Bleu clair
            )
        ) {
            Column(Modifier.padding(16.dp)) {
                Text(
                    text = "⭕ Joueur 2",
                    style = MaterialTheme.typography.titleLarge,
                    color = Color(0xFF2196F3)
                )
                Spacer(Modifier.height(8.dp))
                OutlinedTextField(
                    value = player2Name,
                    onValueChange = { player2Name = it },
                    label = { Text("Nom") },
                    placeholder = { Text("Ex: Bob") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )
            }
        }

        // Difficulté
        Card(modifier = Modifier.fillMaxWidth()) {
            Column(
                Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Text(
                    text = "🎚️ Taille de la grille",
                    style = MaterialTheme.typography.titleMedium
                )

                Text(
                    text = when (gridSize.toInt()) {
                        3 -> "3×3 - Classique"
                        4 -> "4×4 - Intermédiaire"
                        5 -> "5×5 - Expert"
                        else -> ""
                    },
                    style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.primary
                )

                Slider(
                    value = gridSize,
                    onValueChange = { gridSize = it },
                    valueRange = 3f..5f,
                    steps = 1,  // 3, 4, 5
                    modifier = Modifier.fillMaxWidth()
                )

                Row(
                    Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text("3×3", style = MaterialTheme.typography.labelSmall)
                    Text("4×4", style = MaterialTheme.typography.labelSmall)
                    Text("5×5", style = MaterialTheme.typography.labelSmall)
                }
            }
        }

        Spacer(Modifier.weight(1f))

        Button(
            onClick = {
                val config = GameConfig(
                    player1Name = player1Name,
                    player2Name = player2Name,
                    gridSize = gridSize.toInt()
                )
                onStartGame(config)
            },
            enabled = canStart,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("DÉMARRER LA PARTIE")
        }
    }
}

@Preview(showBackground = true)
@Composable
fun GameSetupPreview() {
    GameSetup()
}