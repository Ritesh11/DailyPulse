package com.example.dailypulse


expect fun getPlatformInfo(): Platform

data class Platform(
    val osName: String,
    val osVersion: String,
    val deviceModel: String,
    val density: Int
)