package com.example.memory.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.memory.model.GameConfig

/**
 * États de l'application
 *
 * 🎓 Sealed class pour machine à états
 */
sealed class AppState {
    object Splash : AppState()
    object Setup : AppState()
    data class Playing(val config: GameConfig) : AppState()
    data class Victory(val config: GameConfig, val moves: Int) : AppState()
}

/**
 * Composant racine orchestrant toute l'application
 *
 * 🎓 Communication entre composants via callbacks
 */
@Composable
fun MainGame() {
    var appState by remember { mutableStateOf<AppState>(AppState.Splash) }

    when (val state = appState) {
        is AppState.Splash -> {
            SplashScreen(
                onStart = {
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
                onWin = { moves ->
                    appState = AppState.Victory(state.config, moves)
                }
            )
        }

        is AppState.Victory -> {
            VictoryScreen(
                playerName = state.config.playerName,
                moves = state.moves,
                onPlayAgain = {
                    appState = AppState.Setup
                }
            )
        }
    }
}

/**
 * Écran de victoire
 */
@Composable
fun VictoryScreen(
    playerName: String,
    moves: Int,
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
            text = "🎉",
            style = MaterialTheme.typography.displayLarge
        )

        Spacer(Modifier.height(16.dp))

        Text(
            text = "Bravo $playerName !",
            style = MaterialTheme.typography.headlineLarge
        )

        Spacer(Modifier.height(8.dp))

        Text(
            text = "Terminé en $moves coups",
            style = MaterialTheme.typography.titleMedium
        )

        Spacer(Modifier.height(32.dp))

        Button(
            onClick = onPlayAgain,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Rejouer")
        }
    }
}

@Preview(showBackground = true)
@Composable
fun MainGamePreview() {
    MainGame()
}