/*
 * Filename: McpSettingsStoreTest.kt
 * Created on: December 28, 2026
 * Author: Lucas Araújo <araujolucas@dcc.ufmg.br>
 */

package org.moinex.mcp

import io.kotest.core.spec.style.BehaviorSpec
import io.kotest.matchers.shouldBe
import io.kotest.matchers.shouldNotBe
import org.moinex.mcp.settings.McpSettingsStore
import java.nio.file.Files
import java.nio.file.attribute.PosixFilePermissions

class McpSettingsStoreTest :
    BehaviorSpec({
        Given("a computer where the server was never configured") {
            val directory = Files.createTempDirectory("moinex-mcp-store")
            val file = directory.resolve(McpSettingsStore.FILE_NAME)
            val store = McpSettingsStore(file)
            val first = store.load()

            Then("it starts disabled, read-only, with a long random token") {
                first.enabled shouldBe false
                first.readOnly shouldBe true
                first.port shouldBe McpSettingsStore.DEFAULT_PORT
                first.token.length shouldBe 43
            }

            Then("the file can only be read by its user") {
                PosixFilePermissions.toString(Files.getPosixFilePermissions(file)) shouldBe "rw-------"
            }

            When("the settings are saved and read again") {
                store.save(first.copy(enabled = true, readOnly = false))

                Then("they are the same") {
                    McpSettingsStore(file).load() shouldBe first.copy(enabled = true, readOnly = false)
                }
            }

            When("another token is generated") {
                val regenerated = store.regenerateToken()

                Then("the old one is gone") {
                    regenerated.token shouldNotBe first.token
                    McpSettingsStore(file).load().token shouldBe regenerated.token
                }
            }
        }
    })
