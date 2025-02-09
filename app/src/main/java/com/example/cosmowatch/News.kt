package com.example.cosmowatch

import com.google.gson.annotations.SerializedName

data class NewsResponse(
    val results: List<News>
)

data class News(
    val id: Int,
    val name: String,
    @SerializedName("date") val date: String?,
    @SerializedName("description") val description: String?,
    @SerializedName("feature_image") val imageUrl: String?,
    @SerializedName("news_url") val source: String?
)