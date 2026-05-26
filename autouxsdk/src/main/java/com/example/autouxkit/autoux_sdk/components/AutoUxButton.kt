package com.example.autouxkit.autoux_sdk.components

import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.example.autouxkit.autoux_sdk.theme.AutoUxTokens

@Composable
fun AutoUxButton(
    text: String,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    onClick: () -> Unit
) {
    Button(
        onClick = onClick,
        enabled = enabled,
        modifier = modifier.heightIn(min = AutoUxTokens.TouchTargetMin)
    ) {
        Text(
            text = text,
            modifier = Modifier.padding(horizontal = AutoUxTokens.MediumSpacing)
        )
    }
}
