package domain.usecase

import domain.repository.GameRepository

class GetGameStateUseCase(
    private val gameRepository: GameRepository
) {
    operator fun invoke() = gameRepository.getGameState()
}
