package com.example.autouxkit.autoux_sdk.components

import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.border
import androidx.compose.foundation.focusable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.onFocusChanged
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

@Composable
fun AutoUxFocusBox(
    modifier: Modifier = Modifier,
    content: @Composable () -> Unit
) {
    var focused by remember { mutableStateOf(false) }

    val borderColor by animateColorAsState(
        targetValue = if (focused) Color.Cyan else Color.Transparent,
        label = "focusedBorder"
    )

    Box(
        modifier = modifier
            .onFocusChanged { focused = it.isFocused }
            .border(
                width = 3.dp,
                color = borderColor,
                shape = RoundedCornerShape(24.dp)
            )
            .focusable()
    ) {
        content()
    }
}