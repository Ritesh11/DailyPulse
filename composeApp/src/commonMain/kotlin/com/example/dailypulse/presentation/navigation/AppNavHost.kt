package com.example.dailypulse.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.rememberNavController
import com.example.dailypulse.presentation.screens.AboutScreen
import androidx.navigation.compose.composable
import coil3.ImageLoader
import coil3.compose.setSingletonImageLoaderFactory
import coil3.network.ktor3.KtorNetworkFetcherFactory
import coil3.request.CachePolicy
import com.example.dailypulse.presentation.ArticleViewModel
import com.example.dailypulse.presentation.screens.AboutViewModel
import com.example.dailypulse.presentation.screens.article.ArticleScreen
import org.koin.compose.koinInject

@Composable
fun AppNavHost(modifier: Modifier = Modifier) {

    /*setSingletonImageLoaderFactory { context ->
        ImageLoader.Builder(context)
            .components {
                add(KtorNetworkFetcherFactory())
            }
            .memoryCachePolicy(CachePolicy.ENABLED)
            .build()
    }
*/
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = DailyPulseScreens.ArticleScreen.name
    ) {
        val about = DailyPulseScreens.AboutScreen.name

        composable(DailyPulseScreens.AboutScreen.name) {
            val aboutViewModel: AboutViewModel = koinInject()
            AboutScreen(navController, aboutViewModel, onBackButtonClicked = {
                navController.popBackStack()
            })
        }

        composable(DailyPulseScreens.ArticleScreen.name) {
            val articleViewModel: ArticleViewModel = koinInject()
            ArticleScreen(navController, articleViewModel)
        }
    }
}