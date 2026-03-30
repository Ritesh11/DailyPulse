package com.example.dailypulse

import androidx.compose.ui.window.ComposeUIViewController
import com.example.dailypulse.presentation.navigation.AppNavHost

fun MainViewController() = ComposeUIViewController{
    AppNavHost()
}