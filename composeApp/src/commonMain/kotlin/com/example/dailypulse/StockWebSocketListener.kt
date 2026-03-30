package com.example.dailypulse

interface StockWebSocketListener {
    fun onOpen()
    fun onMessage(text: String)
    fun onMessage(bytes: ByteArray)
    fun onClosing(code: Int, reason: String)
    fun onClosed(code: Int, reason: String)
    fun onFailure(throwable: Throwable)
}

expect class StockWebSocket {
    fun connect(url: String, listener: StockWebSocketListener)
    fun send(text: String)
    fun close(code: Int, reason: String?)
}