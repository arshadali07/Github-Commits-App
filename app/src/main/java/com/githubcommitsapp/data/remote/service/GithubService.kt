package com.githubcommitsapp.data.remote.service

import com.githubcommitsapp.data.remote.model.response.GithubCommitDto
import com.githubcommitsapp.data.remote.routes.ApiRoutes
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.QueryMap

interface GithubService {

    @GET(ApiRoutes.GET_GITHUB_COMMITS)
    suspend fun getGithubCommits(
        @Path("owner") owner: String?,
        @Path("repo") repo: String?,
        @QueryMap map: Map<String, String>? = null
    ): Response<List<GithubCommitDto>>

}