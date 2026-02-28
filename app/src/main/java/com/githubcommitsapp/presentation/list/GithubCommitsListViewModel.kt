package com.githubcommitsapp.presentation.list

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.paging.cachedIn
import com.githubcommitsapp.data.remote.repository.GithubRepository
import com.githubcommitsapp.data.wrapper.ApiState
import com.githubcommitsapp.domain.paging_source.GithubCommitsPagingSource
import com.githubcommitsapp.domain.repository.GithubRepositoryImpl
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.flowOn
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update

class GithubCommitsListViewModel(
    githubRepository: GithubRepository = GithubRepositoryImpl(),
    val ownerName: String,
    val repoName: String
) : ViewModel() {

    private val _uiState = MutableStateFlow(GithubCommitsListUiState())
    val uiState = _uiState.asStateFlow()

    val githubCommits = githubRepository.getGithubCommits(
        owner = ownerName,
        repo = repoName
    ).flowOn(
        context = Dispatchers.IO
    ).stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000L),
        initialValue = ApiState.Loading
    )

    val paginatedGithubCommits = githubRepository.getPaginatedGithubCommits(
        pagingSource = { githubService ->
            GithubCommitsPagingSource(
                githubService = githubService,
                ownerName = ownerName,
                repoName = ownerName,
            )
        }
    ).cachedIn(viewModelScope)

    fun onSearchQueryChange(searchQuery: String) {
        _uiState.update { it.copy(searchQuery = searchQuery) }
    }

    fun onFilterChangeClick(filterType: FilterType) {
        _uiState.update { it.copy(selectedFilter = filterType) }
    }
}