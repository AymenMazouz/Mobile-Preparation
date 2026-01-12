package com.example.snake.model

/**
 * Représente une position sur la grille
 */
data class Position(
    val x: Int,
    val y: Int
) {
    /**
     * Retourne une nouvelle position après déplacement
     */
    fun move(direction: Direction): Position {
        return when (direction) {
            Direction.UP -> Position(x, y - 1)
            Direction.DOWN -> Position(x, y + 1)
            Direction.LEFT -> Position(x - 1, y)
            Direction.RIGHT -> Position(x + 1, y)
        }
    }
}