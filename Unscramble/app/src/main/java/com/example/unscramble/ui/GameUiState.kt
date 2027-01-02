package com.example.unscramble.ui

import com.example.unscramble.data.allWords

data class GameUiState(
    val currentScrambledWord: String = "",
    val isGuessedWordWrong: Boolean = false
)