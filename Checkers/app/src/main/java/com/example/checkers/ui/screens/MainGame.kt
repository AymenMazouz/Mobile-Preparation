package com.example.checkers.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.checkers.model.GameConfig
import com.example.checkers.model.Player

/**
 * États du jeu
 * 🎓 MISE À JOUR : Utilise GameConfig
 */
sealed class GameState {
    object Welcome : GameState()
    object Setup : GameState()
    data class Playing(val config: GameConfig) : GameState()  // CHANGÉ
    data class GameOver(val winner: Player, val config: GameConfig) : GameState()  // CHANGÉ
}

/**
 * Composant principal orchestrant toute l'application
 */
@Composable
fun MainGame() {
    var gameState by remember { mutableStateOf<GameState>(GameState.Welcome) }

    when (val state = gameState) {
        is GameState.Welcome -> {
            WelcomeScreen(
                onClick = { gameState = GameState.Setup }
            )
        }

        is GameState.Setup -> {
            PlayerSetup(
                onStartGame = { config ->
                    gameState = GameState.Playing(config)
                }
            )
        }

        is GameState.Playing -> {
            GameManager(
                config = state.config,
                onGameEnd = { winner ->
                    gameState = GameState.GameOver(winner, state.config)
                }
            )
        }

        is GameState.GameOver -> {
            VictoryScreen(
                winner = state.winner,
                boardSize = state.config.boardSize,  // NOUVEAU
                onNewGame = {
                    gameState = GameState.Setup
                }
            )
        }
    }
}

/**
 * Écran de victoire
 * 🎓 MISE À JOUR : Affiche la taille du plateau
 */
@Composable
fun VictoryScreen(
    winner: Player,
    boardSize: Int,
    onNewGame: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(32.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(modifier = Modifier.weight(1f))

        Text(
            text = "🏆",
            style = MaterialTheme.typography.displayLarge
        )

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = "Victoire !",
            style = MaterialTheme.typography.displayMedium
        )

        Text(
            text = "${winner.name} a gagné !",
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = "Plateau ${boardSize}×${boardSize}",
            style = MaterialTheme.typography.bodyLarge,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )

        Spacer(modifier = Modifier.weight(1f))

        Button(
            onClick = onNewGame,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Nouvelle partie")
        }
    }
}

@Preview(showBackground = true)
@Composable
fun MainGamePreview() {
    MainGame()
}