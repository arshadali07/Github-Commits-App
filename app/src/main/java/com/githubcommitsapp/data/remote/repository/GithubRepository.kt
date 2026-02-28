package com.githubcommitsapp.data.remote.repository

import androidx.paging.PagingData
import com.githubcommitsapp.data.remote.model.response.GithubCommitDto
import com.githubcommitsapp.data.remote.service.GithubService
import com.githubcommitsapp.data.wrapper.ApiState
import com.githubcommitsapp.domain.paging_source.GithubCommitsPagingSource
import kotlinx.coroutines.flow.Flow

interface GithubRepository {
    fun getGithubCommits(
        owner: String?,
        repo: String?
    ): Flow<ApiState<List<GithubCommitDto>>>

    fun getPaginatedGithubCommits(
        pagingSource: (GithubService) -> GithubCommitsPagingSource
    ): Flow<PagingData<GithubCommitDto>>
}