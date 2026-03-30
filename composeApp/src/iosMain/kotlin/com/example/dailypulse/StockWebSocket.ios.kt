package com.example.dailypulse

import kotlinx.cinterop.ExperimentalForeignApi
import kotlinx.cinterop.addressOf
import kotlinx.cinterop.usePinned
import platform.Foundation.NSData
import platform.Foundation.NSURL
import platform.Foundation.NSURLRequest
import platform.Foundation.NSURLSession
import platform.Foundation.NSURLSessionWebSocketMessage
import platform.Foundation.NSURLSessionWebSocketTask
import platform.Foundation.NSString
import platform.Foundation.NSUTF8StringEncoding
import platform.Foundation.dataUsingEncoding
import platform.Foundation.getBytes

@OptIn(ExperimentalForeignApi::class)
actual class StockWebSocket {
    private var webSocketTask: NSURLSessionWebSocketTask? = null
    
    actual fun connect(url: String, listener: StockWebSocketListener) {
        val nsUrl = NSURL.URLWithString(url) ?: return
        val request = NSURLRequest.requestWithURL(nsUrl)
        val session = NSURLSession.sharedSession
        
        webSocketTask = session.webSocketTaskWithRequest(request)
        webSocketTask?.resume()
        
        listener.onOpen()
        receiveMessage(listener)
    }
    
    private fun receiveMessage(listener: StockWebSocketListener) {
        webSocketTask?.receiveMessageWithCompletionHandler { message, error ->
            if (error != null) {
                listener.onFailure(Exception(error.localizedDescription))
                return@receiveMessageWithCompletionHandler
            }
            
            message?.let { msg ->
                when (msg.type) {
                    1L -> { // String message
                        msg.string?.let { listener.onMessage(it) }
                    }
                    0L -> { // Data message
                        msg.data?.let { data ->
                            val bytes = data.toByteArray()
                            listener.onMessage(bytes)
                        }
                    }
                }
            }
            
            receiveMessage(listener) // Continue receiving
        }
    }
    
    private fun NSData.toByteArray(): ByteArray {
        val size = this.length.toInt()
        val bytes = ByteArray(size)
        if (size > 0) {
            bytes.usePinned { pinned ->
                this.getBytes(pinned.addressOf(0), size.toULong())
            }
        }
        return bytes
    }
    
    actual fun send(text: String) {
        val nsString = text as? NSString
        val data = nsString?.dataUsingEncoding(NSUTF8StringEncoding) ?: return
        val message = NSURLSessionWebSocketMessage(data)
        webSocketTask?.sendMessage(message) { error ->
            error?.let { println("Send error: ${it.localizedDescription}") }
        }
    }
    
    actual fun close(code: Int, reason: String?) {
        val reasonData = reason?.let { 
            (it as? NSString)?.dataUsingEncoding(NSUTF8StringEncoding)
        }
        webSocketTask?.cancelWithCloseCode(code.toLong(), reasonData)
    }
}