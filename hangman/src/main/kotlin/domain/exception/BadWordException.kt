package domain.exception

class BadWordException: RuntimeException() {
    override val message = "Было выбрано недопустимое для угадывания слово"
}
