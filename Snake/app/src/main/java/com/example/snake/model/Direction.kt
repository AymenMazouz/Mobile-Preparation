package com.example.snake.model

/**
 * Les 4 directions possibles
 */
enum class Direction {
    UP, DOWN, LEFT, RIGHT;

    /**
     * Retourne la direction opposée
     */
    fun opposite(): Direction {
        return when (this) {
            UP -> DOWN
            DOWN -> UP
            LEFT -> RIGHT
            RIGHT -> LEFT
        }
    }
}