package ru.academy.common.data.repository

import kotlinx.coroutines.flow.MutableStateFlow
import ru.academy.common.domain.model.Configuration
import ru.academy.common.domain.model.GameState
import ru.academy.common.domain.model.Hangman
import ru.academy.common.domain.model.State

abstract class AbstractGameRepository {
    protected val gameState = MutableStateFlow(
        GameState(
            state = State.Initial(""),
            hangman = Hangman.STATE0,
            isLastLetterGuessed = false,
            expected = "",
            actual = "",
            badAttempts = 0,
            configuration = Configuration(11),
            isHintShowed = false
        )
    )
}
