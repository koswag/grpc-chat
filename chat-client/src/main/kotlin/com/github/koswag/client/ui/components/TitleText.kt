package com.github.koswag.client.ui.components

import androidx.compose.foundation.layout.padding
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun TitleText(text: String, modifier: Modifier) {
    Text(text,
        fontWeight = FontWeight.Bold,
        fontSize = 40.sp,
        fontFamily = FontFamily.Monospace,
        modifier = Modifier
            .padding(20.dp)
            .then(modifier),
    )
}
