package com.github.mrdolch.externaljavaformatter

import com.intellij.openapi.application.PathManager
import com.intellij.openapi.components.PersistentStateComponent
import com.intellij.openapi.components.Service
import com.intellij.openapi.components.State
import com.intellij.openapi.components.Storage
import java.nio.file.Files
import java.nio.file.Path

@Service(Service.Level.PROJECT)
@State(name = "ExternalJavaFormatterSettings", storages = [Storage("external-java-formatter.xml")])
class PersistConfigurationService : PersistentStateComponent<PersistConfigurationService.Configuration> {
    private var configuration = Configuration()
    override fun getState(): Configuration = configuration
    override fun loadState(configuration: Configuration) {
        configuration.migrateLegacyClassPath()
        this.configuration = configuration
    }

    class Configuration {
        var enabled: Boolean? = false
        var useStandardIn: Boolean? = true
        var classPath: String? = DEFAULT_CLASS_PATH
        var mainClass: String? = "com.google.googlejavaformat.java.Main"
        var arguments: String? = "--max-line-length=120 --assume-filename {} -"
        var workingDir: String? = Path.of(
            PathManager.getPluginsPath(), "external-java-formatter-intellij-plugin", "lib"
        ).toString()
        var vmOptions: String? = """
            --add-exports=jdk.compiler/com.sun.tools.javac.api=ALL-UNNAMED
            --add-exports=jdk.compiler/com.sun.tools.javac.code=ALL-UNNAMED
            --add-exports=jdk.compiler/com.sun.tools.javac.file=ALL-UNNAMED
            --add-exports=jdk.compiler/com.sun.tools.javac.parser=ALL-UNNAMED
            --add-exports=jdk.compiler/com.sun.tools.javac.tree=ALL-UNNAMED
            --add-exports=jdk.compiler/com.sun.tools.javac.util=ALL-UNNAMED
        """.trimIndent()
        var testCode: String? = """
            package tech.dolch.formatting;
            
            import static java.util.function.Function.identity;
            import static java.util.stream.Collectors.toUnmodifiableMap;
            
            import java.util.Arrays;
            import java.util.Map;
            
            public class TestFormatting {
            
              private static final int[] INTS = {0, 2, 3};
            
              private enum State {
                READY,
                PROGRESSING,
                DONE
              }
            
              public int[] topKFrequent(final int[] nums, int k) {
                return Arrays.stream(nums).boxed().collect(toUnmodifiableMap(identity(), v -> 1, Integer::sum)).entrySet().stream()
                    .sorted(Map.Entry.<Integer, Integer>comparingByValue().reversed())
                    .mapToInt(Map.Entry::getKey)
                    .limit(k)
                    .toArray();
              }
            }
    """.trimIndent()

        // Formatter jar names changed between plugin versions; migrate persisted defaults of
        // older plugin versions to the currently bundled jar so formatting keeps working.
        internal fun migrateLegacyClassPath() {
            classPath = migrateClassPath(classPath, workingDir)
        }

        companion object {
            internal const val DEFAULT_CLASS_PATH = "configurable-java-format-2026.21.1-all-deps.jar"

            // Default class paths bundled by older plugin versions, oldest first.
            internal val LEGACY_CLASS_PATHS = setOf(
                "google-java-format-1.15.0-all-deps.jar",
                "swiss-google-java-format-1.15.0-all-deps.jar",
                "configurable-google-java-format-1.15.0-all-deps.jar",
                "configurable-google-java-format-1.15.0.1-all-deps.jar",
                "configurable-google-java-format-2024.21.0-all-deps.jar",
                "configurable-google-java-format-all-deps.jar",
                "configurable-google-java-format-2024.21.1-all-deps.jar",
                "configurable-google-java-format-2025.21.2-all-deps.jar",
            )

            internal fun migrateClassPath(configured: String?, workingDir: String?): String? {
                val name = configured?.trim() ?: return configured
                if (name !in LEGACY_CLASS_PATHS) return configured
                val directory = workingDir?.let { runCatching { Path.of(it) }.getOrNull() } ?: return DEFAULT_CLASS_PATH
                return if (Files.exists(directory.resolve(name))) configured else DEFAULT_CLASS_PATH
            }
        }
    }
}