package data.repository

import domain.model.GameState
import domain.model.Hangman
import domain.model.State

class InteractiveOutputer {
    private var isHintShowed = false

    fun buildResponse(gameState: GameState): String? {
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
            if (gameState.hangman != Hangman.STATE_0) {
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


