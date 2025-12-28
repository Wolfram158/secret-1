package domain.model

@JvmInline
value class Word(val word: String)

@JvmInline
value class Hint(val hint: String)

data class WordAndHint(val word: Word, val hint: Hint)
