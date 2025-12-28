package ru.academy.common.domain.model

data class GameState(
    val state: State,
    val hangman: Hangman,
    val usedGoodLetters: Set<String> = setOf(),
    val usedBadLetters: Set<String> = setOf(),
    val isLastLetterGuessed: Boolean,
    val expected: String,
    val actual: String,
    val badAttempts: Int,
    val configuration: Configuration,
    val hint: String? = null,
    val isHintShowed: Boolean
)
