/*
 * Filename: McpCallsController.kt
 * Created on: December 28, 2026
 * Author: Lucas Araújo <araujolucas@dcc.ufmg.br>
 */

package org.moinex.ui.dialog

import javafx.beans.property.SimpleStringProperty
import javafx.fxml.FXML
import javafx.scene.control.TableColumn
import javafx.scene.control.TableView
import javafx.scene.control.TextArea
import org.moinex.common.constant.TranslationKeys
import org.moinex.common.ui.closeDialog
import org.moinex.common.util.WindowUtils
import org.moinex.model.mcp.McpCall
import org.moinex.model.mcp.McpCallOutcome
import org.moinex.service.PreferencesService
import org.moinex.service.mcp.McpAuditService
import org.springframework.context.annotation.Scope
import org.springframework.stereotype.Controller
import java.time.format.DateTimeFormatter
import java.time.format.FormatStyle

/** What the MCP clients asked for, newest first. */
@Controller
@Scope("prototype")
class McpCallsController(
    private val auditService: McpAuditService,
    private val preferencesService: PreferencesService,
) {
    private companion object {
        const val SHOWN_CALLS = 500
    }

    @FXML
    private lateinit var callsTable: TableView<McpCall>

    @FXML
    private lateinit var whenColumn: TableColumn<McpCall, String>

    @FXML
    private lateinit var toolColumn: TableColumn<McpCall, String>

    @FXML
    private lateinit var outcomeColumn: TableColumn<McpCall, String>

    @FXML
    private lateinit var detailColumn: TableColumn<McpCall, String>

    @FXML
    private lateinit var detailArea: TextArea

    @FXML
    fun initialize() {
        val formatter =
            DateTimeFormatter
                .ofLocalizedDateTime(FormatStyle.SHORT, FormatStyle.MEDIUM)
                .withLocale(preferencesService.locale)
        whenColumn.setCellValueFactory { SimpleStringProperty(it.value.createdAt.format(formatter)) }
        toolColumn.setCellValueFactory { SimpleStringProperty(it.value.tool) }
        outcomeColumn.setCellValueFactory { SimpleStringProperty(outcomeText(it.value.outcome)) }
        detailColumn.setCellValueFactory { SimpleStringProperty(detail(it.value)) }
        callsTable.selectionModel.selectedItemProperty().addListener { _, _, call ->
            detailArea.text = call?.let(::detail).orEmpty()
        }
        load()
    }

    private fun load() {
        callsTable.items.setAll(auditService.recent(SHOWN_CALLS))
    }

    private fun detail(call: McpCall) = listOfNotNull(call.message, call.changesJson).joinToString("\n")

    private fun outcomeText(outcome: McpCallOutcome) =
        preferencesService.translate(
            when (outcome) {
                McpCallOutcome.OK -> TranslationKeys.MCP_CALLS_OUTCOME_OK
                McpCallOutcome.ERROR -> TranslationKeys.MCP_CALLS_OUTCOME_ERROR
                McpCallOutcome.REFUSED -> TranslationKeys.MCP_CALLS_OUTCOME_REFUSED
            },
        )

    @FXML
    fun handleClose() = callsTable.closeDialog()

    @FXML
    fun handleClear() {
        val confirmed =
            WindowUtils.showConfirmationDialog(
                preferencesService.translate(TranslationKeys.MCP_CALLS_TITLE),
                preferencesService.translate(TranslationKeys.MCP_CALLS_CLEAR_CONFIRM),
                preferencesService.bundle,
                danger = true,
            )
        if (!confirmed) return
        auditService.clear()
        load()
        detailArea.clear()
    }
}
