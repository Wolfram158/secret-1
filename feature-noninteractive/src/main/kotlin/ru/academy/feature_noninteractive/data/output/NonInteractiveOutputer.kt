package ru.academy.feature_noninteractive.data.output

import ru.academy.common.domain.model.GameState
import ru.academy.common.domain.model.State

internal object NonInteractiveOutputer {
    fun makeOutput(gameState: GameState): String? {
        return when (val state = gameState.state) {
            is State.Failure -> {
                state.msg.ifEmpty {
                    "${gameState.actual};NEG"
                }
            }

            is State.InProgress -> ""
            is State.Success -> {
                "${gameState.actual};POS"
            }

            is State.Initial -> null
        }
    }
}
