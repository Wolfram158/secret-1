package ru.academy.feature_interactive.presentation

import kotlinx.coroutines.CoroutineScope
import ru.academy.common.domain.usecase.GetGameStateUseCase
import ru.academy.common.domain.usecase.MakeMoveInteractiveUseCase
import ru.academy.common.domain.usecase.MakeOutputUseCase
import ru.academy.common.presentation.BaseAppModel
import ru.academy.common.presentation.InteractiveAction

internal class InteractiveAppModel<A>(
    getGameStateUseCase: GetGameStateUseCase,
    private val makeMoveInteractiveUseCase: MakeMoveInteractiveUseCase,
    makeOutputUseCase: MakeOutputUseCase,
    scope: CoroutineScope
) : BaseAppModel<A>(getGameStateUseCase, makeOutputUseCase, scope) where A : InteractiveAction {
    override fun handleAction(action: A) {
        when (action) {
            is InteractiveAction.MakeMove -> reduceMakeMove(action)
            is InteractiveAction.MakeOutput -> reduceMakeOutput(action.gameState)
        }
    }

    private fun reduceMakeMove(action: InteractiveAction.MakeMove) {
        makeMoveInteractiveUseCase(action.letter)
    }
}
