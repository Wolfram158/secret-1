package ru.academy.feature_interactive.data.output

import ru.academy.common.domain.model.GameState
import ru.academy.common.domain.model.Hangman
import ru.academy.common.domain.model.State
import ru.academy.feature_interactive.data.repository.InteractiveRepositoryImpl

internal class InteractiveOutputer {
    private var isHintShowed = false

    fun makeOutput(gameState: GameState): String? {
        return when (gameState.state) {
            is State.Failure,
            is State.InProgress,
            is State.Success -> {
                formOutput(gameState)
            }

            is State.Initial -> null
        }
    }

    private fun formOutput(gameState: GameState): String {
        return buildList {
            if (gameState.hangman != Hangman.STATE0) {
                add(gameState.hangman.state)
            }
            add(gameState.actual)
            if (gameState.state.msg.isNotBlank()) {
                add(gameState.state.msg)
            }
            if (gameState.state !is State.Failure) {
                if (gameState.isHintShowed && !isHintShowed) {
                    val hint = gameState.hint
                    hint?.let {
                        add(InteractiveRepositoryImpl.hintFormat(hint))
                    }
                    isHintShowed = true
                }
                if (!gameState.isLastLetterGuessed) {
                    add(InteractiveRepositoryImpl.attemptsRemainedFormat(gameState.configuration.maxAttempts - gameState.badAttempts))
                }
            }
        }.joinToString(separator = System.lineSeparator().repeat(2))
    }
}


