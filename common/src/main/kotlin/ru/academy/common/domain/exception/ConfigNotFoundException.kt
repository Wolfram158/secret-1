package ru.academy.common.domain.exception

class ConfigNotFoundException(template: String) : RuntimeException() {
    override val message: String =
        "Если программа запускается с помощью jar, необходимо поместить в одной директории с jar файл config.json. " +
            "Рабочей директорией при этом должна являться директория, в которой находится jar. " +
            "Пример содержимого:${System.lineSeparator()}$template"
}
