package org.example.project.network

import io.ktor.client.HttpClient
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.plugins.defaultRequest
import io.ktor.serialization.kotlinx.json.json
import kotlinx.serialization.json.Json

// Ici on a notre instance de client Http

val animeHttpClient = HttpClient {

    // On va installer le plugin pour indiquer que l'on va communiquer en JSON
    install(ContentNegotiation) {
        json(Json {
            ignoreUnknownKeys = true // On crash si on reçoit des informations que l'on ne sait pas traiter donc il faut ignorer ces informations
            prettyPrint = true
            isLenient = true
        })
    }

    defaultRequest {
        url("https://api.jikan.moe/v4/")
    }
}