package com.github.koswag.client.ui.components

import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.unit.Dp
import com.github.koswag.ChatMessage
import com.github.koswag.client.ChatClient
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.launch
import org.koin.compose.koinInject
import org.koin.core.qualifier.named

@Composable
fun ChatMessages(height: Dp) {
    val chatClient = koinInject<ChatClient>()
    val scope = koinInject<CoroutineScope>(named("inboundMessageScope"))

    val messages = remember { mutableStateOf("") }

    fun displayMessage(message: ChatMessage) {
        messages.value += "${formatMessage(message)}\n"
    }

    scope.launch {
        chatClient.receiveMessages()
            .collect { message -> displayMessage(message) }
    }

    Textarea(messages, height)
}

private fun formatMessage(message: ChatMessage) = "${message.username}: ${message.messageContent}"
