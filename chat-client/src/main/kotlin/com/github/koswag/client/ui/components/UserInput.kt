package com.github.koswag.client.ui.components

import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.height
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.input.key.Key
import androidx.compose.ui.input.key.KeyEventType
import androidx.compose.ui.input.key.isCtrlPressed
import androidx.compose.ui.input.key.key
import androidx.compose.ui.input.key.onKeyEvent
import androidx.compose.ui.input.key.type
import androidx.compose.ui.unit.Dp
import com.github.koswag.client.ChatClient
import kotlinx.coroutines.CoroutineExceptionHandler
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.launch
import org.koin.compose.koinInject
import org.koin.core.qualifier.named

@Composable
fun UserInput(
    username: MutableState<String>,
    height: Dp,
) {
    val chatClient = koinInject<ChatClient>()
    val messageScope = koinInject<CoroutineScope>(named("outboundMessageScope"))

    val inputText = remember { mutableStateOf("") }
    val errorMessage = remember { mutableStateOf<String?>(null) }

    val messageExceptionHandler = CoroutineExceptionHandler { _, exc ->
        errorMessage.value = exc.message ?: "Unknown error"
    }

    fun sendMessage() {
        messageScope.launch(messageExceptionHandler) {
            check(username.value.isNotBlank()) { "Enter your username first" }
            val message = inputText.value.trim()
            chatClient.sendMessage(username.value, message)
            inputText.value = ""
        }
    }

    Row {
        Textarea(
            text = inputText,
            height = height,
            modifier = Modifier
                .weight(3 / 4f)
                .onKeyEvent {
                    if (
                        it.type == KeyEventType.KeyUp
                        && it.isCtrlPressed
                        && it.key == Key.Enter
                    ) {
                        sendMessage()
                        true
                    } else {
                        false
                    }
                },
        )

        SendButton(
            enabled = inputText.value.isNotBlank(),
            onClick = ::sendMessage,
            modifier = Modifier
                .height(height)
                .weight(1 / 4f),
        ) {
            Text("Send")
        }

        errorMessage.value?.let { message ->
            ErrorDialog(
                onDismissRequest = { errorMessage.value = null },
                onConfirmation = { errorMessage.value = null },
                dialogTitle = "Error",
                dialogText = message,
            )
        }
    }
}
