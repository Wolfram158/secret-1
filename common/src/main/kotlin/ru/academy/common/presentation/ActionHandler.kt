package ru.academy.common.presentation

interface ActionHandler<A : Action> {
    fun handleAction(action: A)
}
