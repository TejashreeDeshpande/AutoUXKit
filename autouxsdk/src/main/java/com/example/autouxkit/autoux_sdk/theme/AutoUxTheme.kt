package com.example.autouxkit.autoux_sdk.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import com.example.autouxkit.autoux_sdk.model.DisplayType
import com.example.autouxkit.autoux_sdk.model.VehicleUxMode

private val AutoUxColorScheme = darkColorScheme(
    primary = AutoUxColors.Primary,
    secondary = AutoUxColors.Secondary,
    background = AutoUxColors.Background,
    surface = AutoUxColors.Surface,
    surfaceVariant = AutoUxColors.SurfaceHigh,
    onPrimary = AutoUxColors.Background,
    onBackground = AutoUxColors.TextPrimary,
    onSurface = AutoUxColors.TextPrimary,
    onSurfaceVariant = AutoUxColors.TextSecondary
)

@Composable
fun AutoUxTheme(
    vehicleUxMode: VehicleUxMode,
    displayType: DisplayType,
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = AutoUxColorScheme,
        typography = AutoUxTypography,
        content = content
    )
}