package presentation.common

import domain.model.GameState

sealed interface InteractiveAction : Action {
    class MakeMove(val letter: String) : InteractiveAction

    class MakeOutput(val gameState: GameState) : InteractiveAction
}
