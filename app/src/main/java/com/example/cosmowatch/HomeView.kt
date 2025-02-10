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
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.example.cosmowatch.Launch
import com.example.cosmowatch.LaunchCard
import com.example.cosmowatch.LaunchesViewModel
import com.example.cosmowatch.News
import com.example.cosmowatch.NewsViewModel
import androidx.compose.runtime.*


@Composable
fun HomeScreen(navController: NavController, launchesViewModel: LaunchesViewModel = viewModel(), NewsViewModel: NewsViewModel = viewModel()) {
    val launches by launchesViewModel.launches.observeAsState(emptyList())
    val news by NewsViewModel.news.observeAsState(emptyList())
    /* valeurs statiques pour des tests hors api
    val launches = remember {
        listOf(
            Launch(1, "SpaceX Starlink 4-5", "2025-02-10", "SpaceX"),
            Launch(2, "Ariane 6 Vol inaugural", "2025-02-15", "ESA"),
            Launch(3, "Atlas V NROL-107", "2025-02-20", "ULA"),
            Launch(4, "Soyuz MS-25", "2025-02-25", "Roscosmos"),
            Launch(5, "Falcon Heavy USSF-52", "2025-03-01", "SpaceX")
        )
    }
     */
    /*
    val news = remember {
        listOf(
            News(1, "Succès du premier vol habité de Starship", "2025-02-01","content","source","imageUrl"),
            News(2, "La Chine annonce une mission vers Mars", "2025-01-30","content","source","imageUrl"),
            News(3, "Découverte d'eau sur Europe", "2025-01-28","content","source","ImageUrl"),
            News(4, "SpaceX bat un nouveau record", "2025-01-25","content", "source", "imageUrl"),
            News(5, "L'ESA sélectionne ses nouveaux astronautes", "2025-01-22", "content", "source", "imageUrl")
        )
    }

 */

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        item {
            Text(
                text = "Prochains lancements",
                style = MaterialTheme.typography.headlineMedium,
                modifier = Modifier.padding(bottom = 8.dp)
            )
        }
        if (launches.isEmpty()) {
            item {
                Text(
                    text = "Chargement des lancements...",
                    modifier = Modifier.padding(16.dp),
                    style = MaterialTheme.typography.bodyMedium
                )
            }
        } else {
            items(launches) { launches ->
                LaunchCard(
                    launch = launches,
                    onClick = { navController.navigate("launchDetail/${launches.id}") }
                )
                Spacer(modifier = Modifier.height(8.dp))
            }
        }



            item {
                Text(
                    text = "Dernières actualités",
                    style = MaterialTheme.typography.headlineMedium,
                    modifier = Modifier.padding(top = 16.dp, bottom = 8.dp)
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
                items(news) { news ->
                    NewsCard(
                        news = news,
                        onClick = { navController.navigate("newsDetail/${news.id}") }
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                }
            }
        }
    }
