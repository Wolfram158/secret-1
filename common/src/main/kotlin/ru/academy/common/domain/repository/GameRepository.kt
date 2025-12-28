package ru.academy.common.domain.repository

import kotlinx.coroutines.flow.StateFlow
import ru.academy.common.domain.model.GameState

interface GameRepository {
    fun getGameState(): StateFlow<GameState>

    fun makeOutput(gameState: GameState): String?
}
