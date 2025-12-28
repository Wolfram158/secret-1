package ru.academy.common.domain.exception

class InternalException(msg: String) : RuntimeException() {
    override val message: String = "Случилось что-то невероятное!${System.lineSeparator()}$msg"
}
