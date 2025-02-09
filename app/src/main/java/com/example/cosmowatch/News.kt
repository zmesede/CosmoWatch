package com.example.cosmowatch

import com.google.gson.annotations.SerializedName

data class NewsResponse(
    val results: List<News>
)

data class News(
    val id: String,
    val title: String,
    val date: String,
    val description: String,
    val featureImage: String,
    @SerializedName("news_site") val source: String
)