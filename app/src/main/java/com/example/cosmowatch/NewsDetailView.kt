package com.example.cosmowatch

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import coil.compose.AsyncImage

@Composable
fun NewsDetailScreen(
    newsId: Int,
    navController: NavController
) {
    val news = remember {
        News(
            id = newsId,
            title = "Succès du premier vol habité de Starship",
            date = "2025-02-01",
            content = """
                SpaceX a réussi son premier vol habité avec Starship, marquant une étape historique 
                dans l'exploration spatiale. Le vaisseau a décollé de Starbase, au Texas, avec quatre 
                astronautes à son bord.

                Le vol d'essai, qui a duré environ 90 minutes, a permis de tester tous les systèmes 
                critiques du vaisseau, notamment les systèmes de support de vie, la navigation et 
                les communications.

                Cette réussite ouvre la voie à de futures missions vers la Lune et Mars, conformément 
                aux objectifs ambitieux de SpaceX.
            """.trimIndent(),
            source = "Space.com",
            imageUrl = "placeholder_starship.jpg"
        )
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
            .verticalScroll(rememberScrollState())
    ) {
        Text(
            text = news.title,
            style = MaterialTheme.typography.headlineMedium,
            modifier = Modifier.padding(bottom = 8.dp)
        )

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 16.dp),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                text = news.date,
                style = MaterialTheme.typography.headlineMedium,
                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
            )
            Text(
                text = "Source: ${news.source}",
                style = MaterialTheme.typography.headlineMedium,
                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
            )
        }

        AsyncImage(
            model = news.imageUrl,
            contentDescription = news.title,
            modifier = Modifier
                .fillMaxWidth()
                .height(200.dp)
                .clip(MaterialTheme.shapes.medium),
            contentScale = ContentScale.Crop
        )

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = news.content,
            style = MaterialTheme.typography.headlineMedium,
            lineHeight = 24.sp
        )
    }
}