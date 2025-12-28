package di

import com.google.gson.GsonBuilder
import data.repository.BlackBox
import data.repository.ConfigurationReader
import data.repository.InteractiveOutputer
import data.repository.InteractiveRepositoryImpl
import data.repository.NonInteractiveRepositoryImpl
import domain.model.Configuration
import domain.model.Hangman
import domain.model.WordAndHint
import domain.usecase.GetGameStateUseCase
import domain.usecase.MakeMoveInteractiveUseCase
import domain.usecase.MakeMoveNonInteractiveUseCase
import domain.usecase.BuildResponseUseCase
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.SupervisorJob
import presentation.common.InteractiveAction
import presentation.common.NonInteractiveAction
import presentation.interactive.InteractiveAppModel
import presentation.noninteractive.NonInteractiveAppModel

object AppComponent {
    private val gson = GsonBuilder().setPrettyPrinting().create()

    fun provideScope() = CoroutineScope(SupervisorJob())

    fun provideAttemptToHangman() = Hangman.entries.toList()

    fun provideConfigurationReader() = ConfigurationReader(gson)

    fun provideInteractiveAppModel(
        configuration: Configuration,
        wordAndHint: WordAndHint? = null
    ): InteractiveAppModel<InteractiveAction> {
        val attemptToHangman = provideAttemptToHangman()
        val outputer = InteractiveOutputer()
        val blackBox = BlackBox(gson)
        val repository = InteractiveRepositoryImpl(
            configuration,
            attemptToHangman,
            outputer,
            blackBox,
            wordAndHint
        )
        val getGameStateUseCase = GetGameStateUseCase(repository)
        val makeMoveInteractiveUseCase = MakeMoveInteractiveUseCase(repository)
        val buildResponseUseCase = BuildResponseUseCase(repository)
        val scope = provideScope()
        return InteractiveAppModel(
            getGameStateUseCase,
            makeMoveInteractiveUseCase,
            buildResponseUseCase,
            scope
        )
    }

    fun provideNonInteractiveAppModel(): NonInteractiveAppModel<NonInteractiveAction> {
        val repository = NonInteractiveRepositoryImpl()
        val getGameStateUseCase = GetGameStateUseCase(repository)
        val makeMoveNonInteractiveUseCase = MakeMoveNonInteractiveUseCase(repository)
        val buildResponseUseCase = BuildResponseUseCase(repository)
        val scope = provideScope()
        return NonInteractiveAppModel(
            getGameStateUseCase,
            makeMoveNonInteractiveUseCase,
            buildResponseUseCase,
            scope
        )
    }
}
