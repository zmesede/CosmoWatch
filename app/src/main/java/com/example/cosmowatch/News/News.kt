package com.example.cosmowatch.News

import com.google.gson.annotations.SerializedName


data class News(
    val id: Int,
    val name: String,
    @SerializedName("date") val date: String?,
    @SerializedName("description") val description: String?,
    //@SerializedName("feature_image") val imageUrl: String?,
    //@SerializedName("news_url") val source: String?,
)