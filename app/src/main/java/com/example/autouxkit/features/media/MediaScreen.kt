package com.example.autouxkit.features.media

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.autouxkit.autoux_sdk.components.AutoUxButton
import com.example.autouxkit.autoux_sdk.components.AutoUxCard
import com.example.autouxkit.autoux_sdk.components.AutoUxTile
import com.example.autouxkit.autoux_sdk.components.AutoUxTopBar
import com.example.autouxkit.autoux_sdk.model.DisplayType
import com.example.autouxkit.autoux_sdk.model.VehicleUxMode
import com.example.autouxkit.autoux_sdk.theme.AutoUxTheme
import com.example.autouxkit.autoux_sdk.theme.AutoUxTokens

@Composable
fun MediaScreen() {
    var isPlaying by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(AutoUxTokens.ScreenPadding),
        verticalArrangement = Arrangement.spacedBy(AutoUxTokens.LargeSpacing)
    ) {
        AutoUxTopBar(title = "Media Player")

        AutoUxCard(
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(
                verticalArrangement = Arrangement.spacedBy(AutoUxTokens.MediumSpacing)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(AutoUxTokens.LargeSpacing),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    // Album Art Placeholder
                    Surface(
                        modifier = Modifier.size(120.dp),
                        shape = RoundedCornerShape(AutoUxTokens.TileRadius),
                        color = MaterialTheme.colorScheme.primaryContainer
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Text("🎵", style = MaterialTheme.typography.displaySmall)
                        }
                    }

                    Column(
                        modifier = Modifier.weight(1f),
                        verticalArrangement = Arrangement.spacedBy(AutoUxTokens.SmallSpacing)
                    ) {
                        Text(
                            text = "City Lights",
                            style = MaterialTheme.typography.headlineSmall
                        )
                        Text(
                            text = "Electric Drive — Midnight Mix",
                            style = MaterialTheme.typography.titleMedium,
                            color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
                        )
                    }
                }

                // Progress Bar
                Column(verticalArrangement = Arrangement.spacedBy(AutoUxTokens.SmallSpacing)) {
                    LinearProgressIndicator(
                        progress = { 0.35f },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(8.dp),
                        strokeCap = StrokeCap.Round,
                    )
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text("1:24", style = MaterialTheme.typography.bodySmall)
                        Text("3:52", style = MaterialTheme.typography.bodySmall)
                    }
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceEvenly,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    AutoUxButton(text = "⏮") {}
                    AutoUxButton(
                        text = if (isPlaying) "⏸ Pause" else "▶ Play",
                        onClick = { isPlaying = !isPlaying }
                    )
                    AutoUxButton(text = "⏭") {}
                }
            }
        }

        Text(
            text = "Browse Library",
            style = MaterialTheme.typography.titleLarge
        )

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(AutoUxTokens.MediumSpacing)
        ) {
            AutoUxTile(
                modifier = Modifier.weight(1f),
                title = "Recommended",
                subtitle = "Low distraction",
                onClick = {}
            )
            AutoUxTile(
                modifier = Modifier.weight(1f),
                title = "Favorites",
                subtitle = "248 tracks",
                onClick = {}
            )
        }

        AutoUxTile(
            title = "Audio Source",
            subtitle = "Bluetooth: Phone Pixel 7",
            onClick = {}
        )
    }
}

@Preview(showBackground = true, widthDp = 800, heightDp = 480)
@Composable
fun MediaScreenPreview() {
    AutoUxTheme(
        vehicleUxMode = VehicleUxMode.Parked,
        displayType = DisplayType.Center
    ) {
        Surface(color = MaterialTheme.colorScheme.background) {
            MediaScreen()
        }
    }
}
