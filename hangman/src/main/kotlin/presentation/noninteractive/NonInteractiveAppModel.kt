package presentation.noninteractive

import domain.usecase.BuildResponseUseCase
import domain.usecase.GetGameStateUseCase
import domain.usecase.MakeMoveNonInteractiveUseCase
import kotlinx.coroutines.CoroutineScope
import presentation.common.BaseAppModel
import presentation.common.NonInteractiveAction

class NonInteractiveAppModel<A>(
    getGameStateUseCase: GetGameStateUseCase,
    private val makeMoveNonInteractiveUseCase: MakeMoveNonInteractiveUseCase,
    buildResponseUseCase: BuildResponseUseCase,
    scope: CoroutineScope
) : BaseAppModel<A>(getGameStateUseCase, buildResponseUseCase, scope) where A : NonInteractiveAction {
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
