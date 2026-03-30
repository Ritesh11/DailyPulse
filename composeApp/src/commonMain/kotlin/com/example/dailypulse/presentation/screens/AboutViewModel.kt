package com.example.dailypulse.presentation.screens

import androidx.lifecycle.ViewModel
import com.example.dailypulse.getPlatformInfo
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

class AboutViewModel : ViewModel() {

    private val _state: MutableStateFlow<AboutState> = MutableStateFlow(AboutState())
    val state: StateFlow<AboutState> = _state

    init {
        println("AboutViewModel is Initialized")
    }


    fun makeItems() {
        val platform = getPlatformInfo()
        _state.value = _state.value.copy(
            items = listOf(
                Pair("Oprating System", "${platform.osName} ${platform.osVersion}"),
                Pair("Device", "${platform.deviceModel}"),
                Pair("Density", "${platform.density}"),
            )
        )

    }

    override fun onCleared() {
        super.onCleared()
        println("AboutViewModel is Cleared")
    }
}