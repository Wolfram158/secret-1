package data.repository

import domain.exception.BadWordException
import domain.model.Configuration
import domain.model.GameState
import domain.model.Hangman
import domain.model.State
import domain.model.WordAndHint
import domain.repository.InteractiveRepository
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class InteractiveRepositoryImpl(
    private val configuration: Configuration,
    private val attemptToHangman: List<Hangman>,
    private val outputer: InteractiveOutputer,
    blackBox: BlackBox,
    wordAndHint: WordAndHint? = null
) : GameStateHolder(), InteractiveRepository {
    init {
        val wordAndHint = wordAndHint ?: blackBox.getByCategory(configuration.category)
        if (wordAndHint.word.word.isBlank()) {
            throw BadWordException()
        }
        gameState.update {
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
        val letter = letter.trim().lowercase()
        val state = gameState.value
        val badAttempts = state.badAttempts
        val maxAttempts = configuration.maxAttempts
        if (badAttempts >= maxAttempts) {
            return
        } else if (letter.isBlank() || letter.length > 1) {
            considerIncorrectLetterCase(letter)
        } else if (state.usedGoodLetters.contains(letter)) {
            considerAlreadyUsedLetterCase(letter)
        } else if (state.expected.contains(letter)) {
            considerLetterGuessedCase(letter, state)
        } else {
            considerLetterNotGuessedCase(letter, state)
        }
    }

    override fun getGameState(): StateFlow<GameState> = gameState.asStateFlow()

    override fun buildResponse(gameState: GameState) = outputer.buildResponse(gameState)

    private fun considerLetterNotGuessedCase(letter: String, state: GameState) {
        val badAttempts = state.badAttempts
        val maxAttempts = configuration.maxAttempts
        val base = attemptToHangman.size - 1
        val state = gameState.value
        val newBadAttempts = badAttempts + 1
        if (state.usedBadLetters.contains(letter)) {
            gameState.update {
                it.copy(
                    state = it.state.changeMsg(alreadyUsedLetterFormat(letter)),
                    isHintShowed = it.isHintShowed || configuration.showCoeff * badAttempts >= maxAttempts
                )
            }
        } else if (newBadAttempts >= maxAttempts) {
            gameState.update {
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
            gameState.update {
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
            gameState.update {
                it.copy(
                    state = State.Success(SUCCESS),
                    usedGoodLetters = it.expected.map { ch -> ch.toString() }.toSet(),
                    isLastLetterGuessed = true,
                    actual = it.expected,
                )
            }
        } else {
            gameState.update {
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
