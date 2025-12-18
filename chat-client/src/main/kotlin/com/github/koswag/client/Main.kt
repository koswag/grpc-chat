package com.github.koswag.client

import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application
import com.github.koswag.client.ui.ChatClientApp

fun main() =
    application {
        Window(title = "Chat", onCloseRequest = ::exitApplication) {
            ChatClientApp()
        }
    }
