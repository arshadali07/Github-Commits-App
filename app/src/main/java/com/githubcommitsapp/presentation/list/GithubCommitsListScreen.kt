package com.githubcommitsapp.presentation.list

import androidx.compose.animation.animateContentSize
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.paging.LoadState
import androidx.paging.PagingData
import androidx.paging.compose.LazyPagingItems
import androidx.paging.compose.collectAsLazyPagingItems
import androidx.paging.compose.itemKey
import coil3.ImageLoader
import coil3.asImage
import coil3.compose.AsyncImage
import coil3.request.crossfade
import com.githubcommitsapp.data.remote.model.response.GithubCommitDto
import com.githubcommitsapp.presentation.input.GithubAppTopBar
import com.githubcommitsapp.ui.theme.GithubCommitsAppTheme
import kotlinx.coroutines.flow.flow

@Composable
fun GithubCommitsListScreen(
    modifier: Modifier = Modifier,
    viewModel: GithubCommitsListViewModel,
    onStartNav: () -> Unit
) {
    val paginatedCommits = viewModel.paginatedGithubCommits.collectAsLazyPagingItems()
    val uiState by viewModel.uiState.collectAsState()

    Column(
        modifier = modifier.fillMaxSize()
    ) {
        GithubAppTopBar(
            modifier = Modifier.fillMaxWidth(),
            onStartNavClick = onStartNav,
            value = uiState.searchQuery,
            onValueChange = viewModel::onSearchQueryChange,
            selectedFilterType = uiState.selectedFilter,
            filterTypes = uiState.filterTypes,
            onFilterChange = viewModel::onFilterChangeClick
        )
        when (paginatedCommits.loadState.refresh) {
            is LoadState.Error -> {}
            is LoadState.Loading -> {
                LoadingScreen(
                    modifier = Modifier.weight(1f)
                )
            }
            else -> {
                GithubCommitsListContent(
                    modifier = Modifier.weight(1f),
                    paginatedCommits = paginatedCommits
                )
            }
        }
    }
}

@Composable
private fun LoadingScreen(
    modifier: Modifier = Modifier
) {
    Box(
        contentAlignment = Alignment.Center,
        modifier = modifier.fillMaxSize()
    ) {
        CircularProgressIndicator()
    }
}

@Composable
private fun GithubCommitsListContent(
    modifier: Modifier = Modifier,
    paginatedCommits: LazyPagingItems<GithubCommitDto>
) {
    LazyColumn(
        verticalArrangement = Arrangement.spacedBy(16.dp),
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 16.dp),
        modifier = modifier.fillMaxSize()
    ) {
        items(
            count = paginatedCommits.itemCount,
            key = paginatedCommits.itemKey { it.nodeId ?: "" }
        ) { index ->
            paginatedCommits[index]?.let { commit ->
                GithubCommitItem(
                    commit = commit
                )
            }
        }
        when (paginatedCommits.loadState.append) { // Pagination
            is LoadState.Error -> {}
            is LoadState.Loading -> item { LoadingScreen() }
            else -> {}
        }
    }
}

@Composable
private fun GithubCommitItem(
    modifier: Modifier = Modifier,
    commit: GithubCommitDto
) {
    val context = LocalContext.current

    val imageLoader = ImageLoader.Builder(context)
        .crossfade(true)
        .placeholder(ShimmerDrawable().asImage())
        .build()

    var isExpanded by remember { mutableStateOf(false) }

    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(16.dp),
        modifier = modifier
            .fillMaxWidth()
            .border(
                width = 1.dp,
                color = Color.Black,
                shape = RoundedCornerShape(20.dp)
            )
            .padding(16.dp)
    ) {
        AsyncImage(
            model = commit.committer?.avatarUrl,
            contentDescription = "Committer Avatar",
            contentScale = ContentScale.FillBounds,
            imageLoader = imageLoader,
            modifier = Modifier
                .fillMaxWidth(0.2f)
                .aspectRatio(1f)
                .clip(shape = CircleShape)
        )
        Column(
            verticalArrangement = Arrangement.spacedBy(8.dp),
            modifier = Modifier
                .weight(1f)
                .animateContentSize()
        ) {
            Text(
                text = commit.commit?.author?.email ?: "",
                fontSize = 16.sp,
                fontWeight = FontWeight(500)
            )
            Text(
                text = commit.commit?.message ?: "",
                maxLines = if (isExpanded) Int.MAX_VALUE else 1,
                overflow = TextOverflow.Ellipsis,
                fontSize = 14.sp,
                color = Color.Black.copy(alpha = 0.7f)
            )
            Text(
                text = if (isExpanded) "See less" else "See more",
                color = Color.Blue.copy(alpha = 0.6f),
                modifier = Modifier
                    .clickable { isExpanded = !isExpanded }
            )
        }
    }
}

@Preview(showSystemUi = true)
@Composable
private fun GithubCommitsListContentPreview() {
    GithubCommitsAppTheme {
        Scaffold { innerPadding ->
            val pagingData = flow<PagingData<GithubCommitDto>> {
                PagingData.from(getTestCommitsList())
            }.collectAsLazyPagingItems()

            GithubCommitsListContent(
                modifier = Modifier.padding(innerPadding),
                paginatedCommits = pagingData
            )
        }
    }
}