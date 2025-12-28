package data.repository

import domain.model.Configuration
import domain.model.GameState
import domain.model.Hangman
import domain.model.State
import kotlinx.coroutines.flow.MutableStateFlow

abstract class GameStateHolder {
    protected val gameState = MutableStateFlow(
        GameState(
            state = State.Initial(""),
            hangman = Hangman.STATE_0,
            isLastLetterGuessed = false,
            expected = "",
            actual = "",
            badAttempts = 0,
            configuration = Configuration(11),
            isHintShowed = false
        )
    )
}
