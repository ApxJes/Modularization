package com.example.plcoding.home.data.repository

import androidx.paging.Pager
import androidx.paging.PagingConfig
import com.example.plcoding.home.data.model.BreakingNewsApiService
import com.example.plcoding.home.data.pagingSource.BreakingNewsPagingSource
import com.example.plcoding.home.domain.repository.BreakingNewsRepository
import com.example.plcoding.share.model.Article
import javax.inject.Inject

class BreakingNewsRepositoryImpl @Inject constructor(
    private val api: BreakingNewsApiService
): BreakingNewsRepository {

    override fun getBreakingNews(): Pager<Int, Article> {
        return Pager(
            PagingConfig(pageSize = 20),
            pagingSourceFactory = { BreakingNewsPagingSource(api = api) }
        )
    }
}