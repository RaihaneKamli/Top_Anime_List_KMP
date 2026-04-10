package org.example.project.repository

import org.example.project.network.Anime
import org.example.project.network.AnimeResponse
import org.example.project.network.animeHttpClient
import io.ktor.client.call.body
import io.ktor.client.request.get

class AnimeRepository {
    // Le mot clé "suspend" signifie que la fonction peut prendre du temps (c'est à cause du délai réseau)
    // Donc on ne veut pas bloquer l'interface utilisateur c'est pour cela que cette fonction doit être exécutée de façon asynchrone

    suspend fun getTopAnimes(): List<Anime> {
        return try {
            val response: AnimeResponse = animeHttpClient.get("top/anime").body()
            response.donnee
        } catch (e: Exception) {
            println("@@@ Erreur réseau : ${e.message}")
            emptyList()
        }
    }

}