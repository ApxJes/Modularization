package com.example.plcoding.home.domain.repository

import androidx.paging.Pager
import com.example.plcoding.share.Article

interface BreakingNewsRepository {

    fun getBreakingNews(): Pager<Int, Article>
}