package org.example.project.viewmodel

import org.example.project.network.Anime
import org.example.project.repository.AnimeRepository
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.IO
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

data class AnimeUiState(
    val animes: List<Anime> = emptyList(), // On initialise la liste d'anime à vide
    val isLoading: Boolean = false, // On initialise le chargement à false
    val errorMessage: String? = null // On initialise le message d'erreur à null par défaut
)

class AnimeViewModel {

    // Création du repository
    private val repository = AnimeRepository()

    // Initialisation de l'état de l'interface en privé pour le modifier localement
    private val _uiState = MutableStateFlow(AnimeUiState())

    // Accès en lecture seule à l'état de l'interface
    val uiState : StateFlow<AnimeUiState> = _uiState.asStateFlow()

    // On crée un espace de travail pour les coroutines
    private val viewModelScope = CoroutineScope(Dispatchers.IO)

    init {
        // Dès que le ViewModel est crée, on lance le téléchargement
        loadTopAnimes()
    }

    private fun loadTopAnimes () {
        // On lance la tâche dans une coroutine pour télécharger de façon asynchrone la liste
        viewModelScope.launch {
            try {
                // On met à jour l'état de chargement
                _uiState.value = AnimeUiState(isLoading = true)

                // On récupère les données de notre repository
                val animeList = repository.getTopAnimes()
                println("@@@ hello animelist = $animeList")

                if (animeList.isNotEmpty()) {
                    _uiState.value = AnimeUiState(animes = animeList, isLoading = false)
                } else {
                    _uiState.value = AnimeUiState(isLoading = false, errorMessage = "Aucun anime trouvé")
                }
            } catch (e: Exception) {
                _uiState.value = AnimeUiState(isLoading = false, errorMessage = e.message)
            }
        }
    }

}