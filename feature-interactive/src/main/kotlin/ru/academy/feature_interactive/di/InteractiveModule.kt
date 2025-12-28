package ru.academy.feature_interactive.di

import java.util.concurrent.locks.ReentrantLock
import ru.academy.common.data.words.BlackBox
import ru.academy.common.di.CommonModule
import ru.academy.common.domain.model.Configuration
import ru.academy.common.domain.model.WordAndHint
import ru.academy.common.presentation.BaseAppModel
import ru.academy.common.presentation.InteractiveAction
import ru.academy.feature_interactive.data.output.InteractiveOutputer
import ru.academy.feature_interactive.data.repository.InteractiveRepositoryImpl
import ru.academy.feature_interactive.domain.usecase.MakeMoveInteractiveUseCase
import ru.academy.feature_interactive.presentation.InteractiveAppModel

object InteractiveModule {
    fun provideInteractiveAppModel(
        configuration: Configuration,
        wordAndHint: WordAndHint? = null
    ): BaseAppModel<InteractiveAction> {
        val attemptToHangman = CommonModule.provideAttemptToHangman()
        val lock = ReentrantLock()
        val outputer = InteractiveOutputer()
        val blackBox = BlackBox(CommonModule.gson)
        val repository = InteractiveRepositoryImpl(
            configuration,
            attemptToHangman,
            lock,
            outputer,
            blackBox,
            wordAndHint
        )
        val getGameStateUseCase = CommonModule.provideGetGameStateUseCase(repository)
        val makeMoveInteractiveUseCase = MakeMoveInteractiveUseCase(repository)
        val makeOutputUseCase = CommonModule.provideMakeOutputUseCase(repository)
        val scope = CommonModule.provideScope()
        return InteractiveAppModel(
            getGameStateUseCase,
            makeMoveInteractiveUseCase,
            makeOutputUseCase,
            scope
        )
    }
}
