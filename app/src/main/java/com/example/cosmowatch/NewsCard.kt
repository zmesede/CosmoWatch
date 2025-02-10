    import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Text
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.cosmowatch.News

@Composable
fun NewsCard(news: News?, onClick: () -> Unit) {
    if (news == null) {
        Text("Erreur : News introuvable", modifier = Modifier.padding(16.dp))
        return
    }
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp)
            .clickable(onClick = onClick),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceVariant,
            contentColor = MaterialTheme.colorScheme.onSurface
        ),
        elevation = CardDefaults.elevatedCardElevation(4.dp) // Applique une légère ombre
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = news.name,
                style = MaterialTheme.typography.headlineMedium
            )
            Spacer(modifier = Modifier.height(4.dp))


            Text(
                text = "${news.date}",
                style = MaterialTheme.typography.bodyMedium,
            )

            Text(
                text = "'${news.description}'".take(50) + "...",
                style = MaterialTheme.typography.bodyLarge
            )
        }
    }
}
