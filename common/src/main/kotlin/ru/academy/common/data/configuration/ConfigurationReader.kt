package ru.academy.common.data.configuration

import com.google.gson.Gson
import java.io.File
import java.io.FileNotFoundException
import ru.academy.common.domain.exception.ConfigNotFoundException
import ru.academy.common.domain.model.Configuration

class ConfigurationReader(
    private val gson: Gson
) {
    fun readConfiguration(): Configuration {
        val json = try {
            File(PATH_TO_CONFIGURATION).readText()
        } catch (_: Exception) {
            try {
                File(TEST_PATH_TO_CONFIGURATION).readText()
            } catch (_: Exception) {
                try {
                    File(JAR_PATH_TO_CONFIGURATION).readText()
                } catch (_: FileNotFoundException) {
                    throw ConfigNotFoundException(
                        gson.toJson(
                            Configuration(
                                maxAttempts = 11,
                                category = "программирование"
                            ),
                            Configuration::class.java
                        )
                    )
                }
            }
        }
        return gson.fromJson(json, Configuration::class.java)
    }

    companion object {
        private const val PATH_TO_CONFIGURATION = "./hangman/src/main/resources/configuration/config.json"
        private const val TEST_PATH_TO_CONFIGURATION = "./src/main/resources/configuration/config.json"
        private const val JAR_PATH_TO_CONFIGURATION = "./config.json"
    }
}
