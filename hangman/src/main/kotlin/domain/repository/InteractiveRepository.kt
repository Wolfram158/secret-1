package domain.repository

interface InteractiveRepository: GameRepository {
    fun makeMove(letter: String)
}
