package data.repository

import com.google.gson.Gson
import domain.exception.ConfigNotFoundException
import domain.model.Configuration
import java.io.File
import java.io.FileNotFoundException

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
