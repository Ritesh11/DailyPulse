package com.example.dailypulse.presentation.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.outlined.Info
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color.Companion.Gray
import androidx.compose.ui.graphics.Color.Companion.LightGray
import androidx.compose.ui.graphics.Color.Companion.White
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController

@Composable
fun AboutScreen(
    navController: NavController,
    aboutViewModel: AboutViewModel,
    onBackButtonClicked: () -> Unit
) {
    aboutViewModel.makeItems()
    val state = aboutViewModel.state.collectAsState()
    val platforms = state.value.items
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(LightGray)
    ) {
        Toolbar(showAboutOption = false,
            showBackOption = true,
            title = "About Device",
            onBackButtonClicked = onBackButtonClicked)
        ContentView(platforms)
    }
}


@Preview
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun Toolbar(
    showAboutOption: Boolean = false,
    showBackOption: Boolean = false,
    title: String = "About Device",
    onAboutButtonClicked: () -> Unit = {},
    onBackButtonClicked: () -> Unit = {}
) {
    TopAppBar(
        title = {
            Text(
                text = title
            )
        },
        actions = {
            if (showAboutOption) {
                IconButton(
                    onClick = onAboutButtonClicked
                ) {
                    Icon(
                        imageVector = Icons.Outlined.Info,
                        contentDescription = "About Device Button"
                    )
                }
            }

        },
        navigationIcon = {
            if(showBackOption) {
                IconButton(
                    onClick = onBackButtonClicked
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Default.ArrowBack,
                        contentDescription = "Back"
                    )
                }
            }
        }
    )
}


@Composable
private fun ContentView(items: List<Pair<String, String>>) {
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(start = 16.dp, end = 16.dp)
    ) {
        items(items) { row ->
            Spacer(
                modifier = Modifier
                    .height(5.dp)
            )
            RowView(row)
        }
    }
}

@Composable
private fun RowView(item: Pair<String, String>) {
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
                .fillMaxWidth(),
            verticalArrangement = Arrangement.SpaceAround
        ) {

            Text(
                text = item.first,
                style = MaterialTheme.typography.bodySmall,
                color = Gray
            )

            Text(
                text = item.second,
                style = MaterialTheme.typography.bodySmall,
                color = Gray
            )

        }
    }
}

