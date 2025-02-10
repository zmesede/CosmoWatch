package com.example.cosmowatch

import NewsCard
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items // Assure-toi d'avoir cet import
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController

@Composable
fun NewsScreen(navController: NavController) {
    val news = remember {
        listOf(
            News(
                id = 1,
                title = "Succès du premier vol habité de Starship",
                date = "2025-02-01",
                content = "SpaceX a réussi son premier vol habité avec Starship...",
                source = "Space.com",
                imageUrl = "placeholder_starship.jpg"
            ),
            News(
                id = 2,
                title = "La Chine annonce une mission vers Mars",
                date = "2025-01-30",
                content = "L'agence spatiale chinoise a dévoilé ses plans...",
                source = "Space News",
                imageUrl = "placeholder_mars.jpg"
            ),
            News(
                id = 3,
                title = "Découverte d'eau sur Europe",
                date = "2025-01-28",
                content = "La NASA confirme la présence d'eau liquide...",
                source = "NASA",
                imageUrl = "placeholder_europa.jpg"
            ),
            News(
                id = 4,
                title = "SpaceX bat un nouveau record",
                date = "2025-01-25",
                content = "Avec son 50ème lancement de l'année...",
                source = "SpaceNews",
                imageUrl = "placeholder_spacex.jpg"
            ),
            News(
                id = 5,
                title = "L'ESA sélectionne ses nouveaux astronautes",
                date = "2025-01-22",
                content = "L'agence spatiale européenne a choisi...",
                source = "ESA",
                imageUrl = "placeholder_esa.jpg"
            )
        )
    }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        items(news, key = { it.id }) { newsItem ->
            NewsCard(
                news = newsItem,
                onClick = { navController.navigate("NewsDetailScreen/${newsItem.id}") }
            )
            Spacer(modifier = Modifier.height(8.dp))
        }
    }
}
