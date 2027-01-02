package com.example.unscramble.ui

import android.util.Log
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.example.unscramble.data.allWords
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class GameViewModel : ViewModel() {
    private val _uiState = MutableStateFlow(GameUiState());

    // Ez ad publikus hozzaferest a privat _uiState valtozohoz. Csak getter!
    val uiState: StateFlow<GameUiState> = _uiState.asStateFlow()

    // User aktualis tippjenek tarolasa Statekent
    var userGuess by mutableStateOf("")
        private set

    private lateinit var currentWord: String

    // Set of words used in the game
    private var usedWords: MutableSet<String> = mutableSetOf()

   fun pickRandomWordAndShuffle() : String {

        currentWord = allWords.random()

        if (usedWords.contains(currentWord)) {
            return pickRandomWordAndShuffle()
        }

       usedWords.add(currentWord)
       return shuffleCurrentWord(currentWord)
    }

    fun shuffleCurrentWord(word: String): String {
        var tempWord: CharArray = word.toCharArray()
        //Scrambo!!! https://youtu.be/_FyJyurljoM?si=n0BsV_p-6Mq2JM0W
        tempWord.shuffle()
        while (String(tempWord) == word) {
            tempWord.shuffle()
        }
        return String(tempWord)
    }

    fun resetGame() {
        usedWords.clear()
        _uiState.value = GameUiState(currentScrambledWord = pickRandomWordAndShuffle())
    }

    init {
        resetGame()
    }

    fun updateUserGuess(guessedWord: String) {
        userGuess = guessedWord
    }

    fun checkUserGuess() {

        Log.d("GUTENTAG", "checkUserGuess hivas tortent")
        if (userGuess.equals(currentWord, ignoreCase = true)) {
        }
        else {
            _uiState.update { currState -> currState.copy(isGuessedWordWrong = true) }
        }
        // Reset user guess
        updateUserGuess("")
    }


}