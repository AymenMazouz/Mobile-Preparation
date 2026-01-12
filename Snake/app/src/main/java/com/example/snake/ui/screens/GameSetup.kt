package com.example.snake.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.snake.model.GameConfig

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
    var playerName by remember { mutableStateOf("") }
    var gridSize by remember { mutableFloatStateOf(10f) }

    val canStart = playerName.isNotBlank()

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

        // Nom du joueur
        OutlinedCard(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.outlinedCardColors(
                containerColor = Color(0xFFE8F5E9)  // Vert très clair
            )
        ) {
            Column(Modifier.padding(16.dp)) {
                Text(
                    text = "🐍 Joueur",
                    style = MaterialTheme.typography.titleLarge,
                    color = Color(0xFF2E7D32)
                )
                Spacer(Modifier.height(8.dp))
                OutlinedTextField(
                    value = playerName,
                    onValueChange = { playerName = it },
                    label = { Text("Nom") },
                    placeholder = { Text("Ex: Alex") },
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
                    text = "🎚️ Difficulté",
                    style = MaterialTheme.typography.titleMedium
                )

                Text(
                    text = when (gridSize.toInt()) {
                        10 -> "10×10 - Facile (Lent)"
                        15 -> "15×15 - Moyen (Normal)"
                        20 -> "20×20 - Difficile (Rapide)"
                        else -> ""
                    },
                    style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.primary
                )

                Slider(
                    value = gridSize,
                    onValueChange = { gridSize = it },
                    valueRange = 10f..20f,
                    steps = 1,  // 10, 15, 20
                    modifier = Modifier.fillMaxWidth()
                )

                Row(
                    Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text("10×10", style = MaterialTheme.typography.labelSmall)
                    Text("15×15", style = MaterialTheme.typography.labelSmall)
                    Text("20×20", style = MaterialTheme.typography.labelSmall)
                }
            }
        }

        // Info du jeu
        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(
                containerColor = Color(0xFFFFF9C4)  // Jaune clair
            )
        ) {
            Column(
                Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                Text(
                    text = "ℹ️ Comment jouer",
                    style = MaterialTheme.typography.titleSmall
                )
                Text(
                    text = "• Dirigez le serpent avec les boutons",
                    style = MaterialTheme.typography.bodySmall
                )
                Text(
                    text = "• Mangez la nourriture rouge",
                    style = MaterialTheme.typography.bodySmall
                )
                Text(
                    text = "• Évitez les murs et votre corps",
                    style = MaterialTheme.typography.bodySmall
                )
            }
        }

        Spacer(Modifier.weight(1f))

        Button(
            onClick = {
                val config = GameConfig(
                    playerName = playerName,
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