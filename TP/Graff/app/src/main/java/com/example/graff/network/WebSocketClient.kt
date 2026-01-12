package com.example.graff.network

import kotlinx.coroutines.flow.*
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import okhttp3.*
import java.util.concurrent.TimeUnit

class WebSocketClient(channelName: String) {

    private val client = OkHttpClient.Builder()
        .pingInterval(30, TimeUnit.SECONDS)
        .build()

    private val _incoming = MutableSharedFlow<String>()
    val incomingMessages: SharedFlow<String> = _incoming.asSharedFlow()

    private val url = "ws://localhost:8000/ws/$channelName"
    private val request = Request.Builder().url(url).build()
    private var ws: WebSocket

    init {
        ws = client.newWebSocket(request, object : WebSocketListener() {
            override fun onMessage(webSocket: WebSocket, text: String) {
                CoroutineScope(Dispatchers.Main).launch {
                    _incoming.emit(text)
                }
            }
        })
    }

    fun sendMessage(msg: String) {
        ws.send(msg)
    }

    fun close() {
        ws.close(1000, null)
    }
}
