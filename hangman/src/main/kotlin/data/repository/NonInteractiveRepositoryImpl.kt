package data.repository

import domain.model.Configuration
import domain.model.GameState
import domain.model.Hangman
import domain.model.State
import domain.repository.NonInteractiveRepository
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class NonInteractiveRepositoryImpl(
) : GameStateHolder(), NonInteractiveRepository {
    override fun makeMove(expected: String, actual: String) {
        val normalizedTarget = expected.trim().lowercase()
        val normalizedInput = actual.trim().lowercase()

        if (normalizedTarget == normalizedInput) {
            gameState.update {
                GameState(
                    state = State.Success(""),
                    hangman = Hangman.STATE_0,
                    isLastLetterGuessed = true,
                    expected = normalizedTarget,
                    actual = normalizedInput,
                    badAttempts = 0,
                    configuration = Configuration(maxAttempts = 1),
                    isHintShowed = false
                )
            }
            return
        }

        val result = CharArray(normalizedTarget.length) { HIDDEN_SYMBOL }

        for (char in normalizedInput) {
            for (i in normalizedTarget.indices) {
                if (normalizedTarget[i] == char && result[i] == HIDDEN_SYMBOL) {
                    result.openChar(char = char, index = i)
                }
            }
        }

        val output = String(result)

        if (normalizedTarget == output) {
            gameState.update {
                GameState(
                    state = State.Success(""),
                    hangman = Hangman.STATE_0,
                    isLastLetterGuessed = false,
                    expected = normalizedTarget,
                    actual = output,
                    badAttempts = 0,
                    configuration = Configuration(maxAttempts = 1),
                    isHintShowed = false
                )
            }
        } else {
            gameState.update {
                GameState(
                    state = State.Failure(""),
                    hangman = Hangman.STATE_0,
                    isLastLetterGuessed = false,
                    expected = normalizedTarget,
                    actual = output,
                    badAttempts = 1,
                    configuration = Configuration(maxAttempts = 1),
                    isHintShowed = false
                )
            }
        }

    }

    override fun getGameState(): StateFlow<GameState> = gameState.asStateFlow()

    override fun buildResponse(gameState: GameState) = NonInteractiveOutputer.buildResponse(gameState)

    companion object {
        private const val HIDDEN_SYMBOL = '*'
    }
}

private fun CharArray.openChar(char: Char, index: Int) {
    this[index] = char
}
