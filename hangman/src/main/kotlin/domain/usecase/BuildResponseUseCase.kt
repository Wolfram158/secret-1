package domain.usecase

import domain.model.GameState
import domain.repository.GameRepository

class BuildResponseUseCase(
    private val gameRepository: GameRepository
) {
    operator fun invoke(gameState: GameState) = gameRepository.buildResponse(gameState)
}
