package domain.repository

import domain.model.GameState
import kotlinx.coroutines.flow.StateFlow

interface GameRepository {
    fun getGameState(): StateFlow<GameState>

    fun buildResponse(gameState: GameState): String?
}
