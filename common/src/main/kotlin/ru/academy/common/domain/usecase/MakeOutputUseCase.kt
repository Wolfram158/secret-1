package ru.academy.common.domain.usecase

import ru.academy.common.domain.model.GameState
import ru.academy.common.domain.repository.GameRepository

class MakeOutputUseCase(
    private val gameRepository: GameRepository
) {
    operator fun invoke(gameState: GameState) = gameRepository.makeOutput(gameState)
}
