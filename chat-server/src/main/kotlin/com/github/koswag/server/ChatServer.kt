package com.github.koswag.server

import io.grpc.ServerBuilder
import java.io.Closeable

class ChatServer(
    private val port: Int,
    chatService: ChatService,
) : Closeable {

    private val server = ServerBuilder.forPort(port)
        .addService(chatService)
        .build()

    fun start() {
        server.start()
        println("Server started, listening on port $port")
    }

    fun blockUntilShutdown() {
        server.awaitTermination()
    }

    override fun close() {
        server.shutdown()
    }
}
