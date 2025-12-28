package presentation.interactive

import domain.usecase.GetGameStateUseCase
import domain.usecase.MakeMoveInteractiveUseCase
import domain.usecase.BuildResponseUseCase
import kotlinx.coroutines.CoroutineScope
import presentation.common.BaseAppModel
import presentation.common.InteractiveAction

class InteractiveAppModel<A>(
    getGameStateUseCase: GetGameStateUseCase,
    private val makeMoveInteractiveUseCase: MakeMoveInteractiveUseCase,
    buildResponseUseCase: BuildResponseUseCase,
    scope: CoroutineScope
) : BaseAppModel<A>(getGameStateUseCase, buildResponseUseCase, scope) where A : InteractiveAction {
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
