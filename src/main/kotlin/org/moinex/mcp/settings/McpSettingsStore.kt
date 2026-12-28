/*
 * Filename: McpSettingsStore.kt
 * Created on: December 28, 2026
 * Author: Lucas Araújo <araujolucas@dcc.ufmg.br>
 */

package org.moinex.mcp.settings

import org.moinex.common.constant.Files.MOINEX_DATA_DIR
import org.slf4j.LoggerFactory
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.stereotype.Component
import java.nio.file.Files
import java.nio.file.Path
import java.nio.file.StandardCopyOption
import java.nio.file.attribute.PosixFilePermissions
import java.security.SecureRandom
import java.util.Base64
import java.util.Properties

data class McpConfig(
    val enabled: Boolean,
    val readOnly: Boolean,
    val port: Int,
    val token: String,
)

/**
 * The MCP server settings, kept in a file of this computer that only its user can read. The token never goes to the
 * database, to the preferences or to the log.
 */
@Component
class McpSettingsStore(
    private val file: Path,
) {
    @Autowired
    constructor() : this(Path.of(MOINEX_DATA_DIR, FILE_NAME))

    companion object {
        const val FILE_NAME = "mcp.properties"
        const val DEFAULT_PORT = 47655
        private const val TOKEN_BYTES = 32
        private const val KEY_ENABLED = "enabled"
        private const val KEY_READ_ONLY = "readOnly"
        private const val KEY_PORT = "port"
        private const val KEY_TOKEN = "token"
        private val logger = LoggerFactory.getLogger(McpSettingsStore::class.java)
    }

    private val random = SecureRandom()

    /** The stored settings; a missing file means disabled and read-only, and a token is created on first use. */
    @Synchronized
    fun load(): McpConfig {
        val properties = Properties()
        if (Files.exists(file)) {
            Files.newBufferedReader(file).use { properties.load(it) }
        }
        val config =
            McpConfig(
                enabled = properties.getProperty(KEY_ENABLED).toBoolean(),
                readOnly = properties.getProperty(KEY_READ_ONLY)?.toBoolean() ?: true,
                port = properties.getProperty(KEY_PORT)?.toIntOrNull()?.takeIf { it in 0..65535 } ?: DEFAULT_PORT,
                token = properties.getProperty(KEY_TOKEN).orEmpty(),
            )
        return if (config.token.isBlank()) config.copy(token = newToken()).also(::save) else config
    }

    @Synchronized
    fun save(config: McpConfig) {
        val properties =
            Properties().apply {
                setProperty(KEY_ENABLED, config.enabled.toString())
                setProperty(KEY_READ_ONLY, config.readOnly.toString())
                setProperty(KEY_PORT, config.port.toString())
                setProperty(KEY_TOKEN, config.token)
            }
        Files.createDirectories(file.parent)
        val temporary = createPrivateTempFile()
        Files.newBufferedWriter(temporary).use { properties.store(it, "MOINEX MCP server") }
        Files.move(temporary, file, StandardCopyOption.REPLACE_EXISTING, StandardCopyOption.ATOMIC_MOVE)
    }

    @Synchronized
    fun regenerateToken(): McpConfig = load().copy(token = newToken()).also(::save)

    private fun createPrivateTempFile(): Path =
        runCatching {
            Files.createTempFile(
                file.parent,
                "mcp",
                ".tmp",
                PosixFilePermissions.asFileAttribute(PosixFilePermissions.fromString("rw-------")),
            )
        }.getOrElse { error ->
            if (error !is UnsupportedOperationException) throw error
            logger.debug("File system without POSIX permissions; relying on the user profile folder")
            Files.createTempFile(file.parent, "mcp", ".tmp")
        }

    private fun newToken(): String {
        val bytes = ByteArray(TOKEN_BYTES)
        random.nextBytes(bytes)
        return Base64.getUrlEncoder().withoutPadding().encodeToString(bytes)
    }
}
