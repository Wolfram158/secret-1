package presentation.common

import domain.model.GameState
import domain.model.State
import kotlin.system.exitProcess
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch
import kotlinx.coroutines.sync.Mutex

fun <A : Action> BaseAppModel<A>.observe(
    onCollectGameState: suspend (GameState) -> Unit
): Job {
    val mtx = Mutex()
    val job = scope.launch {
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
    return job
}
