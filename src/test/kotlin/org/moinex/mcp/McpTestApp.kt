/*
 * Filename: McpTestApp.kt
 * Created on: December 28, 2026
 * Author: Lucas Araújo <araujolucas@dcc.ufmg.br>
 */

package org.moinex.mcp

import io.mockk.every
import io.mockk.mockk
import org.moinex.common.util.UIUtils
import org.moinex.config.AiPromptProperties
import org.moinex.config.FlywayConfig
import org.moinex.mcp.settings.McpSettingsStore
import org.moinex.service.PreferencesService
import org.moinex.service.ThemeService
import org.springframework.boot.WebApplicationType
import org.springframework.boot.autoconfigure.EnableAutoConfiguration
import org.springframework.boot.builder.SpringApplicationBuilder
import org.springframework.boot.context.properties.EnableConfigurationProperties
import org.springframework.boot.persistence.autoconfigure.EntityScan
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.ComponentScan
import org.springframework.context.annotation.Configuration
import org.springframework.context.annotation.FilterType
import org.springframework.context.annotation.Import
import org.springframework.data.jpa.repository.config.EnableJpaRepositories
import java.nio.file.Files
import java.nio.file.Path
import java.time.Clock

/**
 * The services and the MCP server of the app over a throwaway SQLite database built by the real migrations. The
 * preferences and the settings file are replaced, so nothing of the user's computer is read or written.
 */
@Configuration
@EnableAutoConfiguration
@EntityScan(basePackages = ["org.moinex.model"])
@EnableJpaRepositories(basePackages = ["org.moinex.repository"])
@ComponentScan(
    basePackages = [
        "org.moinex.service",
        "org.moinex.mcp",
        "org.moinex.ai",
        "org.moinex.common",
        "org.moinex.config",
        "org.moinex.dataexchange",
    ],
    excludeFilters = [
        ComponentScan.Filter(
            type = FilterType.ASSIGNABLE_TYPE,
            classes = [PreferencesService::class, ThemeService::class, McpSettingsStore::class],
        ),
        ComponentScan.Filter(
            type = FilterType.REGEX,
            pattern = [
                ".*Test.*",
                ".*Fake.*",
                "org\\.moinex\\.config\\.AppConfig",
                "org\\.moinex\\.dataexchange\\.ui\\..*",
            ],
        ),
    ],
)
@Import(FlywayConfig::class)
@EnableConfigurationProperties(AiPromptProperties::class)
class McpTestConfig {
    @Bean
    fun clock(): Clock = Clock.systemDefaultZone()

    @Bean
    fun preferencesService(): PreferencesService =
        mockk<PreferencesService>(relaxed = true).also { preferences ->
            every { preferences.translate(any()) } answers { firstArg<String?>().orEmpty() }
            UIUtils(preferences)
        }

    @Bean
    fun mcpSettingsStore(): McpSettingsStore =
        McpSettingsStore(Files.createTempDirectory("moinex-mcp-settings").resolve(McpSettingsStore.FILE_NAME))
}

class McpTestApp : AutoCloseable {
    private val directory: Path = Files.createTempDirectory("moinex-mcp-test")

    val context =
        SpringApplicationBuilder(McpTestConfig::class.java)
            .web(WebApplicationType.NONE)
            .run("--moinex.db.path=${directory.resolve("moinex.db")}")

    inline fun <reified T : Any> get(): T = context.getBean(T::class.java)

    /** Calls a tool as the server would, with the arguments written as JSON. */
    fun call(
        tool: String,
        arguments: String = "{}",
        readOnly: Boolean = true,
    ): McpCallResult =
        get<McpCallExecutor>().execute(
            requireNotNull(get<McpToolRegistry>().find(tool)) { "Unknown tool $tool" },
            McpJson.mapper.readTree(arguments),
            readOnly,
        )

    override fun close() {
        context.close()
        directory.toFile().deleteRecursively()
    }
}
