package com.example.examprep.model

/**
 * Représente un puzzle récupéré du serveur
 *
 * @param id Identifiant unique du puzzle (ex: "abc123")
 * @param name Nom du lieu (ex: "Salle B201")
 * @param email Email utilisé pour créer le puzzle
 * @param difficulty Difficulté entre 2 et 7 (nombre de pièces par côté)
 */
data class Puzzle(
    val id: String,
    val name: String,
    val email: String,
    val difficulty: Int
)