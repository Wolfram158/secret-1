package domain.usecase

import domain.repository.InteractiveRepository

class MakeMoveInteractiveUseCase(
    private val interactiveRepository: InteractiveRepository
) {
    operator fun invoke(letter: String) = interactiveRepository.makeMove(letter)
}
