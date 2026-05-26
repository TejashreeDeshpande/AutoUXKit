package com.example.autouxkit.features.settings

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.autouxkit.autoux_sdk.components.AutoUxCard
import com.example.autouxkit.autoux_sdk.components.AutoUxTopBar
import com.example.autouxkit.autoux_sdk.model.DisplayType
import com.example.autouxkit.autoux_sdk.model.VehicleUxMode
import com.example.autouxkit.autoux_sdk.theme.AutoUxTheme
import com.example.autouxkit.autoux_sdk.theme.AutoUxTokens

@Composable
fun SettingsScreen() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(AutoUxTokens.ScreenPadding)
            .verticalScroll(rememberScrollState()),
        verticalArrangement = Arrangement.spacedBy(AutoUxTokens.LargeSpacing),
    ) {
        AutoUxTopBar(title = "Settings")

        SettingsGroup(title = "Connectivity") {
            SettingsItem("Bluetooth", "Connected to Pixel 7")
            SettingsItem("Wi-Fi", "Connected to Vehicle_Hotspot")
        }

        SettingsGroup(title = "Vehicle") {
            SettingsItem("Display Brightness", "80%")
            SettingsItem("Units", "Imperial (MPH, °F)")
        }

        SettingsGroup(title = "About") {
            SettingsItem("Software Version", "v2.4.0-stable")
            SettingsItem("System Update", "Up to date")
        }
    }
}

@Composable
private fun SettingsGroup(
    title: String,
    content: @Composable ColumnScope.() -> Unit
) {
    Column(verticalArrangement = Arrangement.spacedBy(AutoUxTokens.MediumSpacing)) {
        Text(
            text = title,
            style = MaterialTheme.typography.titleMedium,
            color = MaterialTheme.colorScheme.primary
        )
        AutoUxCard(modifier = Modifier.fillMaxWidth()) {
            Column(verticalArrangement = Arrangement.spacedBy(AutoUxTokens.MediumSpacing)) {
                content()
            }
        }
    }
}

@Composable
private fun SettingsItem(
    title: String,
    subtitle: String
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Column {
            Text(text = title, style = MaterialTheme.typography.bodyLarge)
            Text(
                text = subtitle,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
            )
        }
    }
}

@Preview(showBackground = true, widthDp = 800, heightDp = 480)
@Composable
fun SettingsScreenPreview() {
    AutoUxTheme(
        vehicleUxMode = VehicleUxMode.Parked,
        displayType = DisplayType.Center
    ) {
        Surface(color = MaterialTheme.colorScheme.background) {
            SettingsScreen()
        }
    }
}
