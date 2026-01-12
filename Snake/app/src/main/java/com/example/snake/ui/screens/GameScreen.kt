package com.example.snake.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.snake.model.Direction
import com.example.snake.model.GameConfig
import com.example.snake.model.Position
import kotlinx.coroutines.delay
import kotlin.random.Random

/**
 * Écran de jeu avec logique complète
 *
 * 🎓 Gestion d'état + timer + détection collisions
 */
@Composable
fun GameScreen(
    config: GameConfig,
    modifier: Modifier = Modifier,
    onGameOver: (Int) -> Unit = {}
) {
    // État : serpent (liste de positions)
    var snake by remember {
        mutableStateOf(
            listOf(
                Position(config.gridSize / 2, config.gridSize / 2)
            )
        )
    }

    // État : direction actuelle
    var direction by remember { mutableStateOf(Direction.RIGHT) }

    // État : prochaine direction (pour éviter retour arrière immédiat)
    var nextDirection by remember { mutableStateOf(Direction.RIGHT) }

    // État : nourriture
    var food by remember { mutableStateOf(generateFood(config.gridSize, snake)) }

    // État : score
    var score by remember { mutableIntStateOf(0) }

    // État : jeu en pause
    var isPaused by remember { mutableStateOf(false) }

    // État : jeu terminé
    var gameOver by remember { mutableStateOf(false) }

    // Boucle de jeu
    LaunchedEffect(isPaused, gameOver) {
        while (!isPaused && !gameOver) {
            delay(config.speed)

            // Met à jour la direction
            direction = nextDirection

            // Calcule nouvelle tête
            val newHead = snake.first().move(direction)

            // Vérifie collision avec murs
            if (newHead.x < 0 || newHead.x >= config.gridSize ||
                newHead.y < 0 || newHead.y >= config.gridSize) {
                gameOver = true
                onGameOver(score)
                return@LaunchedEffect
            }

            // Vérifie collision avec corps
            if (newHead in snake) {
                gameOver = true
                onGameOver(score)
                return@LaunchedEffect
            }

            // Déplace le serpent
            val newSnake = if (newHead == food) {
                // Mange la nourriture : grandit
                score += food.points
                food = generateFood(config.gridSize, listOf(newHead) + snake)
                listOf(newHead) + snake
            } else {
                // Se déplace : retire la queue
                listOf(newHead) + snake.dropLast(1)
            }

            snake = newSnake
        }
    }

    Column(modifier = modifier.fillMaxSize()) {
        // Barre d'info
        Surface(
            modifier = Modifier.fillMaxWidth(),
            color = Color(0xFFE8F5E9)
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text(
                        text = config.playerName,
                        style = MaterialTheme.typography.titleMedium
                    )
                    Text(
                        text = config.difficultyName,
                        style = MaterialTheme.typography.bodySmall
                    )
                }

                Column(horizontalAlignment = Alignment.End) {
                    Text(
                        text = "Score",
                        style = MaterialTheme.typography.labelSmall
                    )
                    Text(
                        text = score.toString(),
                        style = MaterialTheme.typography.headlineMedium,
                        color = Color(0xFF2E7D32)
                    )
                }
            }
        }

        // Grille de jeu
        Box(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
                .padding(8.dp),
            contentAlignment = Alignment.Center
        ) {
            GameBoard(
                gridSize = config.gridSize,
                snake = snake,
                food = food.position
            )
        }

        // Contrôles
        Surface(
            modifier = Modifier.fillMaxWidth(),
            color = Color(0xFFF5F5F5)
        ) {
            Column(
                modifier = Modifier.padding(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                // Bouton Haut
                Button(
                    onClick = {
                        if (direction != Direction.DOWN) {
                            nextDirection = Direction.UP
                        }
                    },
                    enabled = !gameOver,
                    modifier = Modifier.size(60.dp)
                ) {
                    Text("↑", style = MaterialTheme.typography.headlineSmall)
                }

                Row(
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    // Bouton Gauche
                    Button(
                        onClick = {
                            if (direction != Direction.RIGHT) {
                                nextDirection = Direction.LEFT
                            }
                        },
                        enabled = !gameOver,
                        modifier = Modifier.size(60.dp)
                    ) {
                        Text("←", style = MaterialTheme.typography.headlineSmall)
                    }

                    // Bouton Pause
                    Button(
                        onClick = { isPaused = !isPaused },
                        enabled = !gameOver,
                        modifier = Modifier.size(60.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = if (isPaused) Color(0xFFFF9800) else MaterialTheme.colorScheme.secondary
                        )
                    ) {
                        Text(
                            if (isPaused) "▶" else "⏸",
                            style = MaterialTheme.typography.headlineSmall
                        )
                    }

                    // Bouton Droite
                    Button(
                        onClick = {
                            if (direction != Direction.LEFT) {
                                nextDirection = Direction.RIGHT
                            }
                        },
                        enabled = !gameOver,
                        modifier = Modifier.size(60.dp)
                    ) {
                        Text("→", style = MaterialTheme.typography.headlineSmall)
                    }
                }

                // Bouton Bas
                Button(
                    onClick = {
                        if (direction != Direction.UP) {
                            nextDirection = Direction.DOWN
                        }
                    },
                    enabled = !gameOver,
                    modifier = Modifier.size(60.dp)
                ) {
                    Text("↓", style = MaterialTheme.typography.headlineSmall)
                }
            }
        }
    }
}

/**
 * Génère une position aléatoire pour la nourriture
 */
fun generateFood(gridSize: Int, snake: List<Position>): com.example.snake.model.Food {
    var position: Position
    do {
        position = Position(
            Random.nextInt(gridSize),
            Random.nextInt(gridSize)
        )
    } while (position in snake)

    return com.example.snake.model.Food(position, points = 10)
}

@Preview(showBackground = true)
@Composable
fun GameScreenPreview() {
    GameScreen(
        config = GameConfig("Alex", 10)
    )
}