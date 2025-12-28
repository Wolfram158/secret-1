package ru.academy.feature_noninteractive.presentation

import kotlinx.coroutines.CoroutineScope
import ru.academy.common.domain.usecase.GetGameStateUseCase
import ru.academy.common.domain.usecase.MakeMoveNonInteractiveUseCase
import ru.academy.common.domain.usecase.MakeOutputUseCase
import ru.academy.common.presentation.BaseAppModel
import ru.academy.common.presentation.NonInteractiveAction

internal class NonInteractiveAppModel<A>(
    getGameStateUseCase: GetGameStateUseCase,
    private val makeMoveNonInteractiveUseCase: MakeMoveNonInteractiveUseCase,
    makeOutputUseCase: MakeOutputUseCase,
    scope: CoroutineScope
) : BaseAppModel<A>(getGameStateUseCase, makeOutputUseCase, scope) where A : NonInteractiveAction {
    override fun handleAction(action: A) {
        when (action) {
            is NonInteractiveAction.MakeMove -> reduceMakeMove(action)
            is NonInteractiveAction.MakeOutput -> reduceMakeOutput(action.gameState)
        }
    }

    private fun reduceMakeMove(action: NonInteractiveAction.MakeMove) {
        makeMoveNonInteractiveUseCase(actual = action.actual, expected = action.expected)
    }

}
