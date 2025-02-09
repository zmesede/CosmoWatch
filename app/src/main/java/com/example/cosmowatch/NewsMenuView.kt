package com.example.cosmowatch

import NewsCard
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController



@Composable
fun NewsMenuView(navController: NavController, viewModel: NewsViewModel = viewModel()) {
    val news by viewModel.news.observeAsState(emptyList()) // 🔹 Récupération des news depuis l'API

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        item {
            Text(
                text = "Actualités spatiales",
                style = MaterialTheme.typography.headlineMedium, // 🔹 Correction de "headlinemedium"
                modifier = Modifier.padding(bottom = 8.dp)
            )
        }

        if (news.isEmpty()) {
            item {
                Text(
                    text = "Chargement des actualités...",
                    modifier = Modifier.padding(16.dp),
                    style = MaterialTheme.typography.bodyMedium
                )
            }
        } else {
            items(news, key = { it.id }) { newsItem ->
                NewsCard(
                    news = newsItem,
                    onClick = { navController.navigate("newsDetail/${newsItem.id}") }
                )
                Spacer(modifier = Modifier.height(8.dp))
            }
        }
    }
}

