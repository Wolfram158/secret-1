package ru.academy.common.domain.model

import kotlinx.serialization.Serializable

@Serializable
data class Configuration(
    val maxAttempts: Int,
    val showCoeff: Int = 2,
    val category: String? = null
)
