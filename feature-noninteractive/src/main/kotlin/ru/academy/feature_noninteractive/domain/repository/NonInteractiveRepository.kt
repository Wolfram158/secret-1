package ru.academy.feature_noninteractive.domain.repository

import ru.academy.common.domain.repository.GameRepository

internal interface NonInteractiveRepository: GameRepository {
    fun makeMove(expected: String, actual: String)
}
