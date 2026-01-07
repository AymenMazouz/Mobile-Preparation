package com.example.examprep.ui.screens

import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.net.URL

/**
 * Wrapper du JigsawManager avec validation serveur
 *
 * Affiche le puzzle et envoie la permutation au serveur lors de la validation
 * pour vérifier si la solution est correcte
 *
 * @param puzzleId Identifiant du puzzle
 * @param difficulty Taille du puzzle
 * @param modifier Modificateurs pour personnaliser l'apparence
 * @param onResult Callback appelé avec true si correct, false sinon
 */
@Composable
fun ConnectedJigsaw(
    puzzleId: String,
    difficulty: Int,
    modifier: Modifier = Modifier,
    onResult: (Boolean) -> Unit = {}
) {
    val scope = rememberCoroutineScope()

    JigsawManager(
        puzzleId = puzzleId,
        difficulty = difficulty,
        modifier = modifier,
        onSubmit = { permutation ->
            // Lance la validation en arrière-plan
            scope.launch {
                try {
                    // Construit l'URL avec la permutation
                    // Exemple : "0,3,2,1,4,5,6,7,8"
                    val permutationString = permutation.joinToString(",")
                    val url = "https://jigsaw.plade.org/puzzle/$puzzleId/submit" +
                            "?permutation=$permutationString"

                    // Appel serveur (en arrière-plan)
                    val response = withContext(Dispatchers.IO) {
                        URL(url).readText().trim()
                    }

                    // Analyse la réponse
                    val isCorrect = response == "OK"
                    onResult(isCorrect)

                } catch (e: Exception) {
                    // En cas d'erreur réseau, considère comme incorrect
                    onResult(false)
                }
            }
        }
    )
}

@Preview(showBackground = true)
@Composable
fun ConnectedJigsawPreview() {
    ConnectedJigsaw(
        puzzleId = "example",
        difficulty = 3
    )
}