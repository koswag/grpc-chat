package com.github.koswag.client.ui.components

import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.Text
import androidx.compose.material.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.MutableState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun NaviBar(username: MutableState<String>) {
    Row {
        TitleText("Chat", modifier = Modifier.weight(1 / 5f))

        Spacer(modifier = Modifier.weight(3 / 5f))

        TextField(
            value = username.value,
            onValueChange = { username.value = it },
            singleLine = true,
            label = { Text("Username") },
            textStyle = TextStyle.Default.copy(color = Color.Black, fontSize = 20.sp),
            modifier = Modifier
                .weight(1 / 5f)
                .height(80.dp)
                .padding(10.dp)
                .align(Alignment.CenterVertically)
                .border(
                    width = 1.dp,
                    color = Color.Black,
                    shape = RoundedCornerShape(8.dp),
                ),
        )
    }
}
