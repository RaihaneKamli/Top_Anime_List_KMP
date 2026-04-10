package org.example.project.ui

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.DefaultAlpha
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import io.kamel.image.KamelImage
import io.kamel.image.asyncPainterResource
import org.example.project.network.Anime
import org.example.project.viewmodel.AnimeViewModel
import io.kamel.core.Resource // N'oublie pas cet import pour gérer les états !
@Composable

fun AnimeScreen() {

    // Instanciation du viewModel ( le remember permet d'éviter de recréer le viewModel à chaque rafraichissement de page
    val viewModel = remember { AnimeViewModel() }

    // On écoute l'état en temps réel, si l'état change, le view model modifie l'écran
    val uiState by viewModel.uiState.collectAsState()

    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        // On gère l'état de l'interface
        when {
            uiState.isLoading -> {
                // Etat de chargement
                CircularProgressIndicator()
            }

            uiState.errorMessage != null -> {
                // Etat d'erreur, on affiche un message
                Text(text = uiState.errorMessage!!, color = Color.Red)
            }

            else -> {
                LazyColumn(modifier = Modifier.fillMaxSize()) {
                    items(uiState.animes) { anime ->
                        AnimeCard(anime = anime)
                    }
                }
            }

        }
    }
}

@Composable
fun AnimeCard(anime: Anime) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Row(modifier = Modifier.padding(8.dp)) {

            // 1. On lance le téléchargement et on stocke le résultat dans une variable
            val imageResource = asyncPainterResource(data = anime.images?.jpg?.imageUrl ?: "")

            // 2. On utilise 'when' pour gérer les 3 états possibles de l'image
            Box(
                modifier = Modifier
                    .width(100.dp)
                    .height(150.dp)
                    .clip(RoundedCornerShape(8.dp)),
                contentAlignment = Alignment.Center
            ) {
                when (imageResource) {
                    is Resource.Loading -> {
                        // État 1 : Chargement
                        CircularProgressIndicator()
                    }
                    is Resource.Failure -> {
                        // État 2 : Erreur
                        println("@@@ erreur de téléchargement : ${imageResource.exception.message}")
                        Text(text = "❌", style = MaterialTheme.typography.headlineLarge)
                    }
                    is Resource.Success -> {
                        // État 3 : Succès, on utilise le nouveau KamelImage épuré !
                        KamelImage({ imageResource },
                            contentDescription = anime.title,
                            modifier = Modifier.fillMaxSize(),
                            alignment = Alignment.Center,
                            contentScale = ContentScale.Crop,
                            alpha = DefaultAlpha,
                            colorFilter = null,
                            onLoading = null,
                            onFailure = null,
                            contentAlignment = Alignment.Center,
                            animationSpec = null
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.width(16.dp)) // Espace vide entre l'image et le texte

            // 3. Les textes (qui sont maintenant bien sortis du bloc de l'image !)
            Column(modifier = Modifier.fillMaxWidth()) {
                Text(
                    text = anime.title ?: "null",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )

                Text(
                    text = "${anime.score ?: "N/A"}/10",
                    style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.primary
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = anime.synopsis ?: "Aucun synopsis.",
                    style = MaterialTheme.typography.bodyMedium,
                    maxLines = 4,
                    overflow = TextOverflow.Ellipsis
                )
            }
        }
    }
}


