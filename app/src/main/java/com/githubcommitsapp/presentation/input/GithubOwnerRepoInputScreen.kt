package com.githubcommitsapp.presentation.input

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.githubcommitsapp.R
import com.githubcommitsapp.ui.theme.GithubCommitsAppTheme

@Composable
fun GithubOwnerRepoInputScreen(
    modifier: Modifier = Modifier,
    uiState: GithubOwnerRepoInputUiState,
    onEvent: (GithubOwnerRepoInputEvent) -> Unit,
    onGetCommitsClick: () -> Unit
) {
    GithubOwnerRepoInputContent(
        modifier = modifier,
        uiState = uiState,
        onEvent = onEvent,
        onGetCommitsClick = onGetCommitsClick
    )
}

@Composable
private fun GithubOwnerRepoInputContent(
    modifier: Modifier = Modifier,
    uiState: GithubOwnerRepoInputUiState,
    onEvent: (GithubOwnerRepoInputEvent) -> Unit,
    onGetCommitsClick: () -> Unit
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(16.dp),
        modifier = modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp)
    ) {
        Spacer(modifier = Modifier.weight(1f))
        Image(
            painter = painterResource(id = R.drawable.ic_launcher_foreground),
            contentDescription = "App Icon"
        )
        GithubOwnerRepoInputField(
            modifier = Modifier.fillMaxWidth(),
            value = uiState.ownerName,
            label = "Repo owner name",
            onValueChange = { onEvent(GithubOwnerRepoInputEvent.OnOwnerNameChangeEvent(it)) }
        )
        GithubOwnerRepoInputField(
            modifier = Modifier.fillMaxWidth(),
            value = uiState.repoName,
            label = "Repo name",
            onValueChange = { onEvent(GithubOwnerRepoInputEvent.OnRepoNameChangeEvent(it)) }
        )
        GithubAppButton(
            modifier = Modifier,
            onClick = onGetCommitsClick
        )
        Spacer(modifier = Modifier.weight(1f))
    }
}

@Preview(showSystemUi = true)
@Composable
private fun GithubOwnerRepoInputContentPreview() {
    GithubCommitsAppTheme {
        Scaffold { innerPadding ->
            GithubOwnerRepoInputContent(
                modifier = Modifier.padding(innerPadding),
                uiState = GithubOwnerRepoInputUiState(),
                onEvent = {},
                onGetCommitsClick = {}
            )
        }
    }
}