package com.example.dailypulse

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import com.example.dailypulse.presentation.navigation.AppNavHost
import com.example.dailypulse.presentation.screens.AboutViewModel
import org.koin.androidx.viewmodel.ext.android.viewModel
import kotlin.getValue

class MainActivity : ComponentActivity() {
    private val aboutViewModel: AboutViewModel by viewModel()
    override fun onCreate(savedInstanceState: Bundle?) {
        enableEdgeToEdge()
        super.onCreate(savedInstanceState)

        setContent {
            DailyPulseApp()
        }
    }


}

@Composable
fun DailyPulseApp(){
    AppNavHost()
}