package com.example.plcoding.home.data.pagingSource

import androidx.paging.PagingSource
import androidx.paging.PagingState
import com.example.plcoding.home.data.mapper.toArticle
import com.example.plcoding.home.data.model.BreakingNewsApiService
import com.example.plcoding.share.Article

class BreakingNewsPagingSource(
    private val api: BreakingNewsApiService
): PagingSource<Int, Article>() {

    override fun getRefreshKey(state: PagingState<Int, Article>): Int? {
        return state.anchorPosition?.let { position ->
            state.closestPageToPosition(position)?.prevKey?.plus(1) ?:
            state.closestPageToPosition(position)?.nextKey?.minus(1)
        }
    }

    override suspend fun load(params: LoadParams<Int>): LoadResult<Int, Article> {
        val page = params.key ?: 1
        val pageSize = params.loadSize

        return try {
            val response = api.getBreakingNews(page = page, pageSize = pageSize)
            val article = response.articles?.filterNotNull()?.map { articleDto ->
                articleDto.toArticle()
            } ?: emptyList()

            LoadResult.Page(
                data = article,
                prevKey = if(page == 1) null else - 1,
                nextKey = if(article.isEmpty()) null else + 1
            )
        } catch (e: Exception) {
            throw e
        }
    }
}