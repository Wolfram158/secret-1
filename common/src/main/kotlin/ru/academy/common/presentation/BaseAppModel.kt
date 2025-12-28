package ru.academy.common.presentation

import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import ru.academy.common.domain.model.GameState
import ru.academy.common.domain.usecase.GetGameStateUseCase
import ru.academy.common.domain.usecase.MakeOutputUseCase

abstract class BaseAppModel<A : Action>(
    getGameStateUseCase: GetGameStateUseCase,
    private val makeOutputUseCase: MakeOutputUseCase,
    val scope: CoroutineScope
) : ActionHandler<A> {
    val gameState = getGameStateUseCase()
    protected val _output = MutableStateFlow<String?>(null)
    val output = _output.asStateFlow()

    protected fun reduceMakeOutput(gameState: GameState) {
        _output.update {
            makeOutputUseCase(gameState)
        }
    }
}
