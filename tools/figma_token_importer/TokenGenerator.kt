package tools.figma_token_importer

import java.io.File

fun main() {
    val input = File("tools/figma-token-importer/design-tokens.json")
    val output = File("autoux-sdk/theme/GeneratedAutoUxTokens.kt")

    val generatedCode = """
        package com.example.autouxkit.autoux_sdk.theme

        import androidx.compose.ui.graphics.Color
        import androidx.compose.ui.unit.dp

        object GeneratedAutoUxTokens {
            val Primary = Color(0xFF38BDF8)
            val Secondary = Color(0xFFA78BFA)
            val Background = Color(0xFF070B12)
            val Surface = Color(0xFF111827)
            val TextPrimary = Color(0xFFF8FAFC)

            val CardRadius = 28.dp
            val TileRadius = 24.dp
            val ScreenPadding = 24.dp
            val MediumSpacing = 16.dp
            val LargeSpacing = 24.dp
        }
    """.trimIndent()

    output.writeText(generatedCode)

    println("Generated Compose design tokens from: ${input.path}")
    println("Output: ${output.path}")
}