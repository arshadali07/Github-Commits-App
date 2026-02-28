package com.githubcommitsapp.domain.repository

import android.util.Log
import androidx.paging.Pager
import androidx.paging.PagingConfig
import androidx.paging.PagingData
import androidx.paging.cachedIn
import com.githubcommitsapp.core.BaseRepository
import com.githubcommitsapp.data.remote.model.response.GithubCommitDto
import com.githubcommitsapp.data.remote.repository.GithubRepository
import com.githubcommitsapp.data.remote.service.GithubService
import com.githubcommitsapp.data.remote.service_provider.RetrofitClient
import com.githubcommitsapp.data.wrapper.ApiState
import com.githubcommitsapp.domain.paging_source.GITHUB_PAGE_SIZE
import com.githubcommitsapp.domain.paging_source.GITHUB_STARTING_PAGE_INDEX
import com.githubcommitsapp.domain.paging_source.GithubCommitsPagingSource
import kotlinx.coroutines.flow.Flow

class GithubRepositoryImpl(
    private val githubService: GithubService = RetrofitClient.getGithubService()
) : GithubRepository, BaseRepository {

    override fun getGithubCommits(
        owner: String?,
        repo: String?
    ): Flow<ApiState<List<GithubCommitDto>>>
    = safeApiCall(apiCall = { githubService.getGithubCommits(owner = owner, repo = repo) })

    override fun getPaginatedGithubCommits(
        pagingSource: (GithubService) -> GithubCommitsPagingSource
    ): Flow<PagingData<GithubCommitDto>> {
        return Pager(
            config = PagingConfig(pageSize = GITHUB_PAGE_SIZE),
            initialKey = GITHUB_STARTING_PAGE_INDEX,
            pagingSourceFactory = { pagingSource(githubService) }
        ).flow
    }
}