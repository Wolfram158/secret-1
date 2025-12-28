package ru.academy.feature_noninteractive.di

import ru.academy.common.di.CommonModule
import ru.academy.common.di.CommonModule.provideScope
import ru.academy.common.presentation.BaseAppModel
import ru.academy.common.presentation.NonInteractiveAction
import ru.academy.feature_noninteractive.data.repository.NonInteractiveRepositoryImpl
import ru.academy.feature_noninteractive.domain.usecase.MakeMoveNonInteractiveUseCase
import ru.academy.feature_noninteractive.presentation.NonInteractiveAppModel

object NonInteractiveModule {
    fun provideNonInteractiveAppModel(): BaseAppModel<NonInteractiveAction> {
        val repository = NonInteractiveRepositoryImpl()
        val getGameStateUseCase = CommonModule.provideGetGameStateUseCase(repository)
        val makeMoveNonInteractiveUseCase = MakeMoveNonInteractiveUseCase(repository)
        val makeOutputUseCase = CommonModule.provideMakeOutputUseCase(repository)
        val scope = provideScope()
        return NonInteractiveAppModel(
            getGameStateUseCase,
            makeMoveNonInteractiveUseCase,
            makeOutputUseCase,
            scope
        )
    }
}
