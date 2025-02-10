import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.example.cosmowatch.Launch
import com.example.cosmowatch.LaunchCard
import com.example.cosmowatch.LaunchesViewModel

@Composable
fun LaunchesScreen(navController: NavController, viewModel: LaunchesViewModel = viewModel()) {
    val launches by viewModel.launches.observeAsState(emptyList())
    var searchQuery by remember { mutableStateOf("") }
    val focusManager = LocalFocusManager.current  // Gestion du focus

    Box(
        modifier = Modifier
            .fillMaxSize()
            .pointerInput(Unit) {
                detectTapGestures(onTap = {
                    focusManager.clearFocus()  // Masque le clavier quand on clique ailleurs
                })
            }
    ) {
        Column {

            TextField(
                value = searchQuery,
                onValueChange = { query ->
                    searchQuery = query
                    viewModel.searchLaunches(query)
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                placeholder = { Text("Rechercher un lancement...") },
                leadingIcon = { Icon(Icons.Default.Search, "Search") }
            )

            if (launches.isEmpty()) {
                Text(
                    text = "Aucun lancement trouvé",
                    modifier = Modifier.padding(start = 16.dp),
                    style = MaterialTheme.typography.bodyLarge
                )
            } else {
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
    }
}