package domain.usecase

import domain.repository.NonInteractiveRepository

class MakeMoveNonInteractiveUseCase(
    private val nonInteractiveRepository: NonInteractiveRepository
) {
    operator fun invoke(expected: String, actual: String) = nonInteractiveRepository.makeMove(expected, actual)
}
