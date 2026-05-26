package com.example.autouxkit

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.unit.dp
import com.example.autouxkit.autoux_sdk.model.DisplayType
import com.example.autouxkit.autoux_sdk.model.VehicleUxMode
import com.example.autouxkit.autoux_sdk.surfaces.CenterDisplaySurface
import com.example.autouxkit.autoux_sdk.theme.AutoUxTheme
import com.example.autouxkit.autoux_sdk.theme.AutoUxTokens
import com.example.autouxkit.features.dialer.DialerScreen
import com.example.autouxkit.features.media.MediaScreen
import com.example.autouxkit.features.settings.SettingsScreen
import com.example.autouxkit.features.systemui.SystemUiScreen

enum class Screen {
    Media, Dialer, Settings, SystemUI
}

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            var currentScreen by remember { mutableStateOf(Screen.Media) }

            AutoUxTheme(
                vehicleUxMode = VehicleUxMode.Driving,
                displayType = DisplayType.Center
            ) {
                Row(modifier = Modifier.fillMaxSize()) {
                    // Navigation Rail
                    NavigationSidebar(currentScreen = currentScreen) {
                        currentScreen = it
                    }

                    // Main Content
                    Box(modifier = Modifier.weight(1f)) {
                        CenterDisplaySurface {
                            when (currentScreen) {
                                Screen.Media -> MediaScreen()
                                Screen.Dialer -> DialerScreen()
                                Screen.Settings -> SettingsScreen()
                                Screen.SystemUI -> SystemUiScreen()
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun NavigationSidebar(
    currentScreen: Screen,
    onScreenSelected: (Screen) -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxHeight()
            .width(100.dp)
            .background(MaterialTheme.colorScheme.surfaceVariant)
            .padding(vertical = AutoUxTokens.LargeSpacing),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(AutoUxTokens.LargeSpacing)
    ) {
        NavigationItem(
            icon = "🎵",
            isSelected = currentScreen == Screen.Media,
            onClick = { onScreenSelected(Screen.Media) }
        )
        NavigationItem(
            icon = "📞",
            isSelected = currentScreen == Screen.Dialer,
            onClick = { onScreenSelected(Screen.Dialer) }
        )
        NavigationItem(
            icon = "⚙️",
            isSelected = currentScreen == Screen.Settings,
            onClick = { onScreenSelected(Screen.Settings) },
        )
        NavigationItem(
            icon = "🖥️",
            isSelected = currentScreen == Screen.SystemUI,
            onClick = { onScreenSelected(Screen.SystemUI) },
        )
    }
}

@Composable
fun NavigationItem(
    icon: String,
    isSelected: Boolean,
    onClick: () -> Unit
) {
    Box(
        modifier = Modifier
            .size(64.dp)
            .background(
                color = if (isSelected) MaterialTheme.colorScheme.primary else Color.Transparent,
                shape = RoundedCornerShape(16.dp)
            )
            .clickable { onClick() },
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = icon,
            style = MaterialTheme.typography.headlineSmall,
            modifier = Modifier.graphicsLayer(alpha = if (isSelected) 1f else 0.5f),
            color = if (isSelected) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}
