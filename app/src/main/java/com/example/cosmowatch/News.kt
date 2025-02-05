package com.example.cosmowatch

data class News(
    val id: Int,
    val title: String,
    val date: String,
    val content: String,
    val source: String,
    val imageUrl: String
)