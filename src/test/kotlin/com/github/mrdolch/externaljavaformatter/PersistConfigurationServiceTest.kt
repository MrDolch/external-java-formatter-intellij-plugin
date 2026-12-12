package com.github.mrdolch.externaljavaformatter

import java.nio.file.Files
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Rule
import org.junit.Test
import org.junit.rules.TemporaryFolder

class PersistConfigurationServiceTest {

    @JvmField
    @Rule
    val temporaryFolder = TemporaryFolder()

    private val configuration = PersistConfigurationService.Configuration

    @Test
    fun migratesLegacyClassPathWhenJarIsNoLongerBundled() {
        assertEquals(
            configuration.DEFAULT_CLASS_PATH,
            configuration.migrateClassPath(
                "configurable-google-java-format-2025.21.2-all-deps.jar",
                temporaryFolder.root.path
            )
        )
    }

    @Test
    fun keepsLegacyClassPathWhenJarStillExistsInWorkingDir() {
        val legacy = "configurable-google-java-format-2024.21.1-all-deps.jar"
        Files.createFile(temporaryFolder.root.toPath().resolve(legacy))
        assertEquals(legacy, configuration.migrateClassPath(legacy, temporaryFolder.root.path))
    }

    @Test
    fun migratesEveryLegacyDefault() {
        configuration.LEGACY_CLASS_PATHS.forEach { legacy ->
            assertEquals(
                configuration.DEFAULT_CLASS_PATH,
                configuration.migrateClassPath(legacy, temporaryFolder.root.path)
            )
        }
    }

    @Test
    fun keepsCurrentDefault() {
        assertEquals(
            configuration.DEFAULT_CLASS_PATH,
            configuration.migrateClassPath(configuration.DEFAULT_CLASS_PATH, temporaryFolder.root.path)
        )
    }

    @Test
    fun keepsCustomClassPath() {
        assertEquals(
            "my-formatter-1.0.jar",
            configuration.migrateClassPath("my-formatter-1.0.jar", temporaryFolder.root.path)
        )
    }

    @Test
    fun keepsNullClassPath() {
        assertNull(configuration.migrateClassPath(null, temporaryFolder.root.path))
    }

    @Test
    fun migratesLegacyClassPathWhenWorkingDirIsMissing() {
        assertEquals(
            configuration.DEFAULT_CLASS_PATH,
            configuration.migrateClassPath("configurable-google-java-format-2025.21.2-all-deps.jar", null)
        )
    }

    @Test
    fun migratesLegacyClassPathWithSurroundingWhitespace() {
        assertEquals(
            configuration.DEFAULT_CLASS_PATH,
            configuration.migrateClassPath(
                " configurable-google-java-format-2025.21.2-all-deps.jar ",
                temporaryFolder.root.path
            )
        )
    }
}
