package org.example.project.network

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

// Notre classe contenant la liste des données
@Serializable
data class AnimeResponse (@SerialName("data") val donnee : List<Anime>)


// Notre classe contenant les données de l'anime
@Serializable
data class Anime(@SerialName("mal_id") val id: Int, // mal_id correspond à l'id de l'api
                 val title: String?, // title correspond au titre de l'anime
                 val score: Double?, // score correspond à la note de l'anime
                 val synopsis: String?, // synopsis correspond à la description de l'anime
                 val url: String?, // url correspond à l'url de l'anime
                 val images: AnimeImages? // images correspond à l'image de l'anime
)
// Notre classe contenant l'image de l'anime
@Serializable
data class AnimeImages(val jpg: AnimeImageFormat)

// Notre classe contenant le format de l'image de l'anime
@Serializable
data class AnimeImageFormat(@SerialName("image_url") val imageUrl: String)