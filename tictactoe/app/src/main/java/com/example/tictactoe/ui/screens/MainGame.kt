package com.example.tictactoe.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.tictactoe.model.GameConfig
import com.example.tictactoe.model.Player

/**
 * États de l'application
 */
sealed class AppState {
    object Splash : AppState()
    object Setup : AppState()
    data class Playing(val config: GameConfig) : AppState()
    data class GameOver(
        val config: GameConfig,
        val winner: Player?,
        val isDraw: Boolean
    ) : AppState()
}

/**
 * Composant racine
 *
 * 🎓 Machine à états + navigation entre écrans
 */
@Composable
fun MainGame() {
    var appState by remember { mutableStateOf<AppState>(AppState.Splash) }

    when (val state = appState) {
        is AppState.Splash -> {
            SplashScreen(
                onStartClick = {
                    appState = AppState.Setup
                }
            )
        }

        is AppState.Setup -> {
            GameSetup(
                onStartGame = { config ->
                    appState = AppState.Playing(config)
                }
            )
        }

        is AppState.Playing -> {
            GameScreen(
                config = state.config,
                onGameEnd = { winner, isDraw ->
                    appState = AppState.GameOver(state.config, winner, isDraw)
                }
            )
        }

        is AppState.GameOver -> {
            ResultScreen(
                config = state.config,
                winner = state.winner,
                isDraw = state.isDraw,
                onPlayAgain = {
                    appState = AppState.Setup
                }
            )
        }
    }
}

/**
 * Écran de résultat
 */
@Composable
fun ResultScreen(
    config: GameConfig,
    winner: Player?,
    isDraw: Boolean,
    onPlayAgain: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(32.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = if (isDraw) "🤝" else "🏆",
            style = MaterialTheme.typography.displayLarge
        )

        Spacer(Modifier.height(24.dp))

        if (isDraw) {
            Text(
                text = "Match nul !",
                style = MaterialTheme.typography.headlineLarge
            )
            Text(
                text = "Égalité parfaite",
                style = MaterialTheme.typography.titleMedium
            )
        } else {
            Text(
                text = "Victoire !",
                style = MaterialTheme.typography.headlineLarge
            )
            Text(
                text = "${winner?.name} ${winner?.symbol} gagne !",
                style = MaterialTheme.typography.titleLarge
            )
        }

        Spacer(Modifier.height(16.dp))

        Text(
            text = config.difficultyName,
            style = MaterialTheme.typography.bodyMedium
        )

        Spacer(Modifier.height(48.dp))

        Button(
            onClick = onPlayAgain,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("REJOUER")
        }
    }
}

@Preview(showBackground = true)
@Composable
fun MainGamePreview() {
    MainGame()
}