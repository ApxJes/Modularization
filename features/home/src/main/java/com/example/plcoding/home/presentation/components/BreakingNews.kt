package com.example.plcoding.home.presentation.components

import android.net.Uri
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import androidx.paging.LoadState
import androidx.paging.compose.collectAsLazyPagingItems
import com.example.plcoding.home.presentation.viewModel.BreakingNewsViewModel
import com.example.plcoding.share.navigation.NavRoute
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json

@Composable
fun BreakingNews(
    modifier: Modifier = Modifier,
    viewModel: BreakingNewsViewModel = hiltViewModel(),
    navController: NavController
) {
    val state = viewModel.state.collectAsLazyPagingItems()

    Box(modifier = modifier.fillMaxSize()) {

        if (state.loadState.refresh is LoadState.Loading && state.itemCount == 0) {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                CircularProgressIndicator()
            }
        } else {

            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(8.dp),
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                items(state.itemCount) { index ->
                    val article = state[index]
                    article?.let { NewsCard(
                        title = it.title,
                        description = it.description,
                        publishedDate = it.publishedDate,
                        image = it.image,
                        onClick = {
                            val json = Uri.encode(Json.encodeToString(it))
                            navController.navigate("${NavRoute.DETAILS_ROUTE}/$json")
                        }
                    ) }
                }

                if (state.loadState.append is LoadState.Loading) {
                    item {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(16.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            CircularProgressIndicator()
                        }
                    }
                }
            }
        }

        val errorState = state.loadState.refresh as? LoadState.Error
            ?: state.loadState.append as? LoadState.Error

        errorState?.let { e ->
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "Can't load news: ${e.error.localizedMessage}",
                    color = Color.Red,
                    style = MaterialTheme.typography.bodyMedium,
                    textAlign = TextAlign.Center
                )
            }
        }
    }
}
