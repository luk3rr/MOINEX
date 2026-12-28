/*
 * Filename: McpSettingsController.kt
 * Created on: December 28, 2026
 * Author: Lucas Araújo <araujolucas@dcc.ufmg.br>
 */

package org.moinex.ui.main

import javafx.fxml.FXML
import javafx.scene.control.Button
import javafx.scene.control.CheckBox
import javafx.scene.control.Label
import javafx.scene.control.PasswordField
import javafx.scene.control.TextField
import javafx.scene.input.Clipboard
import javafx.scene.input.ClipboardContent
import org.moinex.common.constant.Files
import org.moinex.common.constant.TranslationKeys
import org.moinex.common.util.WindowUtils
import org.moinex.mcp.McpServerManager
import org.moinex.service.PreferencesService
import org.moinex.ui.dialog.McpCallsController
import org.springframework.context.ConfigurableApplicationContext
import org.springframework.context.annotation.Scope
import org.springframework.stereotype.Controller
import java.text.MessageFormat

/** The card of the settings screen that turns the MCP server on and hands out its address and token. */
@Controller
@Scope("prototype")
class McpSettingsController(
    private val serverManager: McpServerManager,
    private val preferencesService: PreferencesService,
    private val springContext: ConfigurableApplicationContext,
) {
    @FXML
    private lateinit var enabledCheckBox: CheckBox

    @FXML
    private lateinit var readOnlyCheckBox: CheckBox

    @FXML
    private lateinit var statusLabel: Label

    @FXML
    private lateinit var addressField: TextField

    @FXML
    private lateinit var tokenMaskedField: PasswordField

    @FXML
    private lateinit var tokenPlainField: TextField

    @FXML
    private lateinit var showTokenButton: Button

    @FXML
    fun initialize() {
        val config = serverManager.config()
        enabledCheckBox.isSelected = config.enabled
        readOnlyCheckBox.isSelected = config.readOnly
        enabledCheckBox.selectedProperty().addListener { _, _, selected ->
            serverManager.setEnabled(selected)
            refresh()
        }
        readOnlyCheckBox.selectedProperty().addListener { _, _, selected -> serverManager.setReadOnly(selected) }
        refresh()
    }

    private fun refresh() {
        val status = serverManager.status()
        statusLabel.text =
            when {
                status.error != null ->
                    MessageFormat.format(
                        preferencesService.translate(TranslationKeys.SETTINGS_MCP_FAILED),
                        status.error,
                    )
                status.running -> "● " + preferencesService.translate(TranslationKeys.SETTINGS_MCP_RUNNING)
                else -> "○ " + preferencesService.translate(TranslationKeys.SETTINGS_MCP_STOPPED)
            }
        statusLabel.style =
            "-fx-text-fill: " +
            when {
                status.error != null -> "theme-negative;"
                status.running -> "theme-positive;"
                else -> "theme-text-secondary;"
            }
        addressField.text = status.url
        val token = serverManager.config().token
        tokenMaskedField.text = token
        tokenPlainField.text = token
    }

    @FXML
    fun handleToggleToken() {
        val show = !tokenPlainField.isVisible
        tokenPlainField.isVisible = show
        tokenMaskedField.isVisible = !show
        showTokenButton.text =
            preferencesService.translate(
                if (show) TranslationKeys.SETTINGS_MCP_HIDE else TranslationKeys.SETTINGS_MCP_SHOW,
            )
    }

    @FXML
    fun handleCopyAddress() = copy(addressField.text)

    @FXML
    fun handleCopyToken() = copy(serverManager.config().token)

    @FXML
    fun handleCopyCommand() =
        copy(
            "claude mcp add --transport http moinex ${serverManager.status().url} " +
                "--header \"Authorization: Bearer ${serverManager.config().token}\"",
        )

    @FXML
    fun handleRegenerateToken() {
        val confirmed =
            WindowUtils.showConfirmationDialog(
                preferencesService.translate(TranslationKeys.SETTINGS_MCP_TITLE),
                preferencesService.translate(TranslationKeys.SETTINGS_MCP_REGENERATE_CONFIRM),
                preferencesService.bundle,
            )
        if (!confirmed) return
        serverManager.regenerateToken()
        refresh()
    }

    @FXML
    fun handleShowCalls() {
        WindowUtils.openModalWindow<McpCallsController>(
            Files.MCP_CALLS_FXML,
            preferencesService.translate(TranslationKeys.MCP_CALLS_TITLE),
            springContext,
            {},
        )
    }

    private fun copy(text: String) {
        Clipboard.getSystemClipboard().setContent(ClipboardContent().apply { putString(text) })
        WindowUtils.showSuccessDialog(
            preferencesService.translate(TranslationKeys.SETTINGS_MCP_TITLE),
            preferencesService.translate(TranslationKeys.SETTINGS_MCP_COPIED),
        )
    }
}
