package ru.academy.common.domain.usecase

interface MakeMoveNonInteractiveUseCase {
    operator fun invoke(expected: String, actual: String)
}
