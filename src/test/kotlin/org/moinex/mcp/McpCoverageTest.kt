/*
 * Filename: McpCoverageTest.kt
 * Created on: December 28, 2026
 * Author: Lucas Araújo <araujolucas@dcc.ufmg.br>
 */

package org.moinex.mcp

import io.kotest.assertions.withClue
import io.kotest.core.spec.style.BehaviorSpec
import io.kotest.matchers.collections.shouldBeEmpty
import io.mockk.every
import io.mockk.mockk
import io.mockk.mockkObject
import io.mockk.unmockkObject
import kotlinx.coroutines.Job
import org.moinex.common.util.FxUtils
import org.springframework.context.annotation.ClassPathScanningCandidateComponentProvider
import org.springframework.core.type.filter.AnnotationTypeFilter
import org.springframework.stereotype.Service
import kotlin.reflect.KVisibility
import kotlin.reflect.full.declaredMemberFunctions

/**
 * Keeps the server covering the whole app: every public function of every service is reached by a tool or listed in
 * [McpCoverageExclusions] with the reason it is not.
 */
class McpCoverageTest :
    BehaviorSpec({
        lateinit var app: McpTestApp

        beforeSpec {
            mockkObject(FxUtils)
            every { FxUtils.launchOnFxThread(any()) } returns mockk<Job>(relaxed = true)
            app = McpTestApp()
        }

        afterSpec {
            app.close()
            unmockkObject(FxUtils)
        }

        fun serviceFunctions(): Set<String> {
            val scanner = ClassPathScanningCandidateComponentProvider(false)
            scanner.addIncludeFilter(AnnotationTypeFilter(Service::class.java))
            return scanner
                .findCandidateComponents("org.moinex")
                .map { Class.forName(it.beanClassName).kotlin }
                .filterNot { it.java.name.contains("Test") || it.java.name.contains("Fake") }
                .flatMap { service ->
                    service.declaredMemberFunctions
                        .filter { it.visibility == KVisibility.PUBLIC }
                        .map { "${service.simpleName}.${it.name}" }
                }.toSortedSet()
        }

        Given("the services of the app and the tools of the server") {
            When("their functions are compared") {
                val functions = serviceFunctions()
                val covered =
                    app
                        .get<McpToolRegistry>()
                        .all()
                        .flatMap { it.covers }
                        .toSet()
                val excluded = McpCoverageExclusions.all

                fun isExcluded(function: String) = function in excluded || function.substringBefore('.') in excluded

                Then("every function has a tool or a reason") {
                    val missing = functions.filterNot { it in covered || isExcluded(it) }

                    withClue("Give each a tool or add it to McpCoverageExclusions:\n${missing.joinToString("\n")}") {
                        missing.shouldBeEmpty()
                    }
                }

                Then("tools and exclusions name only functions that exist") {
                    val names = functions + functions.map { it.substringBefore('.') }

                    covered.filterNot { it in functions }.shouldBeEmpty()
                    excluded.keys.filterNot { it in names }.shouldBeEmpty()
                }

                Then("nothing is both covered and excluded") {
                    covered.filter(::isExcluded).shouldBeEmpty()
                }
            }
        }
    })
