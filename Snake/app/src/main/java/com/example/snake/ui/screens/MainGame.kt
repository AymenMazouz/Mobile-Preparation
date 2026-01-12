package com.example.snake.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.snake.model.GameConfig

/**
 * États de l'application
 */
sealed class AppState {
    object Splash : AppState()
    object Setup : AppState()
    data class Playing(val config: GameConfig) : AppState()
    data class GameOver(val config: GameConfig, val score: Int) : AppState()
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
                onGameOver = { score ->
                    appState = AppState.GameOver(state.config, score)
                }
            )
        }

        is AppState.GameOver -> {
            ResultScreen(
                config = state.config,
                score = state.score,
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
    score: Int,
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
            text = "💀",
            style = MaterialTheme.typography.displayLarge
        )

        Spacer(Modifier.height(24.dp))

        Text(
            text = "Game Over !",
            style = MaterialTheme.typography.headlineLarge
        )

        Spacer(Modifier.height(16.dp))

        Text(
            text = "Score final",
            style = MaterialTheme.typography.titleMedium
        )

        Text(
            text = score.toString(),
            style = MaterialTheme.typography.displayMedium,
            color = MaterialTheme.colorScheme.primary
        )

        Spacer(Modifier.height(8.dp))

        Text(
            text = "${config.playerName} • ${config.difficultyName}",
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