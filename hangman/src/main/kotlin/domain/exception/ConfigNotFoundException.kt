package domain.exception

class ConfigNotFoundException(template: String) : RuntimeException() {
    override val message: String =
        "Если программа запускается с помощью jar, необходимо поместить в одной директории с jar файл config.json. Пример содержимого:\n$template"
}
