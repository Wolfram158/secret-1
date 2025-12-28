package ru.academy.feature_interactive.domain.repository

import ru.academy.common.domain.repository.GameRepository

internal interface InteractiveRepository: GameRepository {
    fun makeMove(letter: String)
}
