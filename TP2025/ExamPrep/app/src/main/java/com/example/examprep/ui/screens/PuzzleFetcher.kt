package com.example.examprep.ui.screens


import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.examprep.model.Puzzle
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.net.URL

/**
 * Écran de récupération d'un puzzle depuis le serveur
 *
 * Permet de saisir un email universitaire, choisir une difficulté (2-7),
 * et récupérer un puzzle personnalisé
 *
 * @param initialEmail Email pré-rempli (optionnel)
 * @param modifier Modificateurs pour personnaliser l'apparence
 * @param onNewPuzzle Callback appelé avec le puzzle récupéré
 */
@Composable
fun PuzzleFetcher(
    initialEmail: String = "",
    modifier: Modifier = Modifier,
    onNewPuzzle: (Puzzle) -> Unit = {}
) {
    // État : email saisi par l'utilisateur
    var email by remember { mutableStateOf(initialEmail) }

    // État : difficulté choisie (2f à 7f)
    var difficulty by remember { mutableFloatStateOf(2f) }

    // État : message de statut affiché à l'utilisateur
    var statusText by remember { mutableStateOf("") }

    // Validation de l'email
    val isEmailValid = email.endsWith("@univ-eiffel.fr") ||
            email.endsWith("@edu.univ-eiffel.fr")

    // Scope pour lancer des coroutines
    val scope = rememberCoroutineScope()

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(top = 100.dp, start = 16.dp, end = 16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(
            text = "Récupération d'un puzzle",
            style = MaterialTheme.typography.headlineMedium
        )

        // Champ de saisie email
        TextField(
            value = email,
            onValueChange = { email = it },
            label = { Text("Email universitaire") },
            placeholder = { Text("prenom.nom@univ-eiffel.fr") },
            isError = email.isNotEmpty() && !isEmailValid,
            supportingText = {
                if (email.isNotEmpty() && !isEmailValid) {
                    Text("Email doit finir par @univ-eiffel.fr ou @edu.univ-eiffel.fr")
                }
            },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true
        )

        // Slider pour la difficulté
        Text("Difficulté : ${difficulty.toInt()}")
        Slider(
            value = difficulty,
            onValueChange = { difficulty = it },
            valueRange = 2f..7f,
            steps = 4,  // 2, 3, 4, 5, 6, 7 (6 valeurs - 2 extrêmes = 4 steps)
            modifier = Modifier.fillMaxWidth()
        )

        // Bouton de récupération
        Button(
            onClick = {
                scope.launch {
                    statusText = "fetching puzzle..."

                    try {
                        // Requête réseau (en arrière-plan pour ne pas bloquer l'UI)
                        val response = withContext(Dispatchers.IO) {
                            val url = "https://jigsaw.plade.org/puzzle/new?" +
                                    "email=$email&difficulty=${difficulty.toInt()}"
                            URL(url).readText()
                        }

                        // Parse la réponse (format : ligne 1 = ID, ligne 2 = nom)
                        val lines = response.trim().split("\n")

                        if (lines.size >= 2) {
                            val puzzleId = lines[0]
                            val puzzleName = lines[1]

                            val puzzle = Puzzle(
                                id = puzzleId,
                                name = puzzleName,
                                email = email,
                                difficulty = difficulty.toInt()
                            )

                            statusText = "puzzle fetched! ($puzzleName)"
                            onNewPuzzle(puzzle)
                        } else {
                            statusText = "Erreur : réponse invalide du serveur"
                        }

                    } catch (e: Exception) {
                        statusText = "Erreur : ${e.message}"
                    }
                }
            },
            enabled = isEmailValid,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Récupérer un puzzle")
        }

        // Affichage du statut
        if (statusText.isNotEmpty()) {
            Text(
                text = statusText,
                style = MaterialTheme.typography.bodyMedium,
                color = if (statusText.startsWith("Erreur")) {
                    MaterialTheme.colorScheme.error
                } else {
                    MaterialTheme.colorScheme.onSurface
                }
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PuzzleFetcherPreview() {
    PuzzleFetcher(
        initialEmail = "mazouzab@edu.univ-eiffel.fr"
    )
}