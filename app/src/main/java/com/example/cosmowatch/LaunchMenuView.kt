package com.example.cosmowatch

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController

@Composable
fun LaunchesScreen(
    navController: NavController
) {
    var searchQuery by remember { mutableStateOf("") }
    var launches by remember {
        mutableStateOf(
            listOf(
                Launch(1, "SpaceX Starlink 4-5", "2025-02-10", "SpaceX"),
                Launch(2, "Ariane 6 Vol inaugural", "2025-02-15", "ESA"),
                Launch(3, "Atlas V NROL-107", "2025-02-20", "ULA"),
                Launch(4, "Soyuz MS-25", "2025-02-25", "Roscosmos"),
                Launch(5, "Falcon Heavy USSF-52", "2025-03-01", "SpaceX")
            )
        )
    }

    val allLaunches = launches

    Column {
        TextField(
            value = searchQuery,
            onValueChange = { query ->
                searchQuery = query
                launches = if (query.isEmpty()) {
                    allLaunches // Afficher tous les lancements si la recherche est vide
                } else {
                    allLaunches.filter {
                        it.name.contains(query, ignoreCase = true) ||
                                it.agency.contains(query, ignoreCase = true)
                    }
                }
            },
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            placeholder = { Text("Rechercher un lancement...") },
            leadingIcon = { Icon(Icons.Default.Search, "Search") },
            trailingIcon = {
                if (searchQuery.isNotEmpty()) {
                    IconButton(
                        onClick = {
                            searchQuery = "" // Réinitialiser la recherche
                            launches = allLaunches // Afficher tous les lancements
                        }
                    ) {
                        Icon(Icons.Default.Close, "Close Search")
                    }
                }
            }
        )

        LazyColumn {
            items(launches) { launch ->
                LaunchCard(
                    launch = launch,
                    onClick = { navController.navigate("launchDetail/${launch.id}") }
                )
            }
        }
    }
}
