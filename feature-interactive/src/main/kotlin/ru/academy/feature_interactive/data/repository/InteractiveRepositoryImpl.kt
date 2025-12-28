package ru.academy.feature_interactive.data.repository

import java.util.concurrent.locks.ReentrantLock
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import ru.academy.common.data.repository.AbstractGameRepository
import ru.academy.common.data.words.BlackBox
import ru.academy.common.domain.exception.BadWordException
import ru.academy.common.domain.model.Configuration
import ru.academy.common.domain.model.GameState
import ru.academy.common.domain.model.Hangman
import ru.academy.common.domain.model.State
import ru.academy.common.domain.model.WordAndHint
import ru.academy.feature_interactive.data.output.InteractiveOutputer
import ru.academy.feature_interactive.domain.repository.InteractiveRepository

internal class InteractiveRepositoryImpl(
    private val configuration: Configuration,
    private val attemptToHangman: List<Hangman>,
    private val lock: ReentrantLock,
    private val outputer: InteractiveOutputer,
    blackBox: BlackBox,
    wordAndHint: WordAndHint? = null
) : AbstractGameRepository(), InteractiveRepository {
    init {
        val wordAndHint = wordAndHint ?: blackBox.getByCategory(configuration.category)
        if (wordAndHint.word.word.isBlank()) {
            throw BadWordException()
        }
        gameState.update { it ->
            GameState(
                state = State.InProgress(""),
                hangman = attemptToHangman[0],
                isLastLetterGuessed = false,
                expected = wordAndHint.word.word.lowercase(),
                actual = wordAndHint.word.word.map { "_" }.joinToString(" "),
                badAttempts = 0,
                configuration = configuration,
                hint = wordAndHint.hint.hint,
                isHintShowed = false
            )
        }
    }

    override fun makeMove(letter: String) {
        lock.lock()
        val letter = letter.trim().lowercase()
        val state = gameState.value
        val badAttempts = state.badAttempts
        val maxAttempts = configuration.maxAttempts
        if (badAttempts >= maxAttempts) {
        } else if (letter.isBlank() || letter.length > 1) {
            considerIncorrectLetterCase(letter)
        } else if (state.usedGoodLetters.contains(letter)) {
            considerAlreadyUsedLetterCase(letter)
        } else if (state.expected.contains(letter)) {
            considerLetterGuessedCase(letter, state)
        } else {
            considerLetterNotGuessedCase(letter, state)
        }
        lock.unlock()
    }

    override fun getGameState(): StateFlow<GameState> = gameState.asStateFlow()

    override fun makeOutput(gameState: GameState) = outputer.makeOutput(gameState)

    private fun considerLetterNotGuessedCase(letter: String, state: GameState) {
        val badAttempts = state.badAttempts
        val maxAttempts = configuration.maxAttempts
        val base = attemptToHangman.size - 1
        val state = gameState.value
        val newBadAttempts = badAttempts + 1
        if (state.usedBadLetters.contains(letter)) {
            gameState.update { it ->
                it.copy(
                    state = it.state.changeMsg(alreadyUsedLetterFormat(letter)),
                    isHintShowed = it.isHintShowed || configuration.showCoeff * badAttempts >= maxAttempts
                )
            }
        } else if (newBadAttempts >= maxAttempts) {
            gameState.update { it ->
                it.copy(
                    state = State.Failure(FAILURE),
                    hangman = attemptToHangman.last(),
                    isLastLetterGuessed = false,
                    badAttempts = maxAttempts,
                    usedBadLetters = it.usedBadLetters + letter,
                    isHintShowed = it.isHintShowed || configuration.showCoeff * newBadAttempts >= maxAttempts
                )
            }
        } else {
            gameState.update { it ->
                it.copy(
                    state = State.InProgress(""),
                    hangman = attemptToHangman[calculateHangmanIndex(newBadAttempts, maxAttempts, base)],
                    isLastLetterGuessed = false,
                    badAttempts = newBadAttempts,
                    usedBadLetters = it.usedBadLetters + letter,
                    isHintShowed = it.isHintShowed || configuration.showCoeff * newBadAttempts >= maxAttempts
                )
            }
        }
    }

    private fun considerLetterGuessedCase(letter: String, state: GameState) {
        val chr = letter[0]
        val newActualList = buildList {
            state.actual.replace(" ", "").forEachIndexed { index, ch ->
                if (state.expected[index] == chr) {
                    add(chr)
                } else {
                    add(ch)
                }
            }
        }
        if (newActualList.joinToString("") == state.expected) {
            gameState.update { it ->
                it.copy(
                    state = State.Success(SUCCESS),
                    usedGoodLetters = it.expected.map { ch -> ch.toString() }.toSet(),
                    isLastLetterGuessed = true,
                    actual = it.expected,
                )
            }
        } else {
            gameState.update { it ->
                it.copy(
                    state = State.InProgress(""),
                    usedGoodLetters = it.usedGoodLetters + letter,
                    isLastLetterGuessed = true,
                    actual = newActualList.joinToString(" ")
                )
            }
        }
    }

    private fun considerAlreadyUsedLetterCase(letter: String) {
        gameState.update { it ->
            it.copy(
                state = State.InProgress(alreadyUsedLetterFormat(letter)),
            )
        }
    }

    private fun considerIncorrectLetterCase(letter: String) {
        gameState.update { it ->
            it.copy(
                state = State.InProgress(incorrectLetterFormat(letter))
            )
        }
    }

    companion object {
        const val SUCCESS = "Успех!"
        const val FAILURE = "Поражение: закончились попытки и слово не угадано"
        fun incorrectLetterFormat(letter: String) = "Буква '$letter' недопустима"
        fun alreadyUsedLetterFormat(letter: String) = "Буква '$letter' уже была использована"
        fun calculateHangmanIndex(badAttempts: Int, maxAttempts: Int, base: Int) =
            (base.toDouble() / maxAttempts * badAttempts).toInt()

        fun attemptsRemainedFormat(count: Int) = "Попыток осталось: $count"
        fun hintFormat(hint: String) = "Подсказка: $hint"
    }
}
