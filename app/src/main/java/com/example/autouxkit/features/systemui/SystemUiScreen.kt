package com.example.autouxkit.features.systemui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.autouxkit.autoux_sdk.components.AutoUxTile
import com.example.autouxkit.autoux_sdk.components.AutoUxTopBar
import com.example.autouxkit.autoux_sdk.model.DisplayType
import com.example.autouxkit.autoux_sdk.model.VehicleUxMode
import com.example.autouxkit.autoux_sdk.theme.AutoUxTheme
import com.example.autouxkit.autoux_sdk.theme.AutoUxTokens

@Composable
fun SystemUiScreen() {
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(AutoUxTokens.ScreenPadding),
        verticalArrangement = Arrangement.spacedBy(AutoUxTokens.LargeSpacing)
    ) {
        item {
            AutoUxTopBar(title = "System UI")
        }

        item {
            AutoUxTile(
                title = "Climate Control",
                subtitle = "72°F · Synchronized",
                onClick = {}
            )
        }

        item {
            AutoUxTile(
                title = "Vehicle Health",
                subtitle = "All systems normal · 85% Fuel",
                onClick = {}
            )
        }

        item {
            AutoUxTile(
                title = "Tire Pressure",
                subtitle = "FL: 32 | FR: 32 | RL: 31 | RR: 32 PSI",
                onClick = {}
            )
        }

        item {
            AutoUxTile(
                title = "Energy Management",
                subtitle = "Avg. 24 kWh/100mi",
                onClick = {}
            )
        }

        item {
            AutoUxTile(
                title = "Notifications",
                subtitle = "2 vehicle alerts",
                onClick = {}
            )
        }

        item {
            AutoUxTile(
                title = "Service Info",
                subtitle = "Next service in 4,500 miles",
                onClick = {}
            )
        }
    }
}

@Preview(showBackground = true, widthDp = 800, heightDp = 480)
@Composable
fun SystemUiScreenPreview() {
    AutoUxTheme(
        vehicleUxMode = VehicleUxMode.Parked,
        displayType = DisplayType.Center
    ) {
        Surface(color = MaterialTheme.colorScheme.background) {
            SystemUiScreen()
        }
    }
}
