package presentation.interactive

import di.AppComponent
import domain.exception.BadWordException
import domain.model.Configuration
import domain.model.Hint
import domain.model.State
import domain.model.Word
import domain.model.WordAndHint
import kotlin.test.Test
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertThrows
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.assertInstanceOf
import presentation.common.InteractiveAction

class InteractiveAppModelTest {
    private lateinit var model: InteractiveAppModel<InteractiveAction>

    @BeforeEach
    fun setUp() {
        model = AppComponent.provideInteractiveAppModel(Configuration(maxAttempts = maxAttempts))
    }

    @Test
    fun `WHEN letter is incorrect THEN game state won't be changed`() {
        model.handleAction(InteractiveAction.MakeMove("а"))
        val gameState1 = model.gameState.value.copy(state = State.InProgress(""))
        model.handleAction(InteractiveAction.MakeMove("abc"))
        val gameState2 = model.gameState.value.copy(state = State.InProgress(""))
        assertEquals(gameState1, gameState2)
    }

    @Test
    fun `WHEN failure became THEN failure forever`() {
        val goodLetters = model.gameState.value.expected.toSet()
        for (ch in 'а'..'я') {
            if (ch !in goodLetters) {
                model.handleAction(InteractiveAction.MakeMove(ch.toString()))
            }
        }
        for (ch in goodLetters) {
            model.handleAction(InteractiveAction.MakeMove(ch.toString()))
        }
        assertTrue(model.gameState.value.state is State.Failure)
    }

    @Test
    fun `WHEN upper letter THEN it is the same as lower letter`() {
        model.gameState.value.expected.toSet().forEachIndexed { index, ch ->
            if (index % 2 == 0) {
                model.handleAction(InteractiveAction.MakeMove(ch.lowercase()))
            } else {
                model.handleAction(InteractiveAction.MakeMove(ch.uppercase()))
            }
        }
        assertTrue(model.gameState.value.state is State.Success)
    }

    @Test
    fun `GIVEN start of game WHEN move THEN state changes correctly`() {
        model = AppComponent.provideInteractiveAppModel(
            Configuration(maxAttempts = maxAttempts), WordAndHint(
                Word("Карандаш"),
                Hint("инструмент в виде стержня")
            )
        )
        model.handleAction(InteractiveAction.MakeMove("а"))
        assertEquals(model.gameState.value.actual, "_ а _ а _ _ а _")
        assertInstanceOf<State.InProgress>(model.gameState.value.state)
        model.handleAction(InteractiveAction.MakeMove("х"))
        assertEquals(model.gameState.value.actual, "_ а _ а _ _ а _")
        assertEquals(model.gameState.value.badAttempts, 1)
        model.handleAction(InteractiveAction.MakeMove("ъ"))
        assertEquals(model.gameState.value.actual, "_ а _ а _ _ а _")
        assertEquals(model.gameState.value.badAttempts, 2)
        model.handleAction(InteractiveAction.MakeMove("к"))
        assertEquals(model.gameState.value.actual, "к а _ а _ _ а _")
        assertInstanceOf<State.InProgress>(model.gameState.value.state)
        model.handleAction(InteractiveAction.MakeMove("р"))
        assertEquals(model.gameState.value.actual, "к а р а _ _ а _")
        assertInstanceOf<State.InProgress>(model.gameState.value.state)
        model.handleAction(InteractiveAction.MakeMove("н"))
        assertEquals(model.gameState.value.actual, "к а р а н _ а _")
        assertInstanceOf<State.InProgress>(model.gameState.value.state)
        model.handleAction(InteractiveAction.MakeMove("д"))
        assertEquals(model.gameState.value.actual, "к а р а н д а _")
        assertInstanceOf<State.InProgress>(model.gameState.value.state)
        model.handleAction(InteractiveAction.MakeMove("ш"))
        assertEquals(model.gameState.value.actual, "карандаш")
        assertInstanceOf<State.Success>(model.gameState.value.state)
    }

    @Test
    fun `WHEN bad mystery word THEN end immediately`() {
        assertThrows(BadWordException::class.java) {
            AppComponent.provideInteractiveAppModel(
                Configuration(maxAttempts = maxAttempts), WordAndHint(
                    Word(""),
                    Hint("")
                )
            )
        }
    }

    companion object {
        private val maxAttempts = AppComponent.provideAttemptToHangman().size - 1
    }
}
