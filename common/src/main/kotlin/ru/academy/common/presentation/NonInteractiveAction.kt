package ru.academy.common.presentation

import ru.academy.common.domain.model.GameState

sealed interface NonInteractiveAction : Action {
    class MakeMove(val expected: String, val actual: String) : NonInteractiveAction

    class MakeOutput(val gameState: GameState) : NonInteractiveAction
}
