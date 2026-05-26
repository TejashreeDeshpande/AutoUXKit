package com.example.autouxkit.autoux_sdk.components

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.example.autouxkit.autoux_sdk.theme.AutoUxTokens

@Composable
fun AutoUxCard(
    modifier: Modifier = Modifier,
    contentPadding: PaddingValues = PaddingValues(AutoUxTokens.LargeSpacing),
    content: @Composable () -> Unit
) {
    Card(
        modifier = modifier,
        shape = RoundedCornerShape(AutoUxTokens.CardRadius)
    ) {
        androidx.compose.foundation.layout.Box(
            modifier = Modifier.padding(contentPadding)
        ) {
            content()
        }
    }
}