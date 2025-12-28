package data.repository

import domain.model.GameState
import domain.model.State

object NonInteractiveOutputer {
    fun buildResponse(gameState: GameState): String? {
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
