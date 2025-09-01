package com.example.plcoding.home.presentation.viewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.paging.PagingData
import androidx.paging.cachedIn
import com.example.plcoding.home.domain.useCase.BreakingNewsUseCase
import com.example.plcoding.share.model.Article
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class BreakingNewsViewModel @Inject constructor(
    private val breakingNewsUseCase: BreakingNewsUseCase
) : ViewModel() {

    private var _state = MutableStateFlow<PagingData<Article>>(PagingData.empty())
    val state get() = _state.asStateFlow()

    init {
        loadBreakingNews()
    }

    fun loadBreakingNews() {
        viewModelScope.launch {
            breakingNewsUseCase()
                .cachedIn(viewModelScope)
                .collect {
                    _state.value = it
                }
        }
    }
}