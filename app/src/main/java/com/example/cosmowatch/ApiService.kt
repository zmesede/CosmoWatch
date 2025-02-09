package com.example.cosmowatch

import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Query

interface ApiService {
    @GET("launches/")
    suspend fun getLaunches(
        @Query("net__gte") date: String,
        @Query("ordering") order: String = "net",
        @Query("limit") limit: Int
    ): Response<LaunchResponse>

    @GET("events/")
    suspend fun getNews(
        @Query("ordering") order: String = "-date", // 🔹 Trie par date décroissante
        @Query("limit") limit: Int = 12 // 🔹 Récupère 10 événements maximum
    ): Response<NewsResponse>

}
