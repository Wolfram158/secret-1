package ru.academy.feature_noninteractive.data.repository

import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import ru.academy.common.data.repository.AbstractGameRepository
import ru.academy.common.domain.model.Configuration
import ru.academy.common.domain.model.GameState
import ru.academy.common.domain.model.Hangman
import ru.academy.common.domain.model.State
import ru.academy.feature_noninteractive.data.output.NonInteractiveOutputer
import ru.academy.feature_noninteractive.domain.repository.NonInteractiveRepository

internal class NonInteractiveRepositoryImpl(
) : AbstractGameRepository(), NonInteractiveRepository {
    override fun makeMove(expected: String, actual: String) {
        val normalizedTarget = expected.trim().lowercase()
        val normalizedInput = actual.trim().lowercase()

        if (normalizedTarget == normalizedInput) {
            gameState.update { it ->
                GameState(
                    state = State.Success(""),
                    hangman = Hangman.STATE0,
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
            gameState.update { it ->
                GameState(
                    state = State.Success(""),
                    hangman = Hangman.STATE0,
                    isLastLetterGuessed = false,
                    expected = normalizedTarget,
                    actual = output,
                    badAttempts = 0,
                    configuration = Configuration(maxAttempts = 1),
                    isHintShowed = false
                )
            }
        } else {
            gameState.update { it ->
                GameState(
                    state = State.Failure(""),
                    hangman = Hangman.STATE0,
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

    override fun makeOutput(gameState: GameState) = NonInteractiveOutputer.makeOutput(gameState)

    companion object {
        private const val HIDDEN_SYMBOL = '*'
    }
}

private fun CharArray.openChar(char: Char, index: Int) {
    this[index] = char
}
