package ru.academy.common.data.words

import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import java.io.File
import ru.academy.common.domain.exception.CategoryDoesNotExistException
import ru.academy.common.domain.exception.InternalException
import ru.academy.common.domain.model.WordAndHint

class BlackBox(
    gson: Gson
) {
    private val categoryToWordItems = HashMap<String, List<WordAndHint>>()

    private val signal by lazy {
        val json = try {
            File(PATH_TO_WORDS).readText()
        } catch (_: Exception) {
            try {
                File(TEST_PATH_TO_WORDS).readText()
            } catch (_: Exception) {
                val istream = this::class.java.getResourceAsStream(JAR_PATH_TO_WORDS)
                    ?: throw InternalException("Возможно, повреждена структура проекта!")
                istream.readAllBytes().toString(charset = Charsets.UTF_8)
            }
        }
        val type = object : TypeToken<Map<String, List<WordAndHint>>>() {}.type
        categoryToWordItems.putAll(gson.fromJson(json, type))
    }

    fun getByCategory(category: String?): WordAndHint {
        signal
        if (category == null) {
            return (categoryToWordItems[categoryToWordItems.keys.random()]
                ?: throw InternalException("BlackBox")).random()
        }
        val wordItem = categoryToWordItems[category]
        if (wordItem == null) {
            throw CategoryDoesNotExistException(category, categoryToWordItems.keys)
        } else {
            return wordItem.random()
        }
    }

    companion object {
        private const val PATH_TO_WORDS = "./hangman/src/main/resources/words/words.json"
        private const val TEST_PATH_TO_WORDS = "./src/main/resources/words/words.json"
        private const val JAR_PATH_TO_WORDS = "/words/words.json"
    }
}
