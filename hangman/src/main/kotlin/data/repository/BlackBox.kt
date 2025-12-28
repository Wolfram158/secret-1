package data.repository

import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import domain.exception.CategoryDoesNotExistException
import domain.exception.InternalException
import domain.model.WordAndHint
import java.io.File

class BlackBox(
    gson: Gson
) {
    private val categoryToWordItems = HashMap<String, List<WordAndHint>>()

    init {
        val json = try {
            File(PATH_TO_WORDS).readText()
        } catch (_: Exception) {
            try {
                File(TEST_PATH_TO_WORDS).readText()
            } catch (_: Exception) {
                val inputStream = this::class.java.getResourceAsStream(JAR_PATH_TO_WORDS)
                    ?: throw InternalException("Возможно, повреждена структура проекта!")
                inputStream.readAllBytes().toString(charset = Charsets.UTF_8)
            }
        }
        val type = object : TypeToken<Map<String, List<WordAndHint>>>() {}.type
        categoryToWordItems.putAll(gson.fromJson(json, type))
    }

    fun getByCategory(category: String?): WordAndHint {
        if (category == null) {
            return (categoryToWordItems[categoryToWordItems.keys.random()]
                ?: throw InternalException("Произошла ошибка при выборе слова!")).random()
        }
        val wordItems = categoryToWordItems[category]
        if (wordItems == null) {
            throw CategoryDoesNotExistException(category, categoryToWordItems.keys)
        } else {
            return wordItems.random()
        }
    }

    companion object {
        private const val PATH_TO_WORDS = "./hangman/src/main/resources/words/words.json"
        private const val TEST_PATH_TO_WORDS = "./src/main/resources/words/words.json"
        private const val JAR_PATH_TO_WORDS = "/words/words.json"
    }
}
