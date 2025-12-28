package presentation.common

import domain.model.GameState
import domain.usecase.GetGameStateUseCase
import domain.usecase.BuildResponseUseCase
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

abstract class BaseAppModel<A : Action>(
    getGameStateUseCase: GetGameStateUseCase,
    private val buildResponseUseCase: BuildResponseUseCase,
    val scope: CoroutineScope
): ActionHandler<A> {
    val gameState = getGameStateUseCase()
    protected val _output = MutableStateFlow<String?>(null)
    val output = _output.asStateFlow()

    protected fun reduceMakeOutput(gameState: GameState) {
        _output.update {
            buildResponseUseCase(gameState)
        }
    }
}
