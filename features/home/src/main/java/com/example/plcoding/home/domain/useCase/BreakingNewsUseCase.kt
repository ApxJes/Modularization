package com.example.plcoding.home.domain.useCase

import androidx.paging.PagingData
import com.example.plcoding.home.domain.repository.BreakingNewsRepository
import com.example.plcoding.share.model.Article
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class BreakingNewsUseCase @Inject constructor(
    private val repository: BreakingNewsRepository
) {

    operator fun invoke(): Flow<PagingData<Article>> {
        return repository.getBreakingNews().flow
    }
}