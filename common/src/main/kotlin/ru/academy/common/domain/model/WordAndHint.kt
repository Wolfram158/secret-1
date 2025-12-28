package ru.academy.common.domain.model

import kotlinx.serialization.Serializable

@JvmInline
@Serializable
value class Word(val word: String)

@JvmInline
@Serializable
value class Hint(val hint: String)

@Serializable
data class WordAndHint(val word: Word, val hint: Hint)
