package com.example.memory.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.memory.model.GameConfig

/**
 * Écran de configuration du jeu
 *
 * 🎓 Utilise TextField + Slider pour saisie utilisateur
 */
@Composable
fun GameSetup(
    modifier: Modifier = Modifier,
    onStartGame: (GameConfig) -> Unit = {}
) {
    var playerName by remember { mutableStateOf("") }
    var difficulty by remember { mutableFloatStateOf(2f) }

    val canStart = playerName.isNotBlank()

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(24.dp)
    ) {
        Text(
            text = "Configuration",
            style = MaterialTheme.typography.headlineLarge
        )

        Spacer(Modifier.height(16.dp))

        // Nom du joueur
        OutlinedTextField(
            value = playerName,
            onValueChange = { playerName = it },
            label = { Text("Votre nom") },
            placeholder = { Text("Ex: Alice") },
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )

        // Difficulté
        Card(
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Text(
                    text = "Difficulté",
                    style = MaterialTheme.typography.titleMedium
                )

                Text(
                    text = when (difficulty.toInt()) {
                        2 -> "Facile - 12 cartes (4×3)"
                        3 -> "Moyen - 16 cartes (4×4)"
                        4 -> "Difficile - 24 cartes (6×4)"
                        else -> ""
                    },
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.primary
                )

                Slider(
                    value = difficulty,
                    onValueChange = { difficulty = it },
                    valueRange = 2f..4f,
                    steps = 1,  // 2, 3, 4
                    modifier = Modifier.fillMaxWidth()
                )

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text("Facile", style = MaterialTheme.typography.labelSmall)
                    Text("Moyen", style = MaterialTheme.typography.labelSmall)
                    Text("Difficile", style = MaterialTheme.typography.labelSmall)
                }
            }
        }

        Spacer(Modifier.weight(1f))

        Button(
            onClick = {
                val config = GameConfig(
                    playerName = playerName,
                    difficulty = difficulty.toInt()
                )
                onStartGame(config)
            },
            enabled = canStart,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Commencer")
        }
    }
}

@Preview(showBackground = true)
@Composable
fun GameSetupPreview() {
    GameSetup()
}