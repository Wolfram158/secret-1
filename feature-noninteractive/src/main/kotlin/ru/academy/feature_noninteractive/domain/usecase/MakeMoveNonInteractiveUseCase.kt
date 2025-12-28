package ru.academy.feature_noninteractive.domain.usecase

import ru.academy.common.domain.usecase.MakeMoveNonInteractiveUseCase
import ru.academy.feature_noninteractive.domain.repository.NonInteractiveRepository

internal class MakeMoveNonInteractiveUseCase(
    private val nonInteractiveRepository: NonInteractiveRepository
) : MakeMoveNonInteractiveUseCase {
    override operator fun invoke(expected: String, actual: String) = nonInteractiveRepository.makeMove(expected, actual)
}
