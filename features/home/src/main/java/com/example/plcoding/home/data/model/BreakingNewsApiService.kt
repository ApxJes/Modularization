package com.example.plcoding.home.data.model

import com.example.plcoding.utils.Constants.API_KEY
import com.example.plcoding.utils.Constants.BREAKING_NEWS
import retrofit2.http.GET
import retrofit2.http.Query

interface BreakingNewsApiService {

    @GET(BREAKING_NEWS)
    suspend fun getBreakingNews(
        @Query("country") country: String = "us",
        @Query("apiKey") apiKey: String = API_KEY,
        @Query("page") page: Int,
        @Query("pageSize") pageSize: Int
    ): NewsResponse
}