package com.githubcommitsapp.domain.paging_source

import androidx.paging.PagingSource
import androidx.paging.PagingState
import com.githubcommitsapp.data.remote.model.response.GithubCommitDto
import com.githubcommitsapp.data.remote.service.GithubService
import com.githubcommitsapp.data.remote.service_provider.RetrofitClient
import java.io.IOException

const val GITHUB_STARTING_PAGE_INDEX = 1
const val GITHUB_PAGE_SIZE = 30

class GithubCommitsPagingSource(
    private val githubService: GithubService = RetrofitClient.getGithubService(),
    private val ownerName: String?,
    private val repoName: String?,
    private val sha: String? = null,
    private val path: String? = null,
    private val author: String? = null,
    private val committer: String? = null,
    private val since: String? = null,
    private val until: String? = null,
) : PagingSource<Int, GithubCommitDto>() {

    override suspend fun load(params: LoadParams<Int>): LoadResult<Int, GithubCommitDto> {
        val position = params.key ?: GITHUB_STARTING_PAGE_INDEX
        return try {
            val queryMap: Map<String, String> = getQueryMap(position)

            val response = githubService.getGithubCommits(
                owner = ownerName,
                repo = repoName,
                map = queryMap
            )
            if (response.isSuccessful) {
                val data = response.body()
                if (!data.isNullOrEmpty()) {
                    LoadResult.Page(
                        data = data,
                        prevKey = if (position == GITHUB_STARTING_PAGE_INDEX) null else position - 1,
                        nextKey = if (data.isNotEmpty()) position + 1 else null
                    )
                } else {
                    LoadResult.Error(IllegalStateException("List is empty or null"))
                }
            } else {
                LoadResult.Error(IllegalStateException("Some API Error"))
            }

        } catch (exception: IOException) {
            return LoadResult.Error(exception)
        } catch (throwable: Throwable) {
            return LoadResult.Error(throwable)
        }
    }

    override fun getRefreshKey(state: PagingState<Int, GithubCommitDto>): Int? {
        // We need to get the previous key (or next key if previous is null) of the page
        // that was closest to the most recently accessed index.
        // Anchor position is the most recently accessed index
        return state.anchorPosition?.let { anchorPosition ->
            state.closestPageToPosition(anchorPosition)?.prevKey?.plus(1)
                ?: state.closestPageToPosition(anchorPosition)?.nextKey?.minus(1)
        }
    }

    private fun getQueryMap(position: Int): Map<String, String> {
        return buildMap {
            put(key = "page", value = position.toString())
            put(key = "per_page", value = GITHUB_PAGE_SIZE.toString())
            if (!sha.isNullOrBlank()) {
                put(key = "sha", value = sha)
            }
            if (!path.isNullOrBlank()) {
                put(key = "path", value = path)
            }
            if (!author.isNullOrBlank()) {
                put(key = "author", value = author)
            }
            if (!committer.isNullOrBlank()) {
                put(key = "committer", value = committer)
            }
            if (!since.isNullOrBlank()) {
                put(key = "since", value = since)
            }
            if (!until.isNullOrBlank()) {
                put(key = "until", value = until)
            }
        }
    }
}