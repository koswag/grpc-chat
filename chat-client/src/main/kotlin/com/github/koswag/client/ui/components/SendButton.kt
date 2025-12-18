package com.github.koswag.client.ui.components

import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.padding
import androidx.compose.material.Button
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun SendButton(
    enabled: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    content: @Composable RowScope.() -> Unit = { Text("Send") },
) {
    Button(
        onClick = onClick,
        modifier = Modifier
            .padding(10.dp)
            .then(modifier),
        content = content,
        enabled = enabled,
    )
}
