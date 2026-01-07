package com.example.examprep.ui.screens
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

/**
 * Gestionnaire du puzzle avec logique d'échange
 *
 * Gère l'état du puzzle (permutation) et la logique d'échange :
 * 1. Premier clic : sélectionne une pièce (bordure rouge)
 * 2. Deuxième clic : sélectionne une autre pièce (bordure bleue)
 * 3. Après 500ms : échange les deux pièces et enlève les bordures
 *
 * @param puzzleId Identifiant du puzzle
 * @param difficulty Taille du puzzle (2-7)
 * @param modifier Modificateurs pour personnaliser l'apparence
 * @param onSubmit Callback appelé avec la permutation finale lors de la validation
 */
@Composable
fun JigsawManager(
    puzzleId: String,
    difficulty: Int,
    modifier: Modifier = Modifier,
    onSubmit: (IntArray) -> Unit = {}
) {
    // État : permutation actuelle (commence en ordre : [0,1,2,3,...])
    var permutation by remember {
        mutableStateOf(IntArray(difficulty * difficulty) { it })
    }

    // État : position de la première pièce sélectionnée
    var firstSelected by remember { mutableStateOf<Int?>(null) }

    // État : position de la deuxième pièce sélectionnée
    var secondSelected by remember { mutableStateOf<Int?>(null) }

    // Scope pour lancer des coroutines
    val scope = rememberCoroutineScope()

    Column(modifier = modifier.fillMaxSize()) {
        // Grille de puzzle (prend tout l'espace sauf le bouton)
        Box(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
        ) {
            Jigsaw(
                puzzleId = puzzleId,
                permutation = permutation,
                difficulty = difficulty,
                firstSelectedPos = firstSelected,
                secondSelectedPos = secondSelected,
                onClick = { position ->
// Logique de sélection et d'échange
       when {
      // Cas 1 : Aucune pièce sélectionnée → sélectionne la première
                firstSelected == null -> {
                firstSelected = position
                    }
           // Cas 2 : Première pièce déjà sélectionnée, on clique ailleurs
           secondSelected == null && position != firstSelected -> {
               secondSelected = position

               // Lance l'échange après 500ms
               scope.launch {
                   delay(500)

                   // Échange les pièces dans la permutation
                   // IMPORTANT : clone() pour créer un nouveau tableau
                   // (sinon Compose ne détecte pas le changement)
                   val newPermutation = permutation.clone()
                   val temp = newPermutation[firstSelected!!]
                   newPermutation[firstSelected!!] = newPermutation[position]
                   newPermutation[position] = temp
                   permutation = newPermutation

                   // Réinitialise les sélections
                   firstSelected = null
                   secondSelected = null
               }
           }

           // Cas 3 : On reclique sur la première pièce → désélection
           position == firstSelected -> {
               firstSelected = null
           }
       }
                }
            )
        }

        // Bouton de validation
        Button(
            onClick = { onSubmit(permutation) },
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
        ) {
            Text("Valider le puzzle")
        }
    }
}
@Preview(showBackground = true, widthDp = 400, heightDp = 600)
@Composable
fun JigsawManagerPreview() {
    JigsawManager(
        puzzleId = "example",
        difficulty = 3
    )
}