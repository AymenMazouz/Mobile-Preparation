package com.example.examprep.ui.screens

import android.widget.Toast
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.examprep.model.Puzzle

/**
 * Représente les différents états du jeu
 *
 * 🎓 Sealed class : liste fermée de possibilités
 * Avantage : le compilateur vérifie qu'on traite tous les cas dans un when
 */
sealed class GameState {
    object Splash : GameState()
    data class Fetching(val email: String = "") : GameState()
    data class Playing(val puzzle: Puzzle, val attempts: Int = 0) : GameState()
    data class Success(val puzzle: Puzzle) : GameState()
    data class Failure(val puzzle: Puzzle) : GameState()
}

/**
 * Composant principal du jeu
 *
 * Gère la navigation entre les différents écrans :
 * Splash → Fetching → Playing → Success/Failure → Fetching
 */
@Composable
fun MainGame() {
    // État actuel du jeu
    var gameState by remember { mutableStateOf<GameState>(GameState.Splash) }

    // Context Android pour afficher des Toasts
    val context = LocalContext.current

    // Navigation selon l'état
    when (val state = gameState) {
        // ÉTAPE 1 : Écran de démarrage
        is GameState.Splash -> {
            SplashScreen(
                modifier = Modifier.fillMaxSize(),
                onClick = {
                    // Passe à l'écran de récupération
                    gameState = GameState.Fetching()
                }
            )
        }

        // ÉTAPE 2 : Récupération d'un puzzle
        is GameState.Fetching -> {
            PuzzleFetcher(
                initialEmail = state.email,
                modifier = Modifier.fillMaxSize(),
                onNewPuzzle = { puzzle ->
                    // Puzzle récupéré → passe au jeu
                    gameState = GameState.Playing(puzzle)
                }
            )
        }

        // ÉTAPE 3 : Jeu en cours
        is GameState.Playing -> {
            ConnectedJigsaw(
                puzzleId = state.puzzle.id,
                difficulty = state.puzzle.difficulty,
                modifier = Modifier.fillMaxSize(),
                onResult = { isCorrect ->
                    if (isCorrect) {
                        // Réussite !
                        gameState = GameState.Success(state.puzzle)
                    } else {
                        // Échec : incrémente les tentatives
                        val newAttempts = state.attempts + 1

                        if (newAttempts >= 3) {
                            // 3 tentatives épuisées → échec définitif
                            gameState = GameState.Failure(state.puzzle)
                        } else {
                            // Affiche un toast et permet de réessayer
                            Toast.makeText(
                                context,
                                "Incorrect ! Tentative $newAttempts/3",
                                Toast.LENGTH_SHORT
                            ).show()

                            // Reste dans l'état Playing avec compteur mis à jour
                            gameState = GameState.Playing(
                                state.puzzle,
                                newAttempts
                            )
                        }
                    }
                }
            )
        }

        // ÉTAPE 4a : Écran de réussite
        is GameState.Success -> {
            ResultScreen(
                title = "🎉 Félicitations !",
                message = "Vous avez résolu le puzzle :\n${state.puzzle.name}",
                onRestart = {
                    // Retourne à la récupération avec l'email pré-rempli
                    gameState = GameState.Fetching(state.puzzle.email)
                }
            )
        }

        // ÉTAPE 4b : Écran d'échec
        is GameState.Failure -> {
            ResultScreen(
                title = "😞 Échec",
                message = "Vous avez épuisé vos 3 tentatives.\nPuzzle : ${state.puzzle.name}",
                onRestart = {
                    // Retourne à la récupération avec l'email pré-rempli
                    gameState = GameState.Fetching(state.puzzle.email)
                }
            )
        }
    }
}

/**
 * Écran de résultat (réussite ou échec)
 * Composant réutilisable pour afficher un message et un bouton
 */
@Composable
fun ResultScreen(
    title: String,
    message: String,
    onRestart: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(32.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Text(
            text = title,
            style = MaterialTheme.typography.displayMedium
        )

        Text(
            text = message,
            style = MaterialTheme.typography.bodyLarge
        )

        Button(
            onClick = onRestart,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Nouveau puzzle")
        }
    }
}

@Preview(showBackground = true)
@Composable
fun MainGamePreview() {
    MainGame()
}