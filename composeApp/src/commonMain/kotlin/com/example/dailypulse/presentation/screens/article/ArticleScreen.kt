package com.example.dailypulse.presentation.screens.article

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.pulltorefresh.PullToRefreshBox
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color.Companion.Gray
import androidx.compose.ui.graphics.Color.Companion.White
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight.Companion.Bold
import androidx.compose.ui.text.font.FontWeight.Companion.Normal
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDirection.Companion.Rtl
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.dailypulse.application.Article
import com.example.dailypulse.presentation.ArticleViewModel
import com.example.dailypulse.presentation.screens.Toolbar
import coil3.compose.AsyncImage
import com.example.dailypulse.presentation.ArticleState
import com.example.dailypulse.presentation.navigation.DailyPulseScreens

@Composable
fun ArticleScreen(
    navController: NavController,
    articleViewModel: ArticleViewModel
) {

    val articleState = articleViewModel.articleSate.collectAsState()

    Column(modifier = Modifier.fillMaxSize()) {
        Toolbar(
            showAboutOption = true,
            showBackOption = false,
            title = "Articles",
            onAboutButtonClicked = {
                navController.navigate(DailyPulseScreens.AboutScreen.name)
            })


        when(val uiState = articleState.value) {
            is ArticleState.isLoading -> Loader()

            is ArticleState.Error -> {
                ErrorMessage(uiState.message, {})
            }

            is ArticleState.Success -> {

                    ArticleListView(uiState.articles)

            }

        }
    }

}

@Preview
@Composable
fun Loader(
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        CircularProgressIndicator(
            color = MaterialTheme.colorScheme.primary,
            strokeWidth = 4.dp
        )
    }

}

@Preview
@Composable
fun ErrorMessage(
    message: String = "Something went wrong",
    onRetry: () -> Unit = {},
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Icon(
            imageVector = Icons.Default.Warning,
            contentDescription = "Error",
            tint = MaterialTheme.colorScheme.error,
            modifier = Modifier.size(48.dp)
        )
        Spacer(modifier = Modifier.height(16.dp))
        Text(
            text = "Something went wrong",
            style = MaterialTheme.typography.titleMedium
        )
        Text(
            text = message,
            style = MaterialTheme.typography.bodyMedium,
            textAlign = TextAlign.Center,
            modifier = Modifier.padding(top = 8.dp, bottom = 24.dp)
        )
        Button(onClick = onRetry) {
            Text("Retry")
        }
    }
}

@Composable
fun ArticleListView(articles: List<Article>) {
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(start = 16.dp, end = 16.dp, top = 8.dp)
    ) {
        items(articles) { article ->
            ArticleItemView(article)
            Spacer(modifier = Modifier.height(8.dp))
        }
    }

}

@Composable
fun ArticleItemView(article: Article) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .shadow(2.dp, RoundedCornerShape(12.dp))
            .clip(RoundedCornerShape(6.dp))
            .background(White)
            .padding(16.dp)

    ) {

        Column(
            modifier = Modifier
                .fillMaxWidth()
        ) {
            AsyncImage(
                model = article.imageUrl,
                modifier = Modifier.fillMaxWidth().height(200.dp),
                contentScale = ContentScale.Crop,
                contentDescription = "Descriptive text for accessibility"
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = article.title,
                style = TextStyle(fontWeight = Bold, fontSize = 22.sp)
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = article.desc,
                style = TextStyle(fontWeight = Normal, fontSize = 14.sp)
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                modifier = Modifier.fillMaxWidth(),
                text = article.date,
                style = TextStyle(
                    fontWeight = Normal,
                    color = Gray,
                    fontSize = 14.sp,
                    textDirection = Rtl
                )
            )
            Spacer(modifier = Modifier.height(4.dp))
        }
    }
}