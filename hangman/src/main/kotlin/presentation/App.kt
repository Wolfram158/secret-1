package presentation

import di.AppComponent
import ru.academy.common.presentation.InteractiveAction
import ru.academy.common.presentation.NonInteractiveAction
import ru.academy.common.presentation.observe

object App {
    private fun doMain(args: Array<String>) {
        if (args.size == 2) {
            val model = AppComponent.noninteractiveModule.provideNonInteractiveAppModel()
            model.observe { gameState ->
                model.handleAction(NonInteractiveAction.MakeOutput(gameState))
            }
            model.handleAction(NonInteractiveAction.MakeMove(expected = args[0], actual = args[1]))
        } else {
            val model = AppComponent.interactiveModule.provideInteractiveAppModel(
                AppComponent.commonModule.provideConfigurationReader().readConfiguration()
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
    fun main(args: Array<String>) {
        try {
            doMain(args)
        } catch (e: Exception) {
            println(e.message)
        }
    }
}
