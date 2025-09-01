package com.example.plcoding.share.model

import kotlinx.serialization.Serializable

@Serializable
data class Article(
    val url: String,
    val image: String,
    val title: String,
    val description: String,
    val publishedDate: String
)