package com.github.koswag.server

import com.github.koswag.ChatMessage
import com.github.koswag.ChatMessageResponse
import com.github.koswag.ChatServiceGrpcKt.ChatServiceCoroutineImplBase
import com.github.koswag.ConnectRequest
import com.github.koswag.chatMessageResponse
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableSharedFlow

class ChatService(messageCacheSize: Int) : ChatServiceCoroutineImplBase() {

    private val messages = MutableSharedFlow<ChatMessage>(replay = messageCacheSize)

    override fun receiveMessages(request: ConnectRequest): Flow<ChatMessage> {
        println("User connected")
        return messages
    }

    override suspend fun sendMessage(request: ChatMessage): ChatMessageResponse {
        messages.emit(request)
        return chatMessageResponse { }
    }
}
