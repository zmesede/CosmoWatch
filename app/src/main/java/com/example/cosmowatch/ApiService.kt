package com.example.cosmowatch

import com.example.cosmowatch.Launch.Launch
import com.example.cosmowatch.Launch.LaunchResponse
import com.example.cosmowatch.News.News
import com.example.cosmowatch.News.NewsResponse
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Path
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
        @Query("ordering") order: String = "-date",
        @Query("date__lte") maxDate: String = "2025-02-11",
        @Query("limit") limit: Int = 8
    ): Response<NewsResponse>

    @GET("launches/{id}/")
    suspend fun getLaunchDetails(@Path("id") launchId: String?): Response<Launch>

    @GET("news/{id}/")
    suspend fun getNewsDetails(@Path("id") newsId: Int?): Response<News>

}
