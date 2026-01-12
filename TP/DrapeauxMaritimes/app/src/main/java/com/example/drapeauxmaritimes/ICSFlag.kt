package com.example.drapeauxmaritimes

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

sealed class ICSFlag(val codeWord: String) {
    val letter = codeWord[0].uppercaseChar()
    abstract val message: String

    @Composable
    abstract fun Flag(modifier: Modifier)

    companion object {
        val allFlags by lazy {
            ICSFlag::class.sealedSubclasses
                .mapNotNull { it.objectInstance }
                .associateBy { it.letter }
        }

        fun findFlag(letter: Char) = allFlags[letter]
    }
}