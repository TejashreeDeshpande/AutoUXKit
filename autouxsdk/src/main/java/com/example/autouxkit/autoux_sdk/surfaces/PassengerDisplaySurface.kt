package com.example.autouxkit.autoux_sdk.surfaces

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.example.autouxkit.autoux_sdk.theme.AutoUxTokens

@Composable
fun PassengerDisplaySurface(
    content: @Composable () -> Unit
) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.surface)
            .padding(AutoUxTokens.LargeSpacing)
    ) {
        content()
    }
}
