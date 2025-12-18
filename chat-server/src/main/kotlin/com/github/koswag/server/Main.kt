package com.github.koswag.server

private const val PORT = 50051
private const val MESSAGE_CACHE_SIZE = 10

fun main() {
    val chatService = ChatService(MESSAGE_CACHE_SIZE)
    ChatServer(PORT, chatService).use {
        it.start()
        it.blockUntilShutdown()
    }
}
