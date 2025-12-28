package domain.model

data class Configuration(
    val maxAttempts: Int,
    val showCoeff: Int = 2,
    val category: String? = null
)
