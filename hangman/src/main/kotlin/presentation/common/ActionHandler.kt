package presentation.common

interface ActionHandler<A : Action> {
    fun handleAction(action: A)
}
