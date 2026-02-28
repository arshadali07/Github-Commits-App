package com.githubcommitsapp.presentation.input

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class GithubOwnerRepoInputViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(GithubOwnerRepoInputUiState())
    val uiState = _uiState.asStateFlow()

    fun onEvent(event: GithubOwnerRepoInputEvent) {
        when (event) {
            is GithubOwnerRepoInputEvent.OnOwnerNameChangeEvent -> onOwnerNameChange(event.ownerName)
            is GithubOwnerRepoInputEvent.OnRepoNameChangeEvent -> onRepoNameChange(event.repoName)
        }
    }

    private fun onOwnerNameChange(ownerName: String) {
        _uiState.update { it.copy(ownerName = ownerName) }
    }

    private fun onRepoNameChange(repoName: String) {
        _uiState.update { it.copy(repoName = repoName) }
    }
}