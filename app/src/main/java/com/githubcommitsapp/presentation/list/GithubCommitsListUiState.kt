package com.githubcommitsapp.presentation.list

data class GithubCommitsListUiState(
    val searchQuery: String = "",
    val filterTypes: List<FilterType> = FilterType.entries.toList(),
    val selectedFilter: FilterType = FilterType.SHA
)

enum class FilterType(val innerValue: String) {
    SHA(innerValue = "sha"), PATH(innerValue = "path"),
    AUTHOR(innerValue = "author"), COMMITER(innerValue = "committer"),
    SINCE(innerValue = "since"), UNTIL(innerValue = "until")
}