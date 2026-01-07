package com.example.checkers.ui.components

import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

/**
 * Case qui change de couleur en boucle (animation infinie)
 * Composant réutilisable pour créer des effets visuels
 */
@Composable
fun AnimatedSquare(
    modifier: Modifier = Modifier,
    colorStart: Color = Color.Black,
    colorEnd: Color = Color.White,
    durationMillis: Int = 1000
) {
    // Animation infinie entre 0f et 1f
    val infiniteTransition = rememberInfiniteTransition(label = "color")
    val animatedProgress by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis, easing = LinearEasing),
            repeatMode = RepeatMode.Reverse  // Alterne : 0→1→0→1...
        ),
        label = "progress"
    )

    // Interpolation entre les deux couleurs
    val animatedColor = Color(
        red = colorStart.red + (colorEnd.red - colorStart.red) * animatedProgress,
        green = colorStart.green + (colorEnd.green - colorStart.green) * animatedProgress,
        blue = colorStart.blue + (colorEnd.blue - colorStart.blue) * animatedProgress
    )

    Box(
        modifier = modifier.background(animatedColor)
    )
}

@Preview
@Composable
fun AnimatedSquarePreview() {
    AnimatedSquare(modifier = Modifier.size(100.dp))
}