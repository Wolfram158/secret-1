package ru.academy.feature_interactive.domain.usecase

import ru.academy.common.domain.usecase.MakeMoveInteractiveUseCase
import ru.academy.feature_interactive.domain.repository.InteractiveRepository

internal class MakeMoveInteractiveUseCase(
    private val interactiveRepository: InteractiveRepository
) : MakeMoveInteractiveUseCase {
    override operator fun invoke(letter: String) = interactiveRepository.makeMove(letter)
}
