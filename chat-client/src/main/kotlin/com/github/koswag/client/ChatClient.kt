package com.github.koswag.client

import com.github.koswag.ChatMessage
import com.github.koswag.ChatServiceGrpcKt.ChatServiceCoroutineStub
import com.github.koswag.chatMessage
import com.github.koswag.connectRequest
import io.grpc.ManagedChannel
import io.grpc.ManagedChannelBuilder
import java.io.Closeable
import java.util.concurrent.TimeUnit.SECONDS
import kotlinx.coroutines.flow.Flow

private const val SHUTDOWN_TIMEOUT = 5L

class ChatClient(address: String, port: Int) : Closeable {

    private val chatService = ChatServiceCoroutineStub(managedChannel(address, port))

    fun receiveMessages(): Flow<ChatMessage> =
        chatService.receiveMessages(connectRequest { })

    suspend fun sendMessage(user: String, message: String) {
        chatService.sendMessage(
            chatMessage {
                username = user
                messageContent = message
            }
        )
    }

    override fun close() {
        with(chatService.channel as ManagedChannel) {
            shutdown()
            awaitTermination(SHUTDOWN_TIMEOUT, SECONDS)
        }
    }
}

private fun managedChannel(address: String, port: Int): ManagedChannel =
    ManagedChannelBuilder.forAddress(address, port)
        .usePlaintext()
        .build()
