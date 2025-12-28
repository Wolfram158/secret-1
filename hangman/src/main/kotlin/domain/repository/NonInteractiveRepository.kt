package domain.repository

interface NonInteractiveRepository: GameRepository {
    fun makeMove(expected: String, actual: String)
}
