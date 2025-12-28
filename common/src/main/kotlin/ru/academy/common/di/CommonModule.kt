package ru.academy.common.di

import com.google.gson.Gson
import com.google.gson.GsonBuilder
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.asCoroutineDispatcher
import ru.academy.common.data.configuration.ConfigurationReader
import ru.academy.common.domain.model.Hangman
import ru.academy.common.domain.repository.GameRepository
import ru.academy.common.domain.usecase.GetGameStateUseCase
import ru.academy.common.domain.usecase.MakeOutputUseCase
import java.util.concurrent.Executors

object CommonModule {
    val gson: Gson = GsonBuilder().setPrettyPrinting().create()

    fun provideScope() = CoroutineScope(SupervisorJob() + Executors.newFixedThreadPool(8).asCoroutineDispatcher())

    fun provideAttemptToHangman() = Hangman.entries.toList()

    fun provideConfigurationReader() = ConfigurationReader(gson)

    fun provideMakeOutputUseCase(repository: GameRepository) = MakeOutputUseCase(repository)

    fun provideGetGameStateUseCase(repository: GameRepository) = GetGameStateUseCase(repository)

}
