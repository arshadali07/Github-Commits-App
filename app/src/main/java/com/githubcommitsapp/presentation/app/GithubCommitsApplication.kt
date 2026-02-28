package com.githubcommitsapp.presentation.app

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation3.runtime.NavEntry
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.ui.NavDisplay
import androidx.paging.compose.collectAsLazyPagingItems
import com.githubcommitsapp.presentation.input.GithubOwnerRepoInputScreen
import com.githubcommitsapp.presentation.input.GithubOwnerRepoInputViewModel
import com.githubcommitsapp.presentation.list.GithubCommitsListScreen
import com.githubcommitsapp.presentation.list.GithubCommitsListViewModel

@Composable
fun GithubCommitsApplication(
    modifier: Modifier = Modifier
) {
    val backStack = rememberNavBackStack(OwnerRepoInputScreen)
    NavDisplay(
        modifier = modifier,
        backStack = backStack,
        onBack = { backStack.removeLastOrNull() },
        entryProvider = { key ->
            when (key) {
                is OwnerRepoInputScreen -> {
                    NavEntry(key = key) {
                        val viewModel: GithubOwnerRepoInputViewModel = viewModel()
                        val uiState by viewModel.uiState.collectAsState()
                        GithubOwnerRepoInputScreen(
                            uiState = uiState,
                            onEvent = viewModel::onEvent,
                            onGetCommitsClick = {
                                val screen = CommitsListScreen(
                                    ownerName = uiState.ownerName,
                                    repoName = uiState.repoName
                                )
                                backStack.add(screen)
                            }
                        )
                    }
                }
                is CommitsListScreen -> {
                    NavEntry(key = key) {
                        val viewModel: GithubCommitsListViewModel = viewModel {
                            GithubCommitsListViewModel(ownerName = key.ownerName, repoName = key.repoName)
                        }
                        GithubCommitsListScreen(
                            viewModel = viewModel,
                            onStartNav = { backStack.removeLastOrNull() }
                        )
                    }
                }
                else -> error("Unknown route: $key")
            }

        }
    )
}