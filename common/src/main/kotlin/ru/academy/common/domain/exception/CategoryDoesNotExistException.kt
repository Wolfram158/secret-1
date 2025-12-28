package ru.academy.common.domain.exception

class CategoryDoesNotExistException(
    givenCategory: String,
    availableCategories: Set<String>
) : RuntimeException() {
    override val message: String? =
        "Категория $givenCategory не существует. Доступны категории: ${availableCategories.joinToString(separator = ", ")}."
}
