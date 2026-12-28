/*
 * Filename: McpCallRepository.kt
 * Created on: December 28, 2026
 * Author: Lucas Araújo <araujolucas@dcc.ufmg.br>
 */

package org.moinex.repository.mcp

import org.moinex.model.mcp.McpCall
import org.springframework.data.domain.Pageable
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.data.jpa.repository.Modifying
import org.springframework.data.jpa.repository.Query
import org.springframework.data.repository.query.Param

interface McpCallRepository : JpaRepository<McpCall, Int> {
    fun findAllByOrderByIdDesc(pageable: Pageable): List<McpCall>

    /** Dates are stored as ISO text, so comparing the text compares the moments. */
    @Modifying
    @Query(value = "DELETE FROM mcp_call WHERE created_at < :limit", nativeQuery = true)
    fun deleteCreatedBefore(
        @Param("limit") limit: String,
    ): Int
}
