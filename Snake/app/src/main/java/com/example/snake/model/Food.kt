package com.example.snake.model

/**
 * Représente la nourriture
 */
data class Food(
    val position: Position,
    val points: Int = 10
)