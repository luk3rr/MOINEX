/*
 * Filename: DataExchangeTools.kt
 * Created on: December 28, 2026
 * Author: Lucas Araújo <araujolucas@dcc.ufmg.br>
 */

package org.moinex.mcp.tools

import kotlinx.coroutines.runBlocking
import org.moinex.dataexchange.export.ExportService
import org.moinex.dataexchange.imports.ImportExecutor
import org.moinex.dataexchange.imports.ImportPlan
import org.moinex.dataexchange.imports.ImportPlanner
import org.moinex.dataexchange.spec.EntityCatalog
import org.moinex.dataexchange.tabular.ExportFormat
import org.springframework.stereotype.Component
import java.nio.file.Files
import java.nio.file.Path

/** Export and import of the user's data, the same files as Settings > Data. */
@Component
class DataExchangeTools(
    private val exportService: ExportService,
    private val importPlanner: ImportPlanner,
    private val importExecutor: ImportExecutor,
    private val catalog: EntityCatalog,
) : McpToolProvider {
    override fun tools() = listOf(listExportable(), exportData(), planImport(), applyImport())

    private fun listExportable() =
        McpTool(
            name = "list_exportable_data",
            description = "The kinds of data that can be exported and imported, with how many records each has.",
            inputSchema = schema(),
            covers = listOf("ExportService.counts"),
        ) {
            val counts = exportService.counts()
            mapOf(
                "items" to
                    catalog.ordered().map {
                        mapOf("id" to it.id, "group" to it.group, "records" to counts[it.id])
                    },
            )
        }

    private fun exportData() =
        McpTool(
            name = "export_data",
            description =
                "Writes the user's data to a new file on this computer, as XLSX or a zip of CSVs. It never " +
                    "overwrites an existing file.",
            inputSchema =
                schema {
                    string("path", "Absolute path of the file to create.", required = true)
                    enum<ExportFormat>("format", "Default XLSX.")
                    strings("entities", "Ids from list_exportable_data, default all.")
                },
            writes = true,
            transactional = false,
            covers = listOf("ExportService.export"),
        ) { args ->
            val target = absolutePath(args)
            require(!Files.exists(target)) { "$target already exists; choose a new file" }
            val known = catalog.ordered().map { it.id }
            val selection = args.strings("entities") ?: known
            val unknown = selection - known.toSet()
            require(unknown.isEmpty()) { "Unknown entities: ${unknown.joinToString()}" }
            val result =
                runBlocking {
                    exportService.export(
                        selection.toSet(),
                        args.enum<ExportFormat>("format") ?: ExportFormat.XLSX,
                        target,
                    )
                }
            mapOf("path" to target.toString(), "records" to result.rows)
        }

    private fun planImport() =
        McpTool(
            name = "plan_import",
            description =
                "Reads an export file and says what importing it would add, what is already there and what is " +
                    "wrong. Saves nothing.",
            inputSchema = schema { string("path", "Absolute path of the file.", required = true) },
            transactional = false,
            covers = listOf("ImportPlanner.plan"),
        ) { args -> view(plan(args)) }

    private fun applyImport() =
        McpTool(
            name = "apply_import",
            description =
                "Imports a file: adds the records that do not exist yet, all or nothing. Check it with plan_import " +
                    "first.",
            inputSchema = schema { string("path", "Absolute path of the file.", required = true) },
            writes = true,
            destructive = true,
            transactional = false,
            covers = listOf("ImportExecutor.execute"),
            preview = { args -> view(plan(args)) },
        ) { args ->
            val result = importExecutor.execute(plan(args))
            mapOf("added" to result.added, "ignored" to result.ignored)
        }

    private fun plan(args: McpArgs): ImportPlan {
        val file = absolutePath(args)
        require(Files.isRegularFile(file)) { "There is no file at $file" }
        return runBlocking { importPlanner.plan(file) }
    }

    private fun absolutePath(args: McpArgs): Path {
        val path = Path.of(args.requiredString("path"))
        require(path.isAbsolute) { "path must be absolute" }
        return path.normalize()
    }

    private fun view(plan: ImportPlan) =
        mapOf(
            "hasErrors" to plan.hasErrors,
            "totalToAdd" to plan.totalToAdd,
            "entities" to
                plan.entities.map {
                    mapOf(
                        "id" to it.id,
                        "total" to it.total,
                        "toAdd" to it.toAdd,
                        "duplicates" to it.duplicates,
                        "errors" to it.errors,
                        "warnings" to it.warnings,
                    )
                },
            "problems" to
                (plan.fileProblems + plan.entities.flatMap { it.problems }).take(MAX_PROBLEMS).map {
                    mapOf(
                        "entity" to it.entity,
                        "row" to it.row,
                        "column" to it.column,
                        "code" to it.code,
                        "severity" to it.severity.name,
                        "message" to it.message,
                    )
                },
        )

    private companion object {
        const val MAX_PROBLEMS = 50
    }
}
