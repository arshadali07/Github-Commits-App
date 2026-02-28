package com.githubcommitsapp.presentation.input

sealed interface GithubOwnerRepoInputEvent {
    data class OnOwnerNameChangeEvent(val ownerName: String) : GithubOwnerRepoInputEvent
    data class OnRepoNameChangeEvent(val repoName: String) : GithubOwnerRepoInputEvent
}