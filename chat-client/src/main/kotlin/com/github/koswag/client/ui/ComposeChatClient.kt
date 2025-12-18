package com.github.koswag.client.ui

import androidx.compose.desktop.ui.tooling.preview.Preview
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.github.koswag.client.ChatClient
import com.github.koswag.client.ui.components.ChatMessages
import com.github.koswag.client.ui.components.NaviBar
import com.github.koswag.client.ui.components.UserInput
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.SupervisorJob
import org.koin.compose.KoinApplication
import org.koin.core.qualifier.named
import org.koin.dsl.module
import org.koin.fileProperties

val chatClientModule = module {
    single {
        ChatClient(
            address = getProperty("serverAddress"),
            port = getProperty<String>("serverPort").toInt(),
        )
    }
    single(named("outboundMessageScope")) { CoroutineScope(SupervisorJob()) }
    single(named("inboundMessageScope")) { CoroutineScope(SupervisorJob()) }
}

@Composable
@Preview
fun ChatClientApp() =
    KoinApplication({
        modules(chatClientModule)
        fileProperties("/app.properties")
    }) {
        val username = remember { mutableStateOf("") }

        MaterialTheme {
            Column(
                modifier = Modifier.fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally,
            ) {
                NaviBar(username)
                ChatMessages(height = 400.dp)
                UserInput(username, height = 100.dp)
            }
        }
    }
