package ru.academy.common.domain.usecase

import ru.academy.common.domain.repository.GameRepository

class GetGameStateUseCase(
    private val gameRepository: GameRepository
) {
    operator fun invoke() = gameRepository.getGameState()
}
