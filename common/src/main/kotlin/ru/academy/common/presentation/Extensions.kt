package ru.academy.common.presentation

import kotlin.system.exitProcess
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch
import kotlinx.coroutines.sync.Mutex
import ru.academy.common.domain.model.GameState
import ru.academy.common.domain.model.State

fun <A : Action> BaseAppModel<A>.observe(
    onCollectGameState: suspend (GameState) -> Unit
) {
    val mtx = Mutex()
    scope.launch {
        output.collectLatest { output ->
            output?.let {
                mtx.lock()
                println(it)
                val gameState = gameState.value
                if (gameState.state !is State.Initial && gameState.state !is State.InProgress) {
                    exitProcess(0)
                }
                mtx.unlock()
            }
        }
    }
    scope.launch {
        gameState.collectLatest(onCollectGameState)
    }
}
