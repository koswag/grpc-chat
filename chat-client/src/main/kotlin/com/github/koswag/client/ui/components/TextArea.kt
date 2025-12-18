package com.github.koswag.client.ui.components

import androidx.compose.foundation.border
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.MutableState
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

private const val DEFAULT_PADDING_DP = 10

@Composable
fun Textarea(
    text: MutableState<String>,
    height: Dp,
    padding: Dp = DEFAULT_PADDING_DP.dp,
    modifier: Modifier = Modifier,
) {
    TextField(
        value = text.value,
        onValueChange = { text.value = it },
        modifier = Modifier
            .height(height)
            .padding(padding)
            .fillMaxWidth()
            .border(
                width = 1.dp,
                color = Color.Black,
                shape = RoundedCornerShape(8.dp)
            )
            .then(modifier)
    )
}
