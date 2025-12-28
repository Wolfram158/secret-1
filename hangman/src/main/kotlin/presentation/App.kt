package presentation

import di.AppComponent
import kotlinx.coroutines.runBlocking
import presentation.common.InteractiveAction
import presentation.common.NonInteractiveAction
import presentation.common.observe

object App {
    private suspend fun doMain(args: Array<String>) {
        if (args.size == 2) {
            val model = AppComponent.provideNonInteractiveAppModel()
            val job = model.observe { gameState ->
                model.handleAction(NonInteractiveAction.MakeOutput(gameState))
            }
            model.handleAction(NonInteractiveAction.MakeMove(expected = args[0], actual = args[1]))
            job.join()
        } else {
            val model = AppComponent.provideInteractiveAppModel(
                AppComponent.provideConfigurationReader().readConfiguration()
            )
            model.observe { gameState ->
                model.handleAction(InteractiveAction.MakeOutput(gameState))
            }
            while (true) {
                readlnOrNull()?.let { letter ->
                    model.handleAction(InteractiveAction.MakeMove(letter))
                }
            }
        }
    }

    @JvmStatic
    fun main(args: Array<String>) = runBlocking {
        try {
            doMain(args)
        } catch (e: Exception) {
            println(e.message)
        }
    }
}
