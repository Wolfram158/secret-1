package ru.academy.common.domain.exception

class BadWordException: RuntimeException() {
    override val message = "Было выбрано недопустимое для угадывания слово"
}
