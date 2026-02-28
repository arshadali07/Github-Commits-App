package com.githubcommitsapp.presentation.app

import androidx.navigation3.runtime.NavKey
import kotlinx.serialization.Serializable

@Serializable data object OwnerRepoInputScreen : NavKey
@Serializable data class CommitsListScreen(
    val ownerName: String,
    val repoName: String
) : NavKey