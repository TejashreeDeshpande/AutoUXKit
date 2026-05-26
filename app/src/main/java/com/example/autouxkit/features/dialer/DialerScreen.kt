package com.example.autouxkit.features.dialer

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.autouxkit.autoux_sdk.components.AutoUxButton
import com.example.autouxkit.autoux_sdk.components.AutoUxCard
import com.example.autouxkit.autoux_sdk.components.AutoUxTopBar
import com.example.autouxkit.autoux_sdk.model.DisplayType
import com.example.autouxkit.autoux_sdk.model.VehicleUxMode
import com.example.autouxkit.autoux_sdk.theme.AutoUxTheme
import com.example.autouxkit.autoux_sdk.theme.AutoUxTokens

@Composable
fun DialerScreen() {
    var number by remember { mutableStateOf("") }
    
    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.spacedBy(AutoUxTokens.LargeSpacing)
    ) {
        AutoUxTopBar(
            title = "Phone",
            trailing = {
                if (number.isNotEmpty()) {
                    TextButton(onClick = { number = number.dropLast(1) }) {
                        Text("Delete", color = MaterialTheme.colorScheme.error)
                    }
                }
            }
        )

        Row(
            modifier = Modifier.fillMaxSize(),
            horizontalArrangement = Arrangement.spacedBy(AutoUxTokens.LargeSpacing)
        ) {
            // Display and Call Button
            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(AutoUxTokens.LargeSpacing)
            ) {
                AutoUxCard(
                    modifier = Modifier.fillMaxWidth().height(120.dp),
                    contentPadding = PaddingValues(AutoUxTokens.MediumSpacing)
                ) {
                    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.CenterStart) {
                        Text(
                            text = number.ifBlank { "Enter number" },
                            style = MaterialTheme.typography.displayMedium,
                            color = if (number.isEmpty()) MaterialTheme.colorScheme.onSurface.copy(alpha = 0.3f) else MaterialTheme.colorScheme.onSurface
                        )
                    }
                }

                AutoUxButton(
                    text = "📞 Call",
                    modifier = Modifier.fillMaxWidth().height(80.dp),
                    enabled = number.isNotBlank(),
                    onClick = {}
                )
            }

            // Keypad
            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(AutoUxTokens.MediumSpacing)
            ) {
                val keys = listOf(
                    listOf("1", "2", "3"),
                    listOf("4", "5", "6"),
                    listOf("7", "8", "9"),
                    listOf("*", "0", "#")
                )

                keys.forEach { row ->
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(AutoUxTokens.MediumSpacing)
                    ) {
                        row.forEach { key ->
                            AutoUxButton(
                                text = key,
                                modifier = Modifier.weight(1f),
                                onClick = { if (number.length < 15) number += key }
                            )
                        }
                    }
                }
            }
        }
    }
}

@Preview(showBackground = true, widthDp = 800, heightDp = 480)
@Composable
fun DialerScreenPreview() {
    AutoUxTheme(
        vehicleUxMode = VehicleUxMode.Parked,
        displayType = DisplayType.Center
    ) {
        Surface(color = MaterialTheme.colorScheme.background) {
            DialerScreen()
        }
    }
}
