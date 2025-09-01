package com.example.plcoding.home.data.mapper

import com.example.plcoding.home.data.model.ArticleDto
import com.example.plcoding.share.model.Article

fun ArticleDto.toArticle(): Article{
    return Article(
        url = url ?: "",
        image = urlToImage ?: "",
        title = title ?: "",
        description = description ?: "",
        publishedDate = publishedAt ?: ""
    )
}