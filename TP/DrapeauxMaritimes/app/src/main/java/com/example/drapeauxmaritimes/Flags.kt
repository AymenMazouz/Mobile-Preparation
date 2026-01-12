package com.example.drapeauxmaritimes

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.Fill

// ============= DRAPEAUX FACILES =============

// Drapeau Delta (D) - EXEMPLE FOURNI
object DeltaFlag : ICSFlag("delta") {
    override val message = "Ne me gênez pas, je manœuvre avec difficulté"

    @Composable
    override fun Flag(modifier: Modifier) {
        Column(modifier) {
            Box(Modifier.fillMaxWidth().weight(1f).background(Color.Yellow))
            Box(Modifier.fillMaxWidth().weight(2f).background(Color.Blue))
            Box(Modifier.fillMaxWidth().weight(1f).background(Color.Yellow))
        }
    }
}

// Drapeau Charlie (C) - CORRIGÉ (rotation 180°)
// Bandes verticales : bleu, blanc, rouge, blanc, bleu (de gauche à droite)
object CharlieFlag : ICSFlag("charlie") {
    override val message = "Oui (affirmatif)"

    @Composable
    override fun Flag(modifier: Modifier) {
        Row(modifier) {
            Box(Modifier.fillMaxHeight().weight(1f).background(Color.Blue))
            Box(Modifier.fillMaxHeight().weight(1f).background(Color.White))
            Box(Modifier.fillMaxHeight().weight(1f).background(Color.Red))
            Box(Modifier.fillMaxHeight().weight(1f).background(Color.White))
            Box(Modifier.fillMaxHeight().weight(1f).background(Color.Blue))
        }
    }
}

// Drapeau Echo (E) - Facile
object EchoFlag : ICSFlag("echo") {
    override val message = "Je viens sur tribord"

    @Composable
    override fun Flag(modifier: Modifier) {
        Column(modifier) {
            Box(Modifier.fillMaxWidth().weight(1f).background(Color.Blue))
            Box(Modifier.fillMaxWidth().weight(1f).background(Color.Red))
        }
    }
}

// Drapeau Hotel (H) - Facile
object HotelFlag : ICSFlag("hotel") {
    override val message = "J'ai un pilote à bord"

    @Composable
    override fun Flag(modifier: Modifier) {
        Row(modifier) {
            Box(Modifier.fillMaxHeight().weight(1f).background(Color.White))
            Box(Modifier.fillMaxHeight().weight(1f).background(Color.Red))
        }
    }
}

// Drapeau Juliet (J) - Facile
object JulietFlag : ICSFlag("juliet") {
    override val message = "Je suis en feu et j'ai à bord des marchandises dangereuses"

    @Composable
    override fun Flag(modifier: Modifier) {
        Column(modifier) {
            Box(Modifier.fillMaxWidth().weight(1f).background(Color.Blue))
            Box(Modifier.fillMaxWidth().weight(1f).background(Color.White))
            Box(Modifier.fillMaxWidth().weight(1f).background(Color.Blue))
        }
    }
}

// ============= DRAPEAUX DIFFICILES =============

// Drapeau Alfa (A) - CORRIGÉ
// Moitié gauche blanche, moitié droite bleue avec encoche triangulaire
object AlfaFlag : ICSFlag("alfa") {
    override val message = "J'ai un scaphandrier en plongée, tenez-vous à distance et avancez lentement"

    @Composable
    override fun Flag(modifier: Modifier) {
        Box(modifier) {
            Row {
                // Moitié gauche blanche
                Box(Modifier.fillMaxHeight().weight(1f).background(Color.White))
                // Moitié droite bleue
                Box(Modifier.fillMaxHeight().weight(1f).background(Color.Blue))
            }

            Canvas(Modifier.fillMaxSize()) {
                val left = size.width * 3 / 4
                val right = size.width
                val centerY = size.height / 2
                val top = 0f
                val bottom = size.height

                val path = Path().apply {
                    moveTo(right, top)
                    lineTo(left, centerY)
                    lineTo(right, bottom)
                    close()
                }

                drawPath(path, color = Color.White, style = Fill)
            }
        }
    }
}

// Drapeau Bravo (B) -
object BravoFlag : ICSFlag("bravo") {
    override val message = "Je charge, je décharge ou je transporte des marchandises dangereuses"

    @Composable
    override fun Flag(modifier: Modifier) {
        Box(modifier) {
            Row {
                // Moitié gauche blanche
                Box(Modifier.fillMaxHeight().weight(1f).background(Color.Red))
                // Moitié droite bleue
                Box(Modifier.fillMaxHeight().weight(1f).background(Color.Red))
            }

            Canvas(Modifier.fillMaxSize()) {
                val left = size.width * 3 / 4
                val right = size.width
                val centerY = size.height / 2
                val top = 0f
                val bottom = size.height

                val path = Path().apply {
                    moveTo(right, top)
                    lineTo(left, centerY)
                    lineTo(right, bottom)
                    close()
                }

                drawPath(path, color = Color.White, style = Fill)
            }
        }
    }
}

// Drapeau Mike (M) - Difficile avec croix en X
object MikeFlag : ICSFlag("mike") {
    override val message = "Mon navire est stoppé, il n'avance plus"

    @Composable
    override fun Flag(modifier: Modifier) {
        Box(modifier) {
            // Fond bleu
            Box(Modifier.fillMaxSize().background(Color.Blue))

            // Croix blanche en X (Saint-André)
            Canvas(Modifier.fillMaxSize()) {
                val strokeWidth = size.width * 0.15f

                // Diagonale de haut-gauche à bas-droite
                drawLine(
                    color = Color.White,
                    start = Offset(0f, 0f),
                    end = Offset(size.width, size.height),
                    strokeWidth = strokeWidth
                )

                // Diagonale de haut-droite à bas-gauche
                drawLine(
                    color = Color.White,
                    start = Offset(size.width, 0f),
                    end = Offset(0f, size.height),
                    strokeWidth = strokeWidth
                )
            }
        }
    }
}

// Drapeau Victor (V) - Difficile avec croix rouge en X
object VictorFlag : ICSFlag("victor") {
    override val message = "Je demande de l'assistance"

    @Composable
    override fun Flag(modifier: Modifier) {
        Box(modifier) {
            // Fond blanc
            Box(Modifier.fillMaxSize().background(Color.White))

            // Croix rouge en X
            Canvas(Modifier.fillMaxSize()) {
                val strokeWidth = size.width * 0.12f

                // Diagonale de haut-gauche à bas-droite
                drawLine(
                    color = Color.Red,
                    start = Offset(0f, 0f),
                    end = Offset(size.width, size.height),
                    strokeWidth = strokeWidth
                )

                // Diagonale de haut-droite à bas-gauche
                drawLine(
                    color = Color.Red,
                    start = Offset(size.width, 0f),
                    end = Offset(0f, size.height),
                    strokeWidth = strokeWidth
                )
            }
        }
    }
}

// Drapeau Oscar (O) - Manque de manœuvrabilité, je chavire
object OscarFlag : ICSFlag("oscar") {
    override val message = "Manque de manœuvrabilité, je chavire"

    @Composable
    override fun Flag(modifier: Modifier) {
        Canvas(modifier) {
            val A = Offset(0f, 0f)
            val B = Offset(size.width, 0f)
            val C = Offset(0f, size.height)
            val D = Offset(size.width, size.height)

            // Triangle rouge (ABD) - pointe en B
            val pathRed = Path().apply {
                moveTo(A.x, A.y)
                lineTo(B.x, B.y)
                lineTo(D.x, D.y)
                close()
            }
            drawPath(pathRed, color = Color.Red, style = Fill)

            // Triangle jaune (ACD) - pointe en C
            val pathYellow = Path().apply {
                moveTo(A.x, A.y)
                lineTo(C.x, C.y)
                lineTo(D.x, D.y)
                close()
            }
            drawPath(pathYellow, color = Color.Yellow, style = Fill)
        }
    }
}

// Drapeau Zulu (Z)
object ZuluFlag : ICSFlag("zulu") {
    override val message = "Signale que votre navire est en détresse ou en danger"

    @Composable
    override fun Flag(modifier: Modifier) {
        Canvas(modifier) {
            val A = Offset(0f, 0f)
            val B = Offset(size.width, 0f)
            val C = Offset(0f, size.height)
            val D = Offset(size.width, size.height)
            val O = Offset(size.width / 2, size.height / 2)

            // Triangle A,O,C - NOIR
            val path1 = Path().apply {
                moveTo(A.x, A.y)
                lineTo(O.x, O.y)
                lineTo(C.x, C.y)
                close()
            }
            drawPath(path1, color = Color.Black, style = Fill)

            // Triangle C,O,D - ROUGE
            val path2 = Path().apply {
                moveTo(C.x, C.y)
                lineTo(O.x, O.y)
                lineTo(D.x, D.y)
                close()
            }
            drawPath(path2, color = Color.Red, style = Fill)

            // Triangle D,O,B - BLEU
            val path3 = Path().apply {
                moveTo(D.x, D.y)
                lineTo(O.x, O.y)
                lineTo(B.x, B.y)
                close()
            }
            drawPath(path3, color = Color.Blue, style = Fill)

            // Triangle B,O,A - JAUNE
            val path4 = Path().apply {
                moveTo(B.x, B.y)
                lineTo(O.x, O.y)
                lineTo(A.x, A.y)
                close()
            }
            drawPath(path4, color = Color.Yellow, style = Fill)
        }
    }
}

// Drapeau India (I) - Fond jaune avec un cercle rouge
object IndiaFlag : ICSFlag("india") {
    override val message = "Je me tiens sur tribord"

    @Composable
    override fun Flag(modifier: Modifier) {
        Box(modifier) {
            // Fond jaune
            Box(Modifier.fillMaxSize().background(Color.Yellow))

            // Cercle rouge au centre
            Canvas(Modifier.fillMaxSize()) {
                val radius = size.minDimension * 0.3f // cercle prenant 30% de la plus petite dimension
                val center = Offset(size.width / 2, size.height / 2)

                drawCircle(
                    color = Color.Black,
                    radius = radius,
                    center = center
                )
            }
        }
    }
}

// Drapeau Uniform (U) - Vous pouvez approcher
object UniformFlag : ICSFlag("uniform") {
    override val message = "Vous pouvez approcher"

    @Composable
    override fun Flag(modifier: Modifier) {
        Box(Modifier.fillMaxSize().background(Color.White))

        Canvas(modifier) {
            val squareWidth = size.width / 2
            val squareHeight = size.height / 2

            // Carré supérieur gauche
            val path1 = Path().apply {
                moveTo(0f, 0f)
                lineTo(squareWidth, 0f)
                lineTo(squareWidth, squareHeight)
                lineTo(0f, squareHeight)
                close()
            }
            drawPath(path1, color = Color.Red, style = Fill)

            // Carré inférieur droit
            val path2 = Path().apply {
                moveTo(squareWidth, squareHeight)
                lineTo(size.width, squareHeight)
                lineTo(size.width, size.height)
                lineTo(squareWidth, size.height)
                close()
            }
            drawPath(path2, color = Color.Red, style = Fill)
        }
    }
}

